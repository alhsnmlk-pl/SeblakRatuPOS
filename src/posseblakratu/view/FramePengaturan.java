/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package posseblakratu.view;

import com.formdev.flatlaf.FlatLightLaf;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.formdev.flatlaf.ui.FlatLineBorder;
import java.awt.Color;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.Insets;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import posseblakratu.config.FormatUang;
import posseblakratu.config.Koneksi;

/**
 *
 * @author Al
 */
public final class FramePengaturan extends javax.swing.JFrame {

    //menyimpan referensi ke FrameMain agar bisa memanggil loadHeader setelah simpan
    private FrameMain frameMain;

    /**
     * Creates new form FramePengaturan
     */
    public FramePengaturan() {
        this(null);
    }

    /**
     * Konstruktor dengan referensi FrameMain agar loadHeader bisa dipanggil otomatis setelah simpan
     */
    public FramePengaturan(FrameMain frameMain) {
        this.frameMain = frameMain;
        initComponents();
        jPanel6.setBorder(new FlatLineBorder(
                new Insets(0, 0, 0, 0),
                Color.decode("#E7BDBB"),
                0f,
                10));

        jPanel8.setBorder(new FlatLineBorder(
                new Insets(0, 16, 0, 16),
                Color.decode("#E7BDBB"),
                1f,
                10));
        
        jPanelLvl.setBorder(new FlatLineBorder(
                new Insets(24, 24, 24, 24),
                Color.decode("#E7BDBB"),
                1f,
                10));
        jPanel7.setBorder(new FlatLineBorder(
                new Insets(24, 24, 24, 24),
                Color.decode("#E7BDBB"),
                1f,
                10));
        panelLengkung(jPanel5);
        panelLengkung(jPanellvl0);
        panelLengkung(jPanel19);
        panelLengkung(jPanel23);
        panelLengkung(jPanel27);
        panelLengkung(jPanel31);
        panelLengkung(jPanel35);
        panelLengkung(jPanel13);
        panelLengkung(jPanel14);
        panelLengkung(jPanel15);
        panelLengkung(jPanel16);

        panelLengkung1(jPanel18);
        panelLengkung1(jPanel21);
        panelLengkung1(jPanel25);
        panelLengkung1(jPanel29);
        panelLengkung1(jPanel33);
        panelLengkung1(jPanel37);
        //memanggil method untuk menampilkan data pengaturan ke dalam form
        loadPengaturan();

        loadLevel();
        
        FlatSVGIcon svg = new FlatSVGIcon("posseblakratu/icon/logopos.svg");
        setIconImage(svg.getImage());
    }

    void panelLengkung1(JPanel p) {

        p.setBorder(new FlatLineBorder(
                new Insets(4, 12, 4, 12),
                Color.decode("#E7BDBB"),
                1f,
                10));

    }

    void panelLengkung(JPanel p) {

        p.setBorder(new FlatLineBorder(
                new Insets(3, 3, 3, 3),
                Color.decode("#E7BDBB"),
                1f,
                10));

    }

    //membuat method load data pengaturan dari database ke form
    void loadPengaturan() {

        //query SQL untuk mengambil data pengaturan
        String sql = "SELECT * FROM pengaturan LIMIT 1";

        try {
            //membuka koneksi ke database
            Connection conn = Koneksi.konek();

            //menyiapkan statement SQL
            PreparedStatement ps = conn.prepareStatement(sql);

            //menjalankan query dan menyimpan hasilnya
            ResultSet rs = ps.executeQuery();

            //jika data ditemukan, isi semua field form
            if (rs.next()) {

                //mengisi field nama toko dari database
                txtNamaToko.setText(rs.getString("nama_umkm"));

                //mengisi field alamat toko dari database
                txtAlamatToko.setText(rs.getString("alamat"));

                //mengisi field nomor telepon dari database
                txtNoTelp.setText(rs.getString("no_telepon"));

                //mengisi field catatan / footer struk dari database
                txtCatatan.setText(rs.getString("footer_struk"));

                //mengambil path logo dari database
                String logoPath = rs.getString("logo_toko");

                //menyimpan path logo ke label tPathFoto
                tPathFoto.setText(logoPath);

                //jika path logo tidak kosong, tampilkan gambar ke label logo
                Image logoImg = null;

                if (logoPath != null && !logoPath.isEmpty()) {
                    File f = new File(logoPath);
                    if (f.exists()) {
                        logoImg = new ImageIcon(logoPath).getImage();
                    }
                }

                //fallback ke logo default jika path tidak valid
                if (logoImg == null) {
                    java.net.URL url = getClass().getResource("/posseblakratu/asset/logo_default.png");
                    if (url != null) logoImg = new ImageIcon(url).getImage();
                }

                if (logoImg != null) {
                    logo.setText("");
                    logo.setIcon(new ImageIcon(logoImg.getScaledInstance(
                            logo.getWidth() > 0 ? logo.getWidth() : 150,
                            logo.getHeight() > 0 ? logo.getHeight() : 150,
                            Image.SCALE_SMOOTH)));
                }            }

        } catch (SQLException sQLException) {
            //menampilkan pesan error jika gagal mengambil data
            JOptionPane.showMessageDialog(null, "gagal mengambil data!");
        }
    }

