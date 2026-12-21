/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package posseblakratu.component;

import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.ui.FlatLineBorder;
import java.awt.Color;
import java.awt.Image;
import java.awt.Insets;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import posseblakratu.config.Koneksi;
import posseblakratu.config.FormatUang;

import javax.swing.Box;

import java.awt.Graphics2D;
import java.awt.print.PageFormat;
import java.awt.print.Paper;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;

/**
 *
 * @author Al
 */
public final class PratinjauStruk extends javax.swing.JDialog {

    //menyimpan id transaksi yang sedang ditampilkan
    private String idTransaksi;

    //menyimpan username kasir yang melakukan transaksi
    private String pengguna;

    //menyimpan waktu transaksi dalam format string
    private String waktu;

    /**
     * Creates new form
     *
     * @param parent
     * @param modal
     */
    public PratinjauStruk(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();

        this.setBackground(new Color(0, 0, 0, 0));
        if (this.getContentPane() instanceof javax.swing.JComponent jComponent) {
            jComponent.setOpaque(false);
        }

        //memberikan border rounded pada panel utama
        panelLengkung(popupStruk);

        //mengatur styling tombol tutup dan cetak
        buttonDesain();

        //mengambil nama toko, alamat, dan footer dari database
        loadPengaturan();

        strukContent.setSize(printStruk.getPreferredSize());

        printStruk.doLayout();
        printStruk.validate();

        pack();
        setLocationRelativeTo(null);

    }

    void panelLengkung(JPanel p) {

        p.setBorder(new FlatLineBorder(
                new Insets(5, 5, 5, 5),
                Color.decode("#E7BDBB"),
                2f,
                15));

    }

    void buttonDesain() {
        btnTutup.putClientProperty("FlatLaf.style",
                "borderWidth:1; "
                + "background:#FBF8FF;"
                + "foreground:#B03A2E;"
                + "hoverBackground:#F3EDFF;"
                + "pressedBackground:#F6F0FF;"
                + "arc:8;"
                + "borderColor:#E7BCBA;"
                + "focusedBorderColor:#E7BCBA; "
                + "hoverBorderColor:#E7BCBA");

        btnCetak.putClientProperty("FlatLaf.style",
                "borderWidth:1; "
                + "arc:8; "
        );
    }

