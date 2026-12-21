package posseblakratu.config;

import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Deque;

public class DatabaseManager {

    private static Process mariadbProcess;

    private static File findMariadbBin() {

        //--- 1. Lokasi JAR (production: SeblakPOSSystem/app/POSSeblakRatu.jar) ---
        File fromJar = null;
        try {
            fromJar = new File(
                DatabaseManager.class
                    .getProtectionDomain()
                    .getCodeSource()
                    .getLocation()
                    .toURI()
            ).getParentFile(); // = app/
        } catch (Exception e) { /* ignore */ }

        //root production: naik dari app/ ke SeblakPOSSystem/
        File productionRoot = (fromJar != null) ? fromJar.getParentFile() : null;
        if (productionRoot != null) {
            File bin = searchDown(productionRoot, 2);
            if (bin != null) return bin;
        }

        //--- 2. Working directory (development NetBeans: SeblakRatuPOS/) ---
        //naik ke parent (ConvertToEXEMariadb/) lalu cari ke bawah
        File workDir = new File(System.getProperty("user.dir"));
        File searchRoot = workDir.getParentFile(); // ConvertToEXEMariadb/
        if (searchRoot != null && searchRoot.exists()) {
            File bin = searchDown(searchRoot, 4); //cukup dalam untuk buildOutput/appimage_temp/SeblakPOSSystem/mariadb-*/
            if (bin != null) return bin;
        }

        //--- 3. Fallback: cari dari working dir itu sendiri ---
        return searchDown(workDir, 4);
    }

    //BFS ke bawah sampai maxDepth untuk menemukan folder mariadb-*/bin
    private static File searchDown(File root, int maxDepth) {
        if (root == null || !root.exists()) return null;

        Deque<Object[]> queue = new ArrayDeque<>();
        queue.add(new Object[]{root, 0});

        while (!queue.isEmpty()) {
            Object[] entry = queue.poll();
            File dir   = (File) entry[0];
            int  depth = (int)  entry[1];

            //cek apakah dir ini adalah folder mariadb-*
            if (dir.getName().toLowerCase().startsWith("mariadb")) {
                File bin = new File(dir, "bin");
                if (bin.exists() && new File(bin, "mysqld.exe").exists()) {
                    return bin;
                }
            }

            if (depth < maxDepth) {
                File[] children = dir.listFiles(File::isDirectory);
                if (children != null) {
                    for (File child : children) {
                        queue.add(new Object[]{child, depth + 1});
                    }
                }
            }
        }

        return null;
    }

    public static void start() {

        File binDir = findMariadbBin();

        if (binDir == null) {
            System.err.println("[DB] Folder MariaDB tidak ditemukan, skip start.");
            return;
        }

        System.out.println("[DB] Ditemukan MariaDB di: " + binDir.getAbsolutePath());

        File mysqld = new File(binDir, "mysqld.exe");
        if (!mysqld.exists()) mysqld = new File(binDir, "mariadbd.exe");
        if (!mysqld.exists()) {
            System.err.println("[DB] mysqld.exe / mariadbd.exe tidak ditemukan.");
            return;
        }

        File dataDir = new File(binDir.getParentFile(), "data");

        try {
            ProcessBuilder pb = new ProcessBuilder(
                mysqld.getAbsolutePath(),
                "--no-defaults",
                "--datadir=" + dataDir.getAbsolutePath(),
                "--port=3307",
                "--console"
            );
            pb.redirectErrorStream(true);
            mariadbProcess = pb.start();

            waitUntilReady(binDir, 15);
            System.out.println("[DB] MariaDB berhasil distart di port 3307.");

        } catch (IOException e) {
            System.err.println("[DB] Gagal start MariaDB: " + e.getMessage());
        }
    }

    private static void waitUntilReady(File binDir, int maxRetry) {

        File mysql = new File(binDir, "mysql.exe");
        if (!mysql.exists()) mysql = new File(binDir, "mariadb.exe");
        if (!mysql.exists()) {
            System.err.println("[DB] mysql client tidak ditemukan, skip ping.");
            return;
        }

        final File clientExe = mysql;

        for (int i = 0; i < maxRetry; i++) {
            try {
                Thread.sleep(1000);
                ProcessBuilder pb = new ProcessBuilder(
                    clientExe.getAbsolutePath(),
                    "-uroot", "-P3307",
                    "--protocol=tcp",
                    "--connect-timeout=2",
                    "-e", "SELECT 1"
                );
                pb.redirectErrorStream(true);
                if (pb.start().waitFor() == 0) return;
            } catch (InterruptedException | IOException e) {
                // retry
            }
        }

        System.err.println("[DB] Server belum siap setelah " + maxRetry + " detik.");
    }

    public static void stop() {

        File binDir = findMariadbBin();

        if (binDir != null) {
            File mysqladmin = new File(binDir, "mysqladmin.exe");
            if (!mysqladmin.exists()) mysqladmin = new File(binDir, "mariadb-admin.exe");

            if (mysqladmin.exists()) {
                try {
                    new ProcessBuilder(
                        mysqladmin.getAbsolutePath(),
                        "-uroot", "-P3307",
                        "--protocol=tcp",
                        "shutdown"
                    ).redirectErrorStream(true).start().waitFor();
                    System.out.println("[DB] MariaDB berhasil di-shutdown.");
                } catch (IOException | InterruptedException e) {
                    System.err.println("[DB] Gagal shutdown: " + e.getMessage());
                }
            }
        }

        if (mariadbProcess != null && mariadbProcess.isAlive()) {
            mariadbProcess.destroy();
        }
    }
}