    void loadLevel() {

        String sql = "SELECT * FROM level_pedas ORDER BY id_level";

        JTextField[] nama = {
            tNama0,
            tNama1,
            tNama2,
            tNama3,
            tNama4,
            tNama5
        };

        JTextField[] hargaField = {
            tHarga0,
            tHarga1,
            tHarga2,
            tHarga3,
            tHarga4,
            tHarga5
        };

        JLabel[] labelHarga = {
            lblHarga0,
            lblHarga1,
            lblHarga2,
            lblHarga3,
            lblHarga4,
            lblHarga5
        };

        try {

            Connection conn = Koneksi.konek();

            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                int idLevel = rs.getInt("id_level");
                String namaLevel = rs.getString("nama_level");
                int harga = rs.getInt("harga");

                nama[idLevel].setText(namaLevel);

                hargaField[idLevel].setText(String.valueOf(harga));

                if (harga == 0) {

                    labelHarga[idLevel].setText("Gratis");
                    labelHarga[idLevel].setForeground(new Color(46, 172, 92));

                } else {

                    labelHarga[idLevel].setText(FormatUang.format(harga));
                    labelHarga[idLevel].setForeground(new Color(220, 38, 38));

                }
            }

            rs.close();
            ps.close();
            conn.close();

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal mengambil data level pedas!"
            );

            e.printStackTrace();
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

        tPathFoto = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblPengaturan = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jScrollPane1.getVerticalScrollBar().setUnitIncrement(10);
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        lblLogoToko = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        btnPilihLogo = new javax.swing.JButton();
        jPanelLvl = new javax.swing.JPanel();
        lblInformasiToko = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jPanelL5 = new javax.swing.JPanel();
        jPanellvl0 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        tNama0 = new javax.swing.JTextField();
        lblHarga0 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        tHarga0 = new javax.swing.JTextField();
        jPanel10 = new javax.swing.JPanel();
        jPanel19 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        tNama1 = new javax.swing.JTextField();
        lblHarga1 = new javax.swing.JLabel();
        jPanel21 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        tHarga1 = new javax.swing.JTextField();
        jPanel22 = new javax.swing.JPanel();
        jPanel23 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        tNama2 = new javax.swing.JTextField();
        lblHarga2 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        tHarga2 = new javax.swing.JTextField();
        jPanel26 = new javax.swing.JPanel();
        jPanel27 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        tNama3 = new javax.swing.JTextField();
        lblHarga3 = new javax.swing.JLabel();
        jPanel29 = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        tHarga3 = new javax.swing.JTextField();
        jPanel30 = new javax.swing.JPanel();
        jPanel31 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        jPanel32 = new javax.swing.JPanel();
        tNama4 = new javax.swing.JTextField();
        lblHarga4 = new javax.swing.JLabel();
        jPanel33 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        tHarga4 = new javax.swing.JTextField();
        jPanel34 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jPanel36 = new javax.swing.JPanel();
        tNama5 = new javax.swing.JTextField();
        lblHarga5 = new javax.swing.JLabel();
        jPanel37 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        tHarga5 = new javax.swing.JTextField();
        btnSimpan = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        lblInformasiToko1 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jPanel15 = new javax.swing.JPanel();
        txtNoTelp = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jPanel13 = new javax.swing.JPanel();
        txtNamaToko = new javax.swing.JTextField();
        jPanel14 = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        txtAlamatToko = new javax.swing.JTextArea();
        jPanel16 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtCatatan = new javax.swing.JTextArea();

        tPathFoto.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("POS System");

