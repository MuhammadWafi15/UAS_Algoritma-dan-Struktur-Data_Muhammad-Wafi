package uas.silumbung;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.io.IOException;
import java.util.List;
import java.util.Vector;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/**
 * GUI Swing sederhana (fitur pengayaan) dengan palet sage dan krem yang lembut.
 * Seluruh aksi memanggil lapisan layanan yang sama dengan menu konsol.
 *
 * @author Muhammad Wafi
 */
public class GuiLumbung extends JFrame {

    // Palet warna: hijau sage + krem hangat, kontras rendah agar nyaman dilihat.
    private static final Color LATAR = new Color(0xF5, 0xF3, 0xEC);
    private static final Color PANEL = new Color(0xFB, 0xFA, 0xF6);
    private static final Color UTAMA = new Color(0x4E, 0x6E, 0x5D);
    private static final Color UTAMA_MUDA = new Color(0x7F, 0xA0, 0x8C);
    private static final Color TEKS = new Color(0x2E, 0x3A, 0x34);
    private static final Color GARIS = new Color(0xD8, 0xD5, 0xC8);

    private final LayananLumbung layanan;
    private final JLabel statusBar;

    private DefaultTableModel modelBarang;
    private DefaultTableModel modelAntrean;
    private DefaultTableModel modelPrioritas;
    private DefaultTableModel modelDonatur;
    private DefaultTableModel modelJalan;
    private javax.swing.DefaultListModel<String> modelRelawan;
    private JTextArea areaLaporan;
    private JTextArea areaRiwayat;
    private JTextArea areaDemo;
    private JComboBox<String> comboAsal;
    private JComboBox<String> comboTujuan;