    //method untuk mengambil data pengaturan toko dari database
    private void loadPengaturan() {

        //query untuk mengambil data pengaturan toko
        String sql = "SELECT * FROM pengaturan LIMIT 1";

        try {
            //buka koneksi ke database
            Connection conn = Koneksi.konek();

            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                //tampilkan nama toko di label
                lblNama.setText(rs.getString("nama_umkm"));

                //ambil alamat dan nomor telepon dari database
                String alamat = rs.getString("alamat");
                String telp = rs.getString("no_telepon");

                //ganti karakter enter dengan tag br agar bisa tampil di label html
                alamat = alamat.replaceAll("\\r?\\n", "<br>");

                //tampilkan alamat dan nomor telepon
                lblInfo.setText(
                        "<html><center>"
                        + alamat
                        + "<br>Telp: " + telp
                        + "</center></html>"
                );

                //ambil teks footer struk dari database
                String footer = rs.getString("footer_struk");

                //ganti karakter enter dengan tag br
                footer = footer.replaceAll("\\r?\\n", "<br>");

                //pisah footer menjadi maksimal dua bagian
                String[] baris = footer.split("<br>", 2);

                //jika footer memiliki dua baris
                if (baris.length == 2) {

                    //tampilkan baris pertama tebal dan baris kedua biasa
                    lblFooter.setText(
                            "<html><center>"
                            + "<b>" + baris[0] + "</b><br>"
                            + baris[1]
                            + "</center></html>"
                    );

                } else {

                    //tampilkan satu baris dengan format tebal
                    lblFooter.setText(
                            "<html><center><b>"
                            + footer
                            + "</b></center></html>"
                    );

                }

                //ambil path logo toko dari database
                String logo = rs.getString("logo_toko");

                //jika path logo tidak kosong, tampilkan gambar ke label logo struk
                Image logoImg = null;

                if (logo != null && !logo.isEmpty()) {
                    java.io.File f = new java.io.File(logo);
                    if (f.exists()) {
                        logoImg = new ImageIcon(logo).getImage();
                    }
                }

                //fallback ke logo default jika path tidak valid
                if (logoImg == null) {
                    java.net.URL url = getClass().getResource("/posseblakratu/asset/logo_default.png");
                    if (url != null) logoImg = new ImageIcon(url).getImage();
                }

                if (logoImg != null) {
                    jLabel3.setIcon(new ImageIcon(logoImg.getScaledInstance(97, 97, Image.SCALE_SMOOTH)));
                } else {
                    jLabel3.setIcon(null);
                }

                rs.close();
                ps.close();

            }

        } catch (SQLException sQLException) {
            //tampilkan pesan jika gagal mengambil data pengaturan
            JOptionPane.showMessageDialog(null, "Gagal mengambil data pengaturan!");
        }

    }

    //method untuk menerima data pembayaran dari PopupBayar
    public void setPembayaran(
            double subtotal,
            double diskon,
            double total,
            double tunai,
            double kembalian,
            String metodePembayaran) {

        //tampilkan subtotal transaksi
        stkSub.setText(FormatUang.format(subtotal));

        //tampilkan total diskon
        stkDiskon.setText("-" + FormatUang.format(diskon));

        //tampilkan total pembayaran
        stkTotalA.setText(FormatUang.format(total));

        //tampilkan metode pembayaran
        stkMetode.setText(metodePembayaran);

        //tampilkan nominal uang pelanggan
        stkBayar.setText(FormatUang.format(tunai));

        //tampilkan total kembalian
        stkKembali.setText(FormatUang.format(kembalian));

    }

    //method untuk menerima data header struk dari PopupBayar
    public void setHeaderData(String idTransaksi,
            String pengguna,
            String waktu) {

        //menyimpan id transaksi
        this.idTransaksi = idTransaksi;

        //menyimpan username kasir
        this.pengguna = pengguna;

        //menyimpan waktu transaksi
        this.waktu = waktu;

        //tampilkan id transaksi di label
        lblNoTrx.setText(idTransaksi);

        //tampilkan username kasir di label
        lblUser.setText(pengguna);

        //tampilkan waktu transaksi di label
        lblJam.setText(waktu);

        //load item pesanan dari database setelah id transaksi terisi
        loadStrukFromDatabase();

    }

    //method untuk mengambil dan menampilkan item pesanan dari database ke struk
    private void loadStrukFromDatabase() {

        //query untuk mengambil detail item pesanan berdasarkan id transaksi
        String sql = "SELECT dt.id_detail, p.nama_produk, dt.kuantitas, dt.level, dt.harga_satuan, dt.subtotal_produk "
                + "FROM detail_transaksi dt "
                + "JOIN produk p ON dt.id_produk = p.id_produk "
                + "WHERE dt.id_transaksi = ?";

        try {
            //buka koneksi ke database
            Connection conn = Koneksi.konek();

            //bersihkan tampilan struk sebelum diisi ulang
            strukContent.removeAll();

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, idTransaksi);
            ResultSet rs = ps.executeQuery();

            //iterasi untuk setiap item pesanan
            while (rs.next()) {

                //ambil id detail untuk query topping
                String idDetail = rs.getString("id_detail");

                //ambil nama produk
                String namaMenu = rs.getString("nama_produk");

                //jika menu memiliki level pedas, tambahkan ke nama
                if (rs.getString("level") != null) {
                    namaMenu += " Lvl " + rs.getString("level").split("-")[0];
                }

                //query untuk mengambil topping dari item ini
                String sqlTopping = "SELECT p.nama_produk, tp.kuantitas "
                        + "FROM detail_topping tp "
                        + "JOIN produk p ON tp.id_produk = p.id_produk "
                        + "WHERE tp.id_detail = ?";

                PreparedStatement pst = conn.prepareStatement(sqlTopping);
                pst.setString(1, idDetail);
                ResultSet rsT = pst.executeQuery();

                //variabel untuk menyimpan teks topping
                String detailTopping = "";

                //iterasi untuk setiap topping
                while (rsT.next()) {

                    //tambahkan koma jika bukan topping pertama
                    if (!detailTopping.isEmpty()) {
                        detailTopping += ", ";
                    }

                    //tambahkan nama topping dan qty ke teks detail
                    detailTopping += rsT.getString("nama_produk") + " x" + rsT.getInt("kuantitas");

                }

                //buat card struk untuk item ini dan isi datanya
                cardStruk item = new cardStruk();
                item.setData(
                        namaMenu,
                        detailTopping,
                        rs.getInt("kuantitas"),
                        rs.getDouble("harga_satuan"),
                        rs.getDouble("subtotal_produk")
                );

                //tambahkan jarak dan card ke panel struk
                strukContent.add(Box.createVerticalStrut(7));
                strukContent.add(item);

            }

            //perbarui tampilan panel struk
            strukContent.revalidate();
            strukContent.repaint();

        } catch (SQLException sQLException) {
            //tampilkan pesan jika gagal mengambil data detail transaksi
            JOptionPane.showMessageDialog(null, "Gagal mengambil data struk!");
        }

    }