        jPanel1.setBackground(new java.awt.Color(245, 241, 240));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));
        jPanel1.setPreferredSize(new java.awt.Dimension(1280, 80));

        lblPengaturan.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 20)); // NOI18N
        lblPengaturan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconKeluar.png"))); // NOI18N
        lblPengaturan.setText("Pengaturan");
        lblPengaturan.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 23, 1, 1));
        lblPengaturan.setIconTextGap(15);
        lblPengaturan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblPengaturanMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1362, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addComponent(lblPengaturan, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 1161, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 79, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(lblPengaturan, javax.swing.GroupLayout.DEFAULT_SIZE, 79, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(251, 248, 255));

        jPanel3.setBackground(new java.awt.Color(251, 248, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel4.setBackground(new java.awt.Color(251, 248, 255));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));
        jPanel5.setPreferredSize(new java.awt.Dimension(720, 364));
        jPanel5.setRequestFocusEnabled(false);
        jPanel5.setVerifyInputWhenFocusTarget(false);

        lblLogoToko.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 18)); // NOI18N
        lblLogoToko.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconGaleri.png"))); // NOI18N
        lblLogoToko.setText("Logo Toko");
        lblLogoToko.setIconTextGap(10);

        logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/logo.png"))); // NOI18N
        logo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        jLabel4.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 14)); // NOI18N
        jLabel4.setText("Ganti Logo");

        jLabel5.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel5.setText("Format yang didukung: JPG, JPEG, PNG");

        jLabel6.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel6.setText("Ukuran maksimal: 5 MB");

        jLabel7.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel7.setText("Rekomendasi: gambar persegi (1:1)");

        jLabel8.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Preview Logo");

        jPanel6.setBackground(new java.awt.Color(240, 239, 255));

        jLabel9.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(91, 75, 185));
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconSeru.png"))); // NOI18N
        jLabel9.setText("Logo akan otomatis tampil di halaman login dan di bagian atas struk cetak setelah disimpan.");
        jLabel9.setIconTextGap(10);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 644, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, 30, Short.MAX_VALUE)
                .addContainerGap())
        );

        btnPilihLogo.setBackground(new java.awt.Color(215, 4, 39));
        btnPilihLogo.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 16)); // NOI18N
        btnPilihLogo.setForeground(new java.awt.Color(255, 255, 255));
        btnPilihLogo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconUpload.png"))); // NOI18N
        btnPilihLogo.setText("Pilih Foto Logo");
        btnPilihLogo.setBorderPainted(false);
        btnPilihLogo.addActionListener(this::btnPilihLogoActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblLogoToko, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel5Layout.createSequentialGroup()
                                .addComponent(logo)
                                .addGap(29, 29, 29)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(btnPilihLogo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(24, 24, 24))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(lblLogoToko, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(logo, javax.swing.GroupLayout.DEFAULT_SIZE, 178, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(31, 31, 31)
                                .addComponent(jLabel5)
                                .addGap(4, 4, 4)
                                .addComponent(jLabel6)
                                .addGap(4, 4, 4)
                                .addComponent(jLabel7))
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(28, 28, 28)
                        .addComponent(btnPilihLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addGap(24, 24, 24)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        jPanelLvl.setBackground(new java.awt.Color(255, 255, 255));
        jPanelLvl.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(24, 24, 24, 24)));
        jPanelLvl.setPreferredSize(new java.awt.Dimension(720, 550));
        jPanelLvl.setRequestFocusEnabled(false);
        jPanelLvl.setVerifyInputWhenFocusTarget(false);

        lblInformasiToko.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 18)); // NOI18N
        lblInformasiToko.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/flameIcon.png"))); // NOI18N
        lblInformasiToko.setText("Harga Level Pedas");
        lblInformasiToko.setIconTextGap(10);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(0, 16, 0, 16)));
        jPanel8.setLayout(new java.awt.GridLayout(6, 1));

        jPanelL5.setBackground(new java.awt.Color(255, 255, 255));
        jPanelL5.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));

        jPanellvl0.setBackground(new java.awt.Color(252, 230, 219));
        jPanellvl0.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanellvl0.setLayout(new java.awt.CardLayout());

        jLabel1.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(220, 38, 38));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("0");
        jPanellvl0.add(jLabel1, "card2");

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel17.setLayout(new java.awt.GridLayout(2, 0));

        tNama0.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama0.setText("Ratu Takut Pedas");
        tNama0.setBorder(null);
        jPanel17.add(tNama0);

        lblHarga0.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga0.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga0.setText("Gratis");
        jPanel17.add(lblHarga0);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel18.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel18.setLayout(new java.awt.BorderLayout());

        jLabel10.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel10.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel10.setText("Rp");
        jPanel18.add(jLabel10, java.awt.BorderLayout.LINE_START);

        tHarga0.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga0.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga0.setText("0");
        tHarga0.setBorder(null);
        tHarga0.addActionListener(this::tHarga0ActionPerformed);
        jPanel18.add(tHarga0, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanelL5Layout = new javax.swing.GroupLayout(jPanelL5);
        jPanelL5.setLayout(jPanelL5Layout);
        jPanelL5Layout.setHorizontalGroup(
            jPanelL5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelL5Layout.createSequentialGroup()
                .addComponent(jPanellvl0, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanelL5Layout.setVerticalGroup(
            jPanelL5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelL5Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanelL5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel18, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel17, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanellvl0, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanelL5);

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));

        jPanel19.setBackground(new java.awt.Color(252, 230, 219));
        jPanel19.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel19.setLayout(new java.awt.CardLayout());

        jLabel11.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(220, 38, 38));
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setText("1");
        jPanel19.add(jLabel11, "card2");

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel20.setLayout(new java.awt.GridLayout(2, 0));

        tNama1.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama1.setText("Ratu Baik");
        tNama1.setBorder(null);
        jPanel20.add(tNama1);

        lblHarga1.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga1.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga1.setText("Gratis");
        jPanel20.add(lblHarga1);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel21.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel21.setLayout(new java.awt.BorderLayout());

        jLabel14.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel14.setText("Rp");
        jPanel21.add(jLabel14, java.awt.BorderLayout.LINE_START);

        tHarga1.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga1.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga1.setText("0");
        tHarga1.setBorder(null);
        tHarga1.addActionListener(this::tHarga1ActionPerformed);
        jPanel21.add(tHarga1, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel21, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel20, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel19, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanel10);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));

        jPanel23.setBackground(new java.awt.Color(252, 230, 219));
        jPanel23.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel23.setLayout(new java.awt.CardLayout());

        jLabel16.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(220, 38, 38));
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel16.setText("2");
        jPanel23.add(jLabel16, "card2");

        jPanel24.setBackground(new java.awt.Color(255, 255, 255));
        jPanel24.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel24.setLayout(new java.awt.GridLayout(2, 0));

        tNama2.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama2.setText("Ratu Santuy");
        tNama2.setBorder(null);
        jPanel24.add(tNama2);

        lblHarga2.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga2.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga2.setText("Gratis");
        jPanel24.add(lblHarga2);

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel25.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel25.setLayout(new java.awt.BorderLayout());

        jLabel19.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("Rp");
        jPanel25.add(jLabel19, java.awt.BorderLayout.LINE_START);

        tHarga2.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga2.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga2.setText("0");
        tHarga2.setBorder(null);
        tHarga2.addActionListener(this::tHarga2ActionPerformed);
        jPanel25.add(tHarga2, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addComponent(jPanel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel25, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel24, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel23, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanel22);

        jPanel26.setBackground(new java.awt.Color(255, 255, 255));
        jPanel26.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));

        jPanel27.setBackground(new java.awt.Color(252, 230, 219));
        jPanel27.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel27.setLayout(new java.awt.CardLayout());

        jLabel20.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(220, 38, 38));
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel20.setText("3");
        jPanel27.add(jLabel20, "card2");

        jPanel28.setBackground(new java.awt.Color(255, 255, 255));
        jPanel28.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel28.setLayout(new java.awt.GridLayout(2, 0));

        tNama3.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama3.setText("Ratu Judes");
        tNama3.setBorder(null);
        jPanel28.add(tNama3);

        lblHarga3.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga3.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga3.setText("Gratis");
        jPanel28.add(lblHarga3);

        jPanel29.setBackground(new java.awt.Color(255, 255, 255));
        jPanel29.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel29.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel29.setLayout(new java.awt.BorderLayout());

        jLabel26.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setText("Rp");
        jPanel29.add(jLabel26, java.awt.BorderLayout.LINE_START);

        tHarga3.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga3.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga3.setText("0");
        tHarga3.setBorder(null);
        tHarga3.addActionListener(this::tHarga3ActionPerformed);
        jPanel29.add(tHarga3, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addComponent(jPanel27, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel28, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel29, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel29, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel28, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel27, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanel26);

        jPanel30.setBackground(new java.awt.Color(255, 255, 255));
        jPanel30.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(231, 189, 187)));

        jPanel31.setBackground(new java.awt.Color(252, 230, 219));
        jPanel31.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel31.setLayout(new java.awt.CardLayout());

        jLabel27.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(220, 38, 38));
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("4");
        jPanel31.add(jLabel27, "card2");

        jPanel32.setBackground(new java.awt.Color(255, 255, 255));
        jPanel32.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel32.setLayout(new java.awt.GridLayout(2, 0));

        tNama4.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama4.setText("Ratu Marah");
        tNama4.setBorder(null);
        jPanel32.add(tNama4);

        lblHarga4.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga4.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga4.setText("Gratis");
        jPanel32.add(lblHarga4);

        jPanel33.setBackground(new java.awt.Color(255, 255, 255));
        jPanel33.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel33.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel33.setLayout(new java.awt.BorderLayout());

        jLabel30.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel30.setText("Rp");
        jPanel33.add(jLabel30, java.awt.BorderLayout.LINE_START);

        tHarga4.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga4.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga4.setText("0");
        tHarga4.setBorder(null);
        tHarga4.addActionListener(this::tHarga4ActionPerformed);
        jPanel33.add(tHarga4, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addComponent(jPanel31, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel32, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel33, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel33, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel32, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel31, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanel30);

        jPanel34.setBackground(new java.awt.Color(255, 255, 255));
        jPanel34.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 0, new java.awt.Color(231, 189, 187)));

        jPanel35.setBackground(new java.awt.Color(252, 230, 219));
        jPanel35.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel35.setLayout(new java.awt.CardLayout());

        jLabel31.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 20)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(220, 38, 38));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel31.setText("5");
        jPanel35.add(jLabel31, "card2");

        jPanel36.setBackground(new java.awt.Color(255, 255, 255));
        jPanel36.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel36.setLayout(new java.awt.GridLayout(2, 0));

        tNama5.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 13)); // NOI18N
        tNama5.setText("Ratu Ngamuk");
        tNama5.setBorder(null);
        jPanel36.add(tNama5);

        lblHarga5.setFont(new java.awt.Font("Plus Jakarta Sans Medium", 0, 13)); // NOI18N
        lblHarga5.setForeground(new java.awt.Color(46, 172, 92));
        lblHarga5.setText("Gratis");
        jPanel36.add(lblHarga5);

        jPanel37.setBackground(new java.awt.Color(255, 255, 255));
        jPanel37.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(4, 12, 4, 12)));
        jPanel37.setPreferredSize(new java.awt.Dimension(40, 40));
        jPanel37.setLayout(new java.awt.BorderLayout());

        jLabel34.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 15)); // NOI18N
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel34.setText("Rp");
        jPanel37.add(jLabel34, java.awt.BorderLayout.LINE_START);

        tHarga5.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 17)); // NOI18N
        tHarga5.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        tHarga5.setText("0");
        tHarga5.setBorder(null);
        tHarga5.addActionListener(this::tHarga5ActionPerformed);
        jPanel37.add(tHarga5, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel34Layout = new javax.swing.GroupLayout(jPanel34);
        jPanel34.setLayout(jPanel34Layout);
        jPanel34Layout.setHorizontalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel34Layout.createSequentialGroup()
                .addComponent(jPanel35, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel36, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 269, Short.MAX_VALUE)
                .addComponent(jPanel37, javax.swing.GroupLayout.PREFERRED_SIZE, 157, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel34Layout.setVerticalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel34Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel37, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel36, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel35, 39, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13))
        );

        jPanel8.add(jPanel34);

        javax.swing.GroupLayout jPanelLvlLayout = new javax.swing.GroupLayout(jPanelLvl);
        jPanelLvl.setLayout(jPanelLvlLayout);
        jPanelLvlLayout.setHorizontalGroup(
            jPanelLvlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblInformasiToko, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanelLvlLayout.setVerticalGroup(
            jPanelLvlLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelLvlLayout.createSequentialGroup()
                .addComponent(lblInformasiToko, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, 410, Short.MAX_VALUE))
        );

        btnSimpan.setBackground(new java.awt.Color(215, 4, 39));
        btnSimpan.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 16)); // NOI18N
        btnSimpan.setForeground(new java.awt.Color(255, 255, 255));
        btnSimpan.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconSimpan.png"))); // NOI18N
        btnSimpan.setText("Simpan Perubahan");
        btnSimpan.setBorderPainted(false);
        btnSimpan.setIconTextGap(10);
        btnSimpan.addActionListener(this::btnSimpanActionPerformed);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)), javax.swing.BorderFactory.createEmptyBorder(24, 24, 24, 24)));
        jPanel7.setPreferredSize(new java.awt.Dimension(720, 550));
        jPanel7.setRequestFocusEnabled(false);
        jPanel7.setVerifyInputWhenFocusTarget(false);

        lblInformasiToko1.setFont(new java.awt.Font("Plus Jakarta Sans SemiBold", 0, 18)); // NOI18N
        lblInformasiToko1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/posseblakratu/icon/IconToko.png"))); // NOI18N
        lblInformasiToko1.setText("Informasi Toko");
        lblInformasiToko1.setIconTextGap(10);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));

        jLabel15.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jLabel15.setText(" Nama Toko");

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));

        txtNoTelp.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        txtNoTelp.setText("08123456789");
        txtNoTelp.setBorder(null);
        txtNoTelp.setMargin(new java.awt.Insets(10, 10, 10, 6));

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(txtNoTelp, javax.swing.GroupLayout.PREFERRED_SIZE, 657, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNoTelp, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                .addContainerGap())
        );

        jLabel23.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jLabel23.setText(" Catatan / footer struk");

        jLabel22.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jLabel22.setText(" Nomor Telepon");

        jLabel21.setFont(new java.awt.Font("Plus Jakarta Sans", 1, 14)); // NOI18N
        jLabel21.setText(" Alamat");

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));

        txtNamaToko.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        txtNamaToko.setText("RATU SEBLAK");
        txtNamaToko.setBorder(null);
        txtNamaToko.setMargin(new java.awt.Insets(10, 10, 10, 6));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(txtNamaToko)
                .addContainerGap())
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtNamaToko, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));

        jScrollPane4.setBorder(null);
        jScrollPane4.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane4.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtAlamatToko.setColumns(20);
        txtAlamatToko.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        txtAlamatToko.setRows(5);
        txtAlamatToko.setText("Jl. Lawu, No. 06, RT 03 / RW 01\nKec. Berbek (Timur Pasar Berbek)");
        jScrollPane4.setViewportView(txtAlamatToko);

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPane4)
                .addContainerGap())
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 47, Short.MAX_VALUE)
                .addContainerGap())
        );

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(231, 189, 187)));

        jScrollPane5.setBorder(null);
        jScrollPane5.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane5.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtCatatan.setColumns(20);
        txtCatatan.setFont(new java.awt.Font("Plus Jakarta Sans", 0, 16)); // NOI18N
        txtCatatan.setRows(5);
        txtCatatan.setText("Terima Kasih Atas Kunjungan Anda!\nSilakan datang kembali");
        jScrollPane5.setViewportView(txtCatatan);

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jScrollPane5)
                .addContainerGap())
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5, javax.swing.GroupLayout.DEFAULT_SIZE, 54, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createSequentialGroup()
                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 679, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel22, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel22)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel23)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblInformasiToko1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, 0))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(lblInformasiToko1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap(294, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnSimpan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 735, Short.MAX_VALUE)
                    .addComponent(jPanelLvl, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 735, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 735, Short.MAX_VALUE))
                .addContainerGap(325, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jPanelLvl, javax.swing.GroupLayout.PREFERRED_SIZE, 508, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 464, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(btnSimpan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16))
        );

        jScrollPane1.setViewportView(jPanel4);

        jPanel3.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, 640, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void lblPengaturanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblPengaturanMouseClicked

        //menyimpan state window sebelum menutup frame
        int windowState = getExtendedState();
        java.awt.Rectangle bounds = getBounds();

        if (frameMain != null) {
            //jika ada referensi frameMain, tampilkan kembali tanpa membuat instance baru
            if (windowState == javax.swing.JFrame.MAXIMIZED_BOTH) {
                frameMain.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
            } else {
                frameMain.setBounds(bounds);
            }
            frameMain.setVisible(true);
        } else {
            //fallback: buat instance baru jika referensi tidak tersedia
            FrameMain newFrameMain = new FrameMain();
            if (windowState == javax.swing.JFrame.MAXIMIZED_BOTH) {
                newFrameMain.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
            } else {
                newFrameMain.setBounds(bounds);
            }
            newFrameMain.setVisible(true);
        }
        dispose();

    }//GEN-LAST:event_lblPengaturanMouseClicked

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed

        //mengambil teks dari field nama toko
        String namaToko = txtNamaToko.getText();

        //mengambil teks dari field alamat toko
        String alamat = txtAlamatToko.getText();

        //mengambil teks dari field nomor telepon
        String noTelp = txtNoTelp.getText();

        //mengambil teks dari field catatan / footer struk
        String catatan = txtCatatan.getText();

        //mengambil id pengguna yang sedang login dari session
        String idPengguna = FrameLogin.getIdPengguna();

        //mengambil path logo dari label tPathFoto
        String logoPath = tPathFoto.getText();

        try {
            //query SQL untuk memperbarui data pengaturan berdasarkan id pengguna
            String sql = "UPDATE pengaturan SET nama_umkm=?, alamat=?, no_telepon=?, logo_toko=?, footer_struk=? WHERE id_pengguna=?";

            //membuka koneksi ke database
            Connection conn = Koneksi.konek();

            //menyiapkan statement SQL dengan parameter
            PreparedStatement statement = conn.prepareStatement(sql);

            //mengisi nilai parameter
            statement.setString(1, namaToko);
            statement.setString(2, alamat);
            statement.setString(3, noTelp);
            statement.setString(4, logoPath);
            statement.setString(5, catatan);
            statement.setString(6, idPengguna);

            //menjalankan query pembaruan
            statement.execute();

            JTextField[] namaLevel = {
                tNama0, tNama1, tNama2,
                tNama3, tNama4, tNama5
            };

            JTextField[] hargaLevel = {
                tHarga0, tHarga1, tHarga2,
                tHarga3, tHarga4, tHarga5
            };

            String sqlLevel = "UPDATE level_pedas SET nama_level=?, harga=?, id_pengguna_update=? WHERE id_level=?";

            PreparedStatement psLevel = conn.prepareStatement(sqlLevel);

            for (int i = 0; i < 6; i++) {

                psLevel.setString(1, namaLevel[i].getText());

                psLevel.setInt(2, Integer.parseInt(hargaLevel[i].getText()));

                psLevel.setString(3, idPengguna);

                psLevel.setInt(4, i);

                psLevel.addBatch();

            }

            psLevel.executeBatch();

            //menampilkan pesan bahwa data berhasil diperbarui
            JOptionPane.showMessageDialog(null, "Data berhasil diperbarui!");

            //jika ada referensi ke FrameMain, panggil loadHeader untuk memperbarui nama toko di header
            if (frameMain != null) {
                frameMain.loadHeader();
            }

        } catch (SQLException e) {
            //menampilkan pesan jika terjadi kesalahan saat memperbarui data
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

        //memuat ulang data pengaturan ke form
        loadPengaturan();
        loadLevel();

    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnPilihLogoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPilihLogoActionPerformed

        //blok try digunakan untuk menangani kemungkinan error saat memilih dan memuat file gambar
        try {

            //membuat objek JFileChooser untuk membuka dialog pemilihan file
            JFileChooser chooser = new JFileChooser();

            //menampilkan dialog dan menyimpan hasil aksi pengguna (OK atau Cancel)
            int result = chooser.showOpenDialog(null);

            //mengecek apakah pengguna menekan tombol "Open" (OK)
            if (result == JFileChooser.APPROVE_OPTION) {

                //mengambil file yang dipilih oleh pengguna
                File file = chooser.getSelectedFile();

                //mengecek apakah file yang dipilih tidak null
                if (file != null) {

                    //membuat objek ImageIcon dari file gambar yang dipilih
                    ImageIcon icon = new ImageIcon(file.toString());

                    //mengubah ukuran gambar agar sesuai dengan label logo
                    Image image = icon.getImage().getScaledInstance(
                            logo.getWidth(),
                            logo.getHeight(),
                            Image.SCALE_SMOOTH
                    );

                    //membuat ImageIcon baru dari gambar yang telah diubah ukurannya
                    ImageIcon ic = new ImageIcon(image);

                    //menghapus teks pada label logo
                    logo.setText(null);

                    //menampilkan gambar (icon) ke dalam label logo
                    logo.setIcon(ic);

                    //menyimpan path sumber file
                    String sourcePath = file.getAbsolutePath();
                    File sourceFile = new File(sourcePath);

                    //menghapus file logo lama jika ada
                    String pathLama = tPathFoto.getText();
                    if (pathLama != null && !pathLama.isEmpty()) {
                        File fileLama = new File(pathLama);
                        if (fileLama.exists()) {
                            fileLama.delete();
                        }
                    }

                    //menentukan folder tujuan untuk menyimpan logo
                    //menggunakan folder AppData agar path tetap valid setelah di-bundle dengan jpackage
                    String appDataPath = System.getenv("APPDATA");
                    if (appDataPath == null || appDataPath.isEmpty()) {
                        appDataPath = System.getProperty("user.home");
                    }
                    String destinationFolderPath = appDataPath + File.separator + "SeblakPOSSystem" + File.separator + "logo" + File.separator;
                    File destinationFolder = new File(destinationFolderPath);

                    //jika folder tujuan belum ada, buat folder tersebut (termasuk parent)
                    if (!destinationFolder.exists()) {
                        destinationFolder.mkdirs();
                    }

                    //mengambil ekstensi file (contoh: jpg, png, dll)
                    String extension = sourcePath.substring(sourcePath.lastIndexOf('.') + 1);

                    //membuat nama file baru yang unik berdasarkan timestamp
                    String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
                    String destinationFileName = "logo-" + timestamp + "." + extension;

                    //membuat file tujuan dengan path dan nama file baru
                    File destinationFile = new File(destinationFolderPath + destinationFileName);

                    //menyalin file dari sumber ke tujuan
                    Files.copy(sourceFile.toPath(), destinationFile.toPath());

                    //menyimpan path logo baru ke label tPathFoto
                    tPathFoto.setText(destinationFile.getPath());
                }

            } else {

                //jika pengguna menekan tombol Cancel, tampilkan pesan ke konsol
                System.out.println("Pemilihan file dibatalkan oleh pengguna.");
            }

        } catch (HeadlessException e) {

            //menangani error jika terjadi kesalahan saat memilih atau memuat file gambar
            JOptionPane.showMessageDialog(null, "Error Upload: " + e.getMessage());

        } catch (IOException e) {

            //menangani error jika terjadi kesalahan saat menyalin file gambar
            JOptionPane.showMessageDialog(null, "Gagal upload file: " + e.getMessage());
        }

    }//GEN-LAST:event_btnPilihLogoActionPerformed

    private void tHarga0ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga0ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga0ActionPerformed

    private void tHarga1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga1ActionPerformed

    private void tHarga2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga2ActionPerformed

    private void tHarga3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga3ActionPerformed

    private void tHarga4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga4ActionPerformed

    private void tHarga5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tHarga5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tHarga5ActionPerformed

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
            UIManager.put("Button.arc", 10);
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException unsupportedLookAndFeelException) {
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FramePengaturan().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnPilihLogo;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JPanel jPanelL5;
    private javax.swing.JPanel jPanelLvl;
    private javax.swing.JPanel jPanellvl0;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JLabel lblHarga0;
    private javax.swing.JLabel lblHarga1;
    private javax.swing.JLabel lblHarga2;
    private javax.swing.JLabel lblHarga3;
    private javax.swing.JLabel lblHarga4;
    private javax.swing.JLabel lblHarga5;
    private javax.swing.JLabel lblInformasiToko;
    private javax.swing.JLabel lblInformasiToko1;
    private javax.swing.JLabel lblLogoToko;
    private javax.swing.JLabel lblPengaturan;
    private javax.swing.JLabel logo;
    private javax.swing.JTextField tHarga0;
    private javax.swing.JTextField tHarga1;
    private javax.swing.JTextField tHarga2;
    private javax.swing.JTextField tHarga3;
    private javax.swing.JTextField tHarga4;
    private javax.swing.JTextField tHarga5;
    private javax.swing.JTextField tNama0;
    private javax.swing.JTextField tNama1;
    private javax.swing.JTextField tNama2;
    private javax.swing.JTextField tNama3;
    private javax.swing.JTextField tNama4;
    private javax.swing.JTextField tNama5;
    private javax.swing.JLabel tPathFoto;
    private javax.swing.JTextArea txtAlamatToko;
    private javax.swing.JTextArea txtCatatan;
    private javax.swing.JTextField txtNamaToko;
    private javax.swing.JTextField txtNoTelp;
    // End of variables declaration//GEN-END:variables
}