    public GuiLumbung() throws IOException {
        super("SiLumbung - Bank Pangan dan Distribusi Donasi");
        this.layanan = new LayananLumbung();
        layanan.muatDataAwal();
        this.statusBar = new JLabel(" ");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 660));
        setLocationRelativeTo(null);
        getContentPane().setBackground(LATAR);
        setLayout(new BorderLayout());

        add(buatHeader(), BorderLayout.NORTH);
        add(buatTabs(), BorderLayout.CENTER);
        add(buatStatusBar(), BorderLayout.SOUTH);

        segarkanSemua();
        tampilkanPesan(layanan.getPesanTerakhir());
        pack();
    }

    // ------------------------------------------------------------------
    // Kerangka tampilan
    // ------------------------------------------------------------------
    private JPanel buatHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UTAMA);
        header.setBorder(new EmptyBorder(14, 22, 14, 22));

        JLabel judul = new JLabel("SiLumbung");
        judul.setFont(new Font("Segoe UI", Font.BOLD, 24));
        judul.setForeground(new Color(0xFA, 0xF8, 0xF0));

        JLabel sub = new JLabel("Bank pangan & distribusi donasi  |  SDG 2 Tanpa Kelaparan & SDG 12 Konsumsi Bertanggung Jawab");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(new Color(0xD6, 0xE2, 0xDA));

        JPanel teks = new JPanel();
        teks.setOpaque(false);
        teks.setLayout(new BoxLayout(teks, BoxLayout.Y_AXIS));
        teks.add(judul);
        teks.add(Box.createVerticalStrut(2));
        teks.add(sub);
        header.add(teks, BorderLayout.WEST);
        return header;
    }

    private JTabbedPane buatTabs() {
        JTabbedPane tabs = new JTabbedPane();
        tabs.setBackground(PANEL);
        tabs.setForeground(TEKS);
        tabs.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tabs.addTab("Barang (P10)", panelBarang());
        tabs.addTab("Permintaan (P13)", panelPermintaan());
        tabs.addTab("Relawan (P11)", panelRelawan());
        tabs.addTab("Donatur (P14)", panelDonatur());
        tabs.addTab("Rute (P15)", panelRute());
        tabs.addTab("Laporan (P09)", panelLaporan());
        tabs.addTab("Riwayat (P12)", panelRiwayat());
        tabs.addTab("Demo", panelDemo());
        return tabs;
    }

    private JPanel buatStatusBar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(0xEA, 0xE7, 0xDC));
        bar.setBorder(new EmptyBorder(6, 16, 6, 16));
        statusBar.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusBar.setForeground(TEKS);
        bar.add(statusBar, BorderLayout.CENTER);
        return bar;
    }

    // ------------------------------------------------------------------
    // Tab Barang
    // ------------------------------------------------------------------
    private JPanel panelBarang() {
        JPanel panel = panelDasar();
        modelBarang = new DefaultTableModel(new Object[]{"ID", "Nama", "Kategori", "Stok", "Satuan", "Kedaluwarsa", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JTable tabel = tabel(modelBarang);
        panel.add(scroll(tabel), BorderLayout.CENTER);

        JPanel form = panelForm(new GridLayout(0, 4, 8, 8));
        JTextField fId = field();
        JTextField fNama = field();
        JTextField fKategori = field();
        JSpinner fStok = new JSpinner(new SpinnerNumberModel(10, 0, 100000, 1));
        JTextField fSatuan = field();
        JTextField fExp = field();
        fExp.setText("2027-06-30");
        form.add(label("ID")); form.add(fId);
        form.add(label("Nama")); form.add(fNama);
        form.add(label("Kategori")); form.add(fKategori);
        form.add(label("Stok")); form.add(fStok);
        form.add(label("Satuan")); form.add(fSatuan);
        form.add(label("Kedaluwarsa")); form.add(fExp);

        JPanel aksi = new JPanel(new GridLayout(0, 4, 8, 8));
        aksi.setOpaque(false);
        JButton tambahBelakang = tombol("Tambah di belakang");
        tambahBelakang.addActionListener(e -> {
            Barang b = new Barang(fId.getText().trim(), fNama.getText().trim(), fKategori.getText().trim(),
                    (Integer) fStok.getValue(), fSatuan.getText().trim(), CsvUtil.parseTanggal(fExp.getText()));
            layanan.tambahBarang(b, false);
            segarkanBarang();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton tambahDepan = tombol("Tambah di depan");
        tambahDepan.addActionListener(e -> {
            Barang b = new Barang(fId.getText().trim(), fNama.getText().trim(), fKategori.getText().trim(),
                    (Integer) fStok.getValue(), fSatuan.getText().trim(), CsvUtil.parseTanggal(fExp.getText()));
            layanan.tambahBarang(b, true);
            segarkanBarang();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton hapus = tombol("Hapus");
        hapus.addActionListener(e -> {
            layanan.hapusBarang(fId.getText().trim());
            segarkanBarang();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton cari = tombol("Cari");
        cari.addActionListener(e -> {
            Barang b = layanan.cariBarang(fId.getText().trim());
            JOptionPane.showMessageDialog(this, b == null ? "Tidak ditemukan." : b.toString(),
                    "Hasil pencarian", JOptionPane.INFORMATION_MESSAGE);
        });
        aksi.add(tambahBelakang);
        aksi.add(tambahDepan);
        aksi.add(hapus);
        aksi.add(cari);

        JPanel bawah = new JPanel();
        bawah.setOpaque(false);
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(form);
        bawah.add(Box.createVerticalStrut(8));
        bawah.add(aksi);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanBarang() {
        modelBarang.setRowCount(0);
        for (Barang b : layanan.semuaBarang()) {
            modelBarang.addRow(new Object[]{b.getId(), b.getNama(), b.getKategori(), b.getStok(),
                b.getSatuan(), b.getKedaluwarsa(), b.status()});
        }
    }

    // ------------------------------------------------------------------
    // Tab Permintaan
    // ------------------------------------------------------------------
    private JPanel panelPermintaan() {
        JPanel panel = panelDasar();
        modelAntrean = new DefaultTableModel(new Object[]{"No", "Nama", "Desa", "Jiwa", "Prioritas", "Kebutuhan"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        modelPrioritas = new DefaultTableModel(new Object[]{"Prioritas", "Nama", "Jiwa"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        JPanel tengah = new JPanel(new GridLayout(1, 2, 10, 0));
        tengah.setOpaque(false);
        tengah.add(panelBerjudul("Antrean FIFO", scroll(tabel(modelAntrean))));
        tengah.add(panelBerjudul("Urutan prioritas (heap buatan sendiri)", scroll(tabel(modelPrioritas))));
        panel.add(tengah, BorderLayout.CENTER);

        JPanel form = panelForm(new GridLayout(0, 4, 8, 8));
        JTextField fNama = field();
        JTextField fDesa = field();
        JSpinner fJiwa = new JSpinner(new SpinnerNumberModel(4, 1, 50, 1));
        JSpinner fPrioritas = new JSpinner(new SpinnerNumberModel(3, 1, 5, 1));
        JTextField fKebutuhan = field();
        form.add(label("Nama KK")); form.add(fNama);
        form.add(label("Desa")); form.add(fDesa);
        form.add(label("Jumlah jiwa")); form.add(fJiwa);
        form.add(label("Prioritas 1-5")); form.add(fPrioritas);
        form.add(label("Kebutuhan")); form.add(fKebutuhan);

        JPanel aksi = new JPanel(new GridLayout(0, 3, 8, 8));
        aksi.setOpaque(false);
        JButton daftar = tombol("Daftarkan");
        daftar.addActionListener(e -> {
            layanan.daftarPermintaan(new Penerima(layanan.nomorPenerimaBerikutnya(),
                    fNama.getText().trim(), fDesa.getText().trim(), (Integer) fJiwa.getValue(),
                    (Integer) fPrioritas.getValue(), fKebutuhan.getText().trim()));
            segarkanPermintaan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton layani = tombol("Layani terlama");
        layani.addActionListener(e -> {
            layanan.layaniBerikutnya();
            segarkanPermintaan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton layaniPrioritas = tombol("Layani termendesak");
        layaniPrioritas.addActionListener(e -> {
            layanan.layaniPalingMendesak();
            segarkanPermintaan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        aksi.add(daftar);
        aksi.add(layani);
        aksi.add(layaniPrioritas);

        JPanel bawah = new JPanel();
        bawah.setOpaque(false);
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(form);
        bawah.add(Box.createVerticalStrut(8));
        bawah.add(aksi);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanPermintaan() {
        modelAntrean.setRowCount(0);
        int no = 1;
        for (Penerima p : layanan.isiAntrean()) {
            modelAntrean.addRow(new Object[]{no++, p.getNama(), p.getDesa(), p.getJumlahJiwa(),
                p.labelPrioritas(), p.getKebutuhan()});
        }
        modelPrioritas.setRowCount(0);
        for (Penerima p : layanan.isiAntreanPrioritas()) {
            modelPrioritas.addRow(new Object[]{p.labelPrioritas(), p.getNama(), p.getJumlahJiwa()});
        }
    }

    // ------------------------------------------------------------------
    // Tab Relawan
    // ------------------------------------------------------------------
    private JPanel panelRelawan() {
        JPanel panel = panelDasar();
        modelRelawan = new javax.swing.DefaultListModel<>();
        javax.swing.JList<String> daftar = new javax.swing.JList<>(modelRelawan);
        daftar.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        daftar.setBackground(PANEL);
        daftar.setForeground(TEKS);
        panel.add(panelBerjudul("Giliran melingkar (mulai dari giliran aktif)", scroll(daftar)), BorderLayout.CENTER);

        JPanel form = panelForm(new GridLayout(0, 4, 8, 8));
        JTextField fNama = field();
        JTextField fWilayah = field();
        form.add(label("Nama")); form.add(fNama);
        form.add(label("Wilayah")); form.add(fWilayah);

        JPanel aksi = new JPanel(new GridLayout(0, 3, 8, 8));
        aksi.setOpaque(false);
        JButton tambah = tombol("Tambah relawan");
        tambah.addActionListener(e -> {
            layanan.tambahRelawan(fNama.getText().trim(), fWilayah.getText().trim());
            segarkanRelawan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton hapus = tombol("Hapus (id terpilih)");
        hapus.addActionListener(e -> {
            int idx = daftar.getSelectedIndex();
            if (idx >= 0) {
                layanan.hapusRelawan(idx + 1);
            }
            segarkanRelawan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton giliran = tombol("Beri giliran berikutnya");
        giliran.addActionListener(e -> {
            layanan.giliranBerikutnya();
            segarkanRelawan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        aksi.add(tambah);
        aksi.add(hapus);
        aksi.add(giliran);

        JPanel bawah = new JPanel();
        bawah.setOpaque(false);
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(form);
        bawah.add(Box.createVerticalStrut(8));
        bawah.add(aksi);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanRelawan() {
        modelRelawan.clear();
        for (Relawan r : layanan.semuaRelawan()) {
            modelRelawan.addElement(r.toString());
        }
    }

    // ------------------------------------------------------------------
    // Tab Donatur
    // ------------------------------------------------------------------
    private JPanel panelDonatur() {
        JPanel panel = panelDasar();
        modelDonatur = new DefaultTableModel(new Object[]{"ID", "Nama", "Alamat", "Telepon", "Total Donasi"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        panel.add(scroll(tabel(modelDonatur)), BorderLayout.CENTER);

        JPanel form = panelForm(new GridLayout(0, 4, 8, 8));
        JTextField fId = field();
        JTextField fNama = field();
        JTextField fAlamat = field();
        JTextField fTelepon = field();
        JTextField fTotal = field();
        form.add(label("ID (cari/hapus)")); form.add(fId);
        form.add(label("Nama")); form.add(fNama);
        form.add(label("Alamat")); form.add(fAlamat);
        form.add(label("Telepon")); form.add(fTelepon);
        form.add(label("Total donasi")); form.add(fTotal);

        JPanel aksi = new JPanel(new GridLayout(0, 4, 8, 8));
        aksi.setOpaque(false);
        JButton inorder = tombol("Inorder");
        inorder.addActionListener(e -> { segarkanDonatur(layanan.donaturInorder()); tampilkanPesan("Traversal inorder (terurut naik)."); });
        JButton preorder = tombol("Preorder");
        preorder.addActionListener(e -> { segarkanDonatur(layanan.donaturPreorder()); tampilkanPesan("Traversal preorder."); });
        JButton postorder = tombol("Postorder");
        postorder.addActionListener(e -> { segarkanDonatur(layanan.donaturPostorder()); tampilkanPesan("Traversal postorder."); });
        JButton cari = tombol("Cari / Min / Max");
        cari.addActionListener(e -> {
            Donatur d = layanan.cariDonatur(CsvUtil.parseInt(fId.getText(), -1));
            String info = d == null ? "ID tidak ditemukan." : "Ditemukan: " + d.getNama();
            info += "\nMin ID: " + layanan.donaturMin().getId() + " | Max ID: " + layanan.donaturMax().getId()
                    + "\nTinggi BST: " + layanan.tinggiBst()
                    + "\nTotal donasi rekursif: Rp" + String.format("%,.0f", layanan.totalDonasiRekursif());
            JOptionPane.showMessageDialog(this, info, "Pencarian BST", JOptionPane.INFORMATION_MESSAGE);
        });
        JButton tambah = tombol("Tambah");
        tambah.addActionListener(e -> {
            layanan.tambahDonatur(fNama.getText().trim(), fAlamat.getText().trim(), fTelepon.getText().trim(),
                    CsvUtil.parseDouble(fTotal.getText(), 0));
            segarkanDonatur(layanan.donaturInorder());
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton hapus = tombol("Hapus");
        hapus.addActionListener(e -> {
            layanan.hapusDonatur(CsvUtil.parseInt(fId.getText(), -1));
            segarkanDonatur(layanan.donaturInorder());
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton simpan = tombol("Simpan CSV");
        simpan.addActionListener(e -> simpanCsv());
        JButton segarkan = tombol("Segarkan");
        segarkan.addActionListener(e -> segarkanDonatur(layanan.donaturInorder()));
        aksi.add(inorder);
        aksi.add(preorder);
        aksi.add(postorder);
        aksi.add(cari);
        aksi.add(tambah);
        aksi.add(hapus);
        aksi.add(simpan);
        aksi.add(segarkan);

        JPanel bawah = new JPanel();
        bawah.setOpaque(false);
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(form);
        bawah.add(Box.createVerticalStrut(8));
        bawah.add(aksi);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanDonatur(List<Donatur> daftar) {
        modelDonatur.setRowCount(0);
        for (Donatur d : daftar) {
            modelDonatur.addRow(new Object[]{"D" + String.format("%03d", d.getId()), d.getNama(),
                d.getAlamat(), d.getTelepon(), "Rp" + String.format("%,.0f", d.getTotalDonasi())});
        }
    }

    // ------------------------------------------------------------------
    // Tab Rute
    // ------------------------------------------------------------------
    private JPanel panelRute() {
        JPanel panel = panelDasar();
        modelJalan = new DefaultTableModel(new Object[]{"Jalan A - B", "Jarak (km)", "Waktu (menit)", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        panel.add(scroll(tabel(modelJalan)), BorderLayout.CENTER);

        JPanel form = panelForm(new GridLayout(0, 4, 8, 8));
        comboAsal = new JComboBox<>();
        comboTujuan = new JComboBox<>();
        form.add(label("Dari")); form.add(comboAsal);
        form.add(label("Ke")); form.add(comboTujuan);

        JPanel aksi = new JPanel(new GridLayout(0, 4, 8, 8));
        aksi.setOpaque(false);
        JButton rute = tombol("Rute tercepat (Dijkstra)");
        rute.addActionListener(e -> {
            String hasil = layanan.ruteTercepat(String.valueOf(comboAsal.getSelectedItem()),
                    String.valueOf(comboTujuan.getSelectedItem()));
            tampilkanPesan(hasil == null ? layanan.getPesanTerakhir() : hasil);
        });
        JButton tutup = tombol("Tutup / buka jalan");
        tutup.addActionListener(e -> {
            String a = String.valueOf(comboAsal.getSelectedItem());
            String b = String.valueOf(comboTujuan.getSelectedItem());
            boolean sekarangDitutup = layanan.getGraf().cariSisi(
                    layanan.cariSimpulBerdasarkanKode(a), layanan.cariSimpulBerdasarkanKode(b)) != null
                    && layanan.getGraf().cariSisi(layanan.cariSimpulBerdasarkanKode(a),
                            layanan.cariSimpulBerdasarkanKode(b)).isDitutup();
            layanan.tutupJalan(a, b, !sekarangDitutup);
            segarkanJalan();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        JButton bfs = tombol("BFS dari asal");
        bfs.addActionListener(e -> tampilkanPesan("BFS: " + urutanKode(
                layanan.getGraf().bfs(layanan.cariSimpulBerdasarkanKode(
                        String.valueOf(comboAsal.getSelectedItem()))))));
        JButton cek = tombol("Cek keterhubungan");
        cek.addActionListener(e -> tampilkanPesan("Komponen terhubung: "
                + layanan.getGraf().komponenTerhubung().size() + " | terhubung penuh: "
                + layanan.getGraf().terhubungPenuh() + " | terisolasi: "
                + layanan.getGraf().simpulTerisolasi().size()));
        aksi.add(rute);
        aksi.add(tutup);
        aksi.add(bfs);
        aksi.add(cek);

        JPanel bawah = new JPanel();
        bawah.setOpaque(false);
        bawah.setLayout(new BoxLayout(bawah, BoxLayout.Y_AXIS));
        bawah.add(form);
        bawah.add(Box.createVerticalStrut(8));
        bawah.add(aksi);
        panel.add(bawah, BorderLayout.SOUTH);
        return panel;
    }

    private String urutanKode(List<Integer> indeks) {
        StringBuilder sb = new StringBuilder();
        for (int i : indeks) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(layanan.getGraf().getSimpul(i).getKode());
        }
        return sb.toString();
    }

    private void segarkanJalan() {
        modelJalan.setRowCount(0);
        GrafDistribusi graf = layanan.getGraf();
        for (int i = 0; i < graf.jumlahSimpul(); i++) {
            for (GrafDistribusi.Sisi sisi : graf.tetangga(i)) {
                if (sisi.getTujuan() > i) {
                    modelJalan.addRow(new Object[]{
                        graf.getSimpul(i).getKode() + " - " + graf.getSimpul(sisi.getTujuan()).getKode(),
                        sisi.getJarakKm(), sisi.getWaktuMenit(),
                        sisi.isDitutup() ? "DITUTUP" : "terbuka"});
                }
            }
        }
        Vector<String> kode = new Vector<>();
        for (int i = 0; i < graf.jumlahSimpul(); i++) {
            kode.add(graf.getSimpul(i).getKode());
        }
        Object asalTerpilih = comboAsal.getSelectedItem();
        Object tujuanTerpilih = comboTujuan.getSelectedItem();
        comboAsal.setModel(new DefaultComboBoxModel<>(kode));
        comboTujuan.setModel(new DefaultComboBoxModel<>(kode));
        if (asalTerpilih != null) {
            comboAsal.setSelectedItem(asalTerpilih);
        }
        if (tujuanTerpilih != null) {
            comboTujuan.setSelectedItem(tujuanTerpilih);
        }
    }

    // ------------------------------------------------------------------
    // Tab Laporan
    // ------------------------------------------------------------------
    private JPanel panelLaporan() {
        JPanel panel = panelDasar();
        areaLaporan = areaTeks();
        panel.add(scroll(areaLaporan), BorderLayout.CENTER);

        JPanel aksi = new JPanel(new GridLayout(1, 4, 8, 8));
        aksi.setOpaque(false);
        JButton hitung = tombol("Hitung ulang laporan");
        hitung.addActionListener(e -> segarkanLaporan());
        JButton simpan = tombol("Simpan CSV");
        simpan.addActionListener(e -> simpanCsv());
        aksi.add(hitung);
        aksi.add(simpan);
        panel.add(aksi, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanLaporan() {
        StringBuilder sb = new StringBuilder();
        sb.append("LAPORAN STOK GUDANG LUMBUNG\n");
        sb.append("=====================================================\n");
        sb.append("Jumlah barang (rekursif) : ").append(layanan.hitungBarangRekursif()).append("\n");
        sb.append("Total stok seluruh barang: ").append(layanan.totalStok()).append("\n\n");
        sb.append("Total stok per kategori (rekursif):\n");
        sb.append(layanan.ringkasanKategori()).append("\n");
        sb.append("Donasi kedaluwarsa <= 7 hari:\n");
        List<Barang> hampir = layanan.hampirKedaluwarsa(7);
        if (hampir.isEmpty()) {
            sb.append("  (tidak ada)\n");
        }
        for (Barang b : hampir) {
            sb.append("  ").append(b).append(" | sisa ").append(b.sisaHari()).append(" hari\n");
        }
        sb.append("\nTotal nilai donasi (BST rekursif): Rp")
                .append(String.format("%,.0f", layanan.totalDonasiRekursif())).append("\n");
        areaLaporan.setText(sb.toString());
    }

    // ------------------------------------------------------------------
    // Tab Riwayat
    // ------------------------------------------------------------------
    private JPanel panelRiwayat() {
        JPanel panel = panelDasar();
        areaRiwayat = areaTeks();
        panel.add(scroll(areaRiwayat), BorderLayout.CENTER);

        JPanel aksi = new JPanel(new GridLayout(1, 3, 8, 8));
        aksi.setOpaque(false);
        JButton lihat = tombol("Lihat riwayat");
        lihat.addActionListener(e -> segarkanRiwayat());
        JButton undo = tombol("Undo terakhir");
        undo.addActionListener(e -> {
            layanan.undoTerakhir();
            segarkanSemua();
            tampilkanPesan(layanan.getPesanTerakhir());
        });
        aksi.add(lihat);
        aksi.add(undo);
        panel.add(aksi, BorderLayout.SOUTH);
        return panel;
    }

    private void segarkanRiwayat() {
        StringBuilder sb = new StringBuilder();
        sb.append("RIWAYAT TRANSAKSI (puncak stack di atas)\n");
        sb.append("=====================================================\n");
        List<Transaksi> riwayat = layanan.riwayatTerbaru();
        if (riwayat.isEmpty()) {
            sb.append("(kosong)\n");
        }
        for (Transaksi t : riwayat) {
            sb.append(t).append("\n");
        }
        sb.append("\nIsi stack: ").append(layanan.jumlahRiwayat())
                .append("/").append(layanan.kapasitasRiwayat()).append("\n");
        areaRiwayat.setText(sb.toString());
    }

    // ------------------------------------------------------------------
    // Tab Demo
    // ------------------------------------------------------------------
    private JPanel panelDemo() {
        JPanel panel = panelDasar();
        areaDemo = areaTeks();
        panel.add(scroll(areaDemo), BorderLayout.CENTER);

        JPanel aksi = new JPanel(new GridLayout(1, 2, 8, 8));
        aksi.setOpaque(false);
        JButton jalankan = tombol("Jalankan skenario demo");
        jalankan.addActionListener(e -> {
            areaDemo.setText("");
            LayananLumbung sesi = new LayananLumbung();
            try {
                sesi.muatDataAwal();
            } catch (IOException ex) {
                tampilkanPesan("Gagal memuat data: " + ex.getMessage());
                return;
            }
            areaDemo.setText(SkenarioDemo.jalankanTeks(sesi));
            tampilkanPesan("Skenario demo dijalankan pada sesi terpisah agar data Anda tidak berubah.");
        });
        aksi.add(jalankan);
        panel.add(aksi, BorderLayout.SOUTH);
        return panel;
    }

    // ------------------------------------------------------------------
    // Utilitas tampilan
    // ------------------------------------------------------------------
    private void segarkanSemua() {
        segarkanBarang();
        segarkanPermintaan();
        segarkanRelawan();
        segarkanDonatur(layanan.donaturInorder());
        segarkanJalan();
        segarkanLaporan();
        segarkanRiwayat();
    }

    private void tampilkanPesan(String pesan) {
        statusBar.setText(pesan == null || pesan.isEmpty() ? " " : pesan);
    }

    private void simpanCsv() {
        try {
            layanan.simpanSemua();
        } catch (IOException ex) {
            tampilkanPesan("Gagal menyimpan: " + ex.getMessage());
            return;
        }
        tampilkanPesan(layanan.getPesanTerakhir());
    }

    private JPanel panelDasar() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(LATAR);
        panel.setBorder(new EmptyBorder(14, 16, 14, 16));
        return panel;
    }

    private JPanel panelForm(GridLayout layout) {
        JPanel panel = new JPanel(layout);
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                new EmptyBorder(10, 12, 10, 12)));
        return panel;
    }

    private JPanel panelBerjudul(String judul, Component isi) {
        JPanel panel = new JPanel(new BorderLayout(0, 6));
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS),
                new EmptyBorder(8, 10, 8, 10)));
        JLabel label = new JLabel(judul);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(UTAMA);
        panel.add(label, BorderLayout.NORTH);
        panel.add(isi, BorderLayout.CENTER);
        return panel;
    }

    private JLabel label(String teks) {
        JLabel label = new JLabel(teks);
        label.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        label.setForeground(TEKS);
        return label;
    }

    private JTextField field() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GARIS), new EmptyBorder(4, 6, 4, 6)));
        return field;
    }

    private JButton tombol(String teks) {
        JButton tombol = new JButton(teks);
        tombol.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tombol.setBackground(UTAMA_MUDA);
        tombol.setForeground(new Color(0xFB, 0xFA, 0xF6));
        tombol.setFocusPainted(false);
        tombol.setBorder(new EmptyBorder(7, 12, 7, 12));
        return tombol;
    }

    private JTable tabel(DefaultTableModel model) {
        JTable tabel = new JTable(model);
        tabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tabel.setBackground(PANEL);
        tabel.setForeground(TEKS);
        tabel.setGridColor(GARIS);
        tabel.setRowHeight(24);
        tabel.getTableHeader().setBackground(new Color(0xEA, 0xE7, 0xDC));
        tabel.getTableHeader().setForeground(TEKS);
        tabel.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        return tabel;
    }

    private JTextArea areaTeks() {
        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 12));
        area.setBackground(PANEL);
        area.setForeground(TEKS);
        area.setBorder(new EmptyBorder(8, 10, 8, 10));
        return area;
    }

    private JScrollPane scroll(Component isi) {
        JScrollPane scroll = new JScrollPane(isi);
        scroll.setBorder(BorderFactory.createLineBorder(GARIS));
        scroll.getViewport().setBackground(PANEL);
        return scroll;
    }
}