// Method untuk mencetak struk
private void cetakStruk() {

    try {

        // Mengambil printer yang tersedia
        PrinterJob job = PrinterJob.getPrinterJob();

        // Mengambil pengaturan halaman bawaan
        PageFormat format = job.defaultPage();

        // Membuat objek kertas
        Paper paper = new Paper();

        // Lebar kertas 80 mm (dalam satuan point)
        double width = 164.41;

        // Tinggi kertas mengikuti tinggi panel struk
        double height = printStruk.getPreferredSize().height * 72.0 / 96.0;

        // Mengatur ukuran kertas
        paper.setSize(width, height);

        // Seluruh area kertas dapat digunakan untuk mencetak
        paper.setImageableArea(0, 0, width, height);

        // Menggunakan ukuran kertas yang telah dibuat
        format.setPaper(paper);

        // Menentukan isi yang akan dicetak
        job.setPrintable((graphics, pageFormat, pageIndex) -> {

            // Printer hanya mencetak satu halaman
            if (pageIndex > 0) {
                return Printable.NO_SUCH_PAGE;
            }

            // Mengubah Graphics menjadi Graphics2D
            Graphics2D g2 = (Graphics2D) graphics;

            // Memindahkan titik awal cetak ke area yang dapat dicetak
            g2.translate(
                    pageFormat.getImageableX(),
                    pageFormat.getImageableY()
            );

            // Memastikan layout panel sudah diperbarui
            printStruk.doLayout();

            // Menghitung skala agar lebar panel sesuai dengan lebar kertas
            double scale = pageFormat.getImageableWidth()
                    / printStruk.getPreferredSize().width;

            // Menerapkan skala
            g2.scale(scale, scale);

            // Mencetak isi panel struk
            printStruk.printAll(g2);

            // Mengembalikan status bahwa halaman tersedia
            return Printable.PAGE_EXISTS;

        }, format);

        // Menampilkan dialog pemilihan printer
        if (job.printDialog()) {

            // Mulai proses mencetak
            job.print();

            // Menutup form setelah selesai mencetak
            dispose();

        }

    } catch (PrinterException e) {

        // Menampilkan pesan jika terjadi kesalahan saat mencetak
        JOptionPane.showMessageDialog(
                this,
                "Gagal mencetak struk!\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

    }

}
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        popupStruk = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        btnTutup = new javax.swing.JButton();
        btnCetak = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        printStruk = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        lblNama = new javax.swing.JLabel();
        lblInfo = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        lblJam = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblNoTrx = new javax.swing.JLabel();
        lblUser = new javax.swing.JLabel();
        customSeparator1 = new customseparator.CustomSeparator();
        customSeparator2 = new customseparator.CustomSeparator();
        strukContent = new javax.swing.JPanel();
        cardStruk1 = new posseblakratu.component.cardStruk();
        jPanel11 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        stkSub = new javax.swing.JLabel();
        stkDiskon = new javax.swing.JLabel();
        customSeparator4 = new customseparator.CustomSeparator();
        jLabel10 = new javax.swing.JLabel();
        stkTotalA = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        stkMetode = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        stkBayar = new javax.swing.JLabel();
        stkKembali = new javax.swing.JLabel();
        customSeparator5 = new customseparator.CustomSeparator();
        customSeparator6 = new customseparator.CustomSeparator();
        lblFooter = new javax.swing.JLabel();
        customSeparator3 = new customseparator.CustomSeparator();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(345, 675));
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new java.awt.CardLayout());

        popupStruk.setBackground(new java.awt.Color(255, 255, 255));
        popupStruk.setOpaque(false);
        popupStruk.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(244, 242, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));
        jPanel1.setPreferredSize(new java.awt.Dimension(345, 60));

        jLabel1.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 20)); // NOI18N
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/pratinjau struk.png"))); // NOI18N
        jLabel1.setText("Pratinjau Struk");
        jLabel1.setIconTextGap(10);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 314, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        popupStruk.add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel8.setBackground(new java.awt.Color(251, 248, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 13, 15, 13));
        jPanel8.setMinimumSize(new java.awt.Dimension(346, 81));
        jPanel8.setPreferredSize(new java.awt.Dimension(346, 81));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jPanel6.setOpaque(false);
        jPanel6.setLayout(new java.awt.GridLayout(1, 2, 10, 10));

        btnTutup.setBackground(new java.awt.Color(251, 248, 255));
        btnTutup.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 16)); // NOI18N
        btnTutup.setText("Tutup");
        btnTutup.setFocusPainted(false);
        btnTutup.addActionListener(this::btnTutupActionPerformed);
        jPanel6.add(btnTutup);

        btnCetak.setBackground(new java.awt.Color(187, 26, 26));
        btnCetak.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 16)); // NOI18N
        btnCetak.setForeground(new java.awt.Color(255, 255, 255));
        btnCetak.setText("Cetak");
        btnCetak.setBorderPainted(false);
        btnCetak.setFocusPainted(false);
        btnCetak.addActionListener(this::btnCetakActionPerformed);
        jPanel6.add(btnCetak);

        jPanel8.add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel8, java.awt.BorderLayout.PAGE_END);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));
        jPanel3.setPreferredSize(new java.awt.Dimension(345, 539));
        jPanel3.setLayout(new java.awt.CardLayout());

        jPanel9.setLayout(new java.awt.CardLayout());

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        printStruk.setBackground(new java.awt.Color(255, 255, 255));
        printStruk.setBorder(javax.swing.BorderFactory.createEmptyBorder(16, 24, 16, 24));
        printStruk.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(298, 195));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setMaximumSize(new java.awt.Dimension(97, 97));
        jLabel3.setMinimumSize(new java.awt.Dimension(97, 97));
        jLabel3.setPreferredSize(new java.awt.Dimension(97, 97));

        lblNama.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 20)); // NOI18N
        lblNama.setForeground(new java.awt.Color(214, 4, 39));
        lblNama.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNama.setText("RATU SEBLAK");

        lblInfo.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        lblInfo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblInfo.setText("Jl. Lawu, No.06, RT 03 / RW 01");
        lblInfo.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblInfo.setMaximumSize(new java.awt.Dimension(188, 40));
        lblInfo.setMinimumSize(new java.awt.Dimension(188, 40));
        lblInfo.setPreferredSize(new java.awt.Dimension(188, 40));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNama, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(100, 100, 100)
                .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                .addGap(100, 100, 100))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblNama, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblInfo, javax.swing.GroupLayout.DEFAULT_SIZE, 64, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        printStruk.add(jPanel5, java.awt.BorderLayout.PAGE_START);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setPreferredSize(new java.awt.Dimension(294, 85));

        lblJam.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        lblJam.setText("19 Mei 2026  |  19:32");
        lblJam.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        jLabel6.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel6.setText("No :");
        jLabel6.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        lblNoTrx.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        lblNoTrx.setText("TRX-0001");

        lblUser.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        lblUser.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblUser.setText("owner");
        lblUser.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblUser.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 2, 2));

        customSeparator1.setBackground(new java.awt.Color(0, 0, 0));
        customSeparator1.setForeground(new java.awt.Color(0, 0, 0));
        customSeparator1.setDashLength(6.0F);
        customSeparator1.setLineColor(new java.awt.Color(0, 0, 0));
        customSeparator1.setThickness(2.0F);

        customSeparator2.setDashLength(6.0F);
        customSeparator2.setLineColor(new java.awt.Color(0, 0, 0));
        customSeparator2.setThickness(2.0F);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblJam, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblNoTrx, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addComponent(lblUser, javax.swing.GroupLayout.DEFAULT_SIZE, 158, Short.MAX_VALUE))
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(customSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(customSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(customSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblJam)
                    .addComponent(lblUser))
                .addGap(8, 8, 8)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lblNoTrx))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(customSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jPanel7.add(jPanel10, java.awt.BorderLayout.PAGE_START);

        strukContent.setBackground(new java.awt.Color(255, 255, 255));
        strukContent.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 8, 0));
        strukContent.setLayout(new javax.swing.BoxLayout(strukContent, javax.swing.BoxLayout.Y_AXIS));
        strukContent.add(cardStruk1);

        jPanel7.add(strukContent, java.awt.BorderLayout.CENTER);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(297, 270));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setPreferredSize(new java.awt.Dimension(294, 85));

        jLabel12.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel12.setText("Subtotal");
        jLabel12.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        jLabel13.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel13.setText("Diskon");
        jLabel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        stkSub.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        stkSub.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stkSub.setText("Rp. 13000");
        stkSub.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        stkSub.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 2, 2));

        stkDiskon.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        stkDiskon.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stkDiskon.setText("- Rp. 0");
        stkDiskon.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        stkDiskon.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 2, 2));

        customSeparator4.setDashLength(6.0F);
        customSeparator4.setThickness(2.0F);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(44, 44, 44)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(stkSub, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
                    .addComponent(stkDiskon, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addComponent(customSeparator4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(stkSub))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13)
                    .addComponent(stkDiskon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(customSeparator4, javax.swing.GroupLayout.DEFAULT_SIZE, 11, Short.MAX_VALUE))
        );

        jLabel10.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        jLabel10.setText("Total");

        stkTotalA.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 18)); // NOI18N
        stkTotalA.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stkTotalA.setText("Rp. 13000");

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setPreferredSize(new java.awt.Dimension(294, 85));

        stkMetode.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        stkMetode.setText("Tunai");
        stkMetode.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        jLabel20.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 1, 14)); // NOI18N
        jLabel20.setText("Kembali");
        jLabel20.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 2, 0, 0));

        stkBayar.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        stkBayar.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stkBayar.setText("Rp. 15000");
        stkBayar.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        stkBayar.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 2, 2));

        stkKembali.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 1, 14)); // NOI18N
        stkKembali.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stkKembali.setText("Rp. 2000");
        stkKembali.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 2));

        customSeparator5.setDashLength(6.0F);
        customSeparator5.setLineColor(new java.awt.Color(0, 0, 0));
        customSeparator5.setThickness(2.0F);

        customSeparator6.setDashLength(6.0F);
        customSeparator6.setLineColor(new java.awt.Color(0, 0, 0));
        customSeparator6.setThickness(2.0F);

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stkMetode, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(stkBayar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(stkKembali, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addComponent(customSeparator5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(customSeparator6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(customSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(stkMetode)
                    .addComponent(stkBayar, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(stkKembali))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(customSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        lblFooter.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        lblFooter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFooter.setText("Terima Kasih Atas Kunjungan Anda!");
        lblFooter.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        customSeparator3.setDashLength(6.0F);
        customSeparator3.setLineColor(new java.awt.Color(0, 0, 0));
        customSeparator3.setThickness(2.0F);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(61, 61, 61)
                .addComponent(stkTotalA, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(lblFooter, javax.swing.GroupLayout.DEFAULT_SIZE, 305, Short.MAX_VALUE)
            .addComponent(customSeparator3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, 305, Short.MAX_VALUE)
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, 305, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(customSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(79, 79, 79)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(stkTotalA))
                .addGap(14, 14, 14)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(lblFooter, javax.swing.GroupLayout.DEFAULT_SIZE, 43, Short.MAX_VALUE))
            .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel11Layout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(179, Short.MAX_VALUE)))
        );

        jPanel7.add(jPanel11, java.awt.BorderLayout.PAGE_END);

        printStruk.add(jPanel7, java.awt.BorderLayout.CENTER);

        jScrollPane2.setViewportView(printStruk);

        jPanel9.add(jScrollPane2, "card2");

        jPanel3.add(jPanel9, "card2");

        jPanel2.add(jPanel3, java.awt.BorderLayout.CENTER);

        popupStruk.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(popupStruk, "card2");

        setSize(new java.awt.Dimension(353, 804));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnTutupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTutupActionPerformed
        //menutup dialog pratinjau struk
        dispose();
    }//GEN-LAST:event_btnTutupActionPerformed

    private void btnCetakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCetakActionPerformed
        //memanggil method untuk mencetak struk
        cetakStruk();
    }//GEN-LAST:event_btnCetakActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                PratinjauStruk dialog = new PratinjauStruk(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCetak;
    private javax.swing.JButton btnTutup;
    private javax.swing.ButtonGroup buttonGroup1;
    private posseblakratu.component.cardStruk cardStruk1;
    private customseparator.CustomSeparator customSeparator1;
    private customseparator.CustomSeparator customSeparator2;
    private customseparator.CustomSeparator customSeparator3;
    private customseparator.CustomSeparator customSeparator4;
    private customseparator.CustomSeparator customSeparator5;
    private customseparator.CustomSeparator customSeparator6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblFooter;
    private javax.swing.JLabel lblInfo;
    private javax.swing.JLabel lblJam;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblNoTrx;
    private javax.swing.JLabel lblUser;
    private javax.swing.JPanel popupStruk;
    private javax.swing.JPanel printStruk;
    private javax.swing.JLabel stkBayar;
    private javax.swing.JLabel stkDiskon;
    private javax.swing.JLabel stkKembali;
    private javax.swing.JLabel stkMetode;
    private javax.swing.JLabel stkSub;
    private javax.swing.JLabel stkTotalA;
    private javax.swing.JPanel strukContent;
    // End of variables declaration//GEN-END:variables
}
