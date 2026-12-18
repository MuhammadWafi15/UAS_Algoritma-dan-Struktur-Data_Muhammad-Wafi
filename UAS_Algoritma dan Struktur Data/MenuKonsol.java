package uas.silumbung;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Menu teks (aplikasi konsol) untuk seluruh fitur SiLumbung.
 *
 * @author Muhammad Wafi
 */
public class MenuKonsol {

    private final LayananLumbung layanan;
    private final Scanner scanner;

    public MenuKonsol(LayananLumbung layanan) {
        this.layanan = layanan;
        this.scanner = new Scanner(System.in);
    }

    public void jalankan() {
        try {
            layanan.muatDataAwal();
        } catch (IOException ex) {
            System.out.println("Peringatan: gagal memuat sebagian data awal - " + ex.getMessage());
        }
        boolean jalan = true;
        while (jalan) {
            tampilkanMenuUtama();
            String pilihan = baca("Pilih menu: ");
            switch (pilihan) {
                case "1":
                    menuBarang();
                    break;
                case "2":
                    menuPermintaan();
                    break;
                case "3":
                    menuRelawan();
                    break;
                case "4":
                    menuDonatur();
                    break;
                case "5":
                    menuRute();
                    break;
                case "6":
                    menuLaporan();
                    break;
                case "7":
                    menuRiwayat();
                    break;
                case "8":
                    simpan();
                    break;
                case "9":
                    SkenarioDemo.jalankan(layanan, true);
                    break;
                case "0":
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak dikenal.");
            }
        }
        System.out.println("Terima kasih. Program SiLumbung selesai.");
    }

    private void tampilkanMenuUtama() {
        garis();
        System.out.println("  SiLUMBUNG - Bank Pangan dan Distribusi Donasi");
        System.out.println("  SDG 2 Tanpa Kelaparan | SDG 12 Konsumsi Bertanggung Jawab");
        garis();
        System.out.println(" 1. Data barang donasi       (Linked List - P10)");
        System.out.println(" 2. Permintaan bantuan       (Queue - P13)");
        System.out.println(" 3. Giliran relawan          (Circular List - P11)");
        System.out.println(" 4. Data donatur             (BST - P14)");
        System.out.println(" 5. Rute distribusi          (Graf + Dijkstra - P15)");
        System.out.println(" 6. Laporan stok rekursif    (Rekursi - P09)");
        System.out.println(" 7. Riwayat dan undo         (Stack - P12)");
        System.out.println(" 8. Simpan data ke CSV");
        System.out.println(" 9. Jalankan skenario demo");
        System.out.println(" 0. Keluar");
        if (!layanan.getPesanTerakhir().isEmpty()) {
            System.out.println(" Info: " + layanan.getPesanTerakhir());
        }
    }

    // ------------------------------------------------------------------
    private void menuBarang() {
        garis();
        System.out.println(" DATA BARANG (Linked List)");
        System.out.println(" 1. Tampil semua   2. Tambah di belakang   3. Tambah di depan");
        System.out.println(" 4. Cari ID        5. Cari nama            6. Hapus");
        System.out.println(" 7. Ubah stok (+/-)  8. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        switch (pilih) {
            case "1": {
                List<Barang> semua = layanan.semuaBarang();
                System.out.println("Total " + semua.size() + " barang (size linked list = "
                        + semua.size() + ", hitung rekursif = " + layanan.hitungBarangRekursif() + ")");
                for (Barang b : semua) {
                    System.out.println("  " + b);
                }
                break;
            }
            case "2":
            case "3": {
                String id = baca("ID barang (BRG-xxx): ");
                String nama = baca("Nama: ");
                String kategori = baca("Kategori: ");
                int stok = bacaInt("Stok: ", 0);
                String satuan = baca("Satuan: ");
                String exp = baca("Kedaluwarsa (yyyy-mm-dd): ");
                Barang barang = new Barang(id, nama, kategori, stok, satuan, CsvUtil.parseTanggal(exp));
                layanan.tambahBarang(barang, pilih.equals("3"));
                System.out.println(layanan.getPesanTerakhir());
                break;
            }
            case "4": {
                Barang b = layanan.cariBarang(baca("ID barang: "));
                System.out.println(b == null ? "Tidak ditemukan." : b.toString());
                break;
            }
            case "5": {
                List<Barang> hasil = layanan.cariBarangBerdasarkanNama(baca("Kata kunci nama: "));
                if (hasil.isEmpty()) {
                    System.out.println("Tidak ada yang cocok.");
                }
                for (Barang b : hasil) {
                    System.out.println("  " + b);
                }
                break;
            }
            case "6":
                layanan.hapusBarang(baca("ID barang: "));
                System.out.println(layanan.getPesanTerakhir());
                break;
            case "7": {
                String id = baca("ID barang: ");
                int delta = bacaInt("Perubahan stok (+/-): ", 0);
                if (delta == 0) {
                    System.out.println("Tidak ada perubahan.");
                    break;
                }
                layanan.ubahStok(id, delta, baca("Keterangan: "));
                System.out.println(layanan.getPesanTerakhir());
                break;
            }
            default:
                break;
        }
    }

    // ------------------------------------------------------------------
    private void menuPermintaan() {
        garis();
        System.out.println(" PERMINTAAN BANTUAN (Queue)");
        System.out.println(" 1. Lihat antrean (FIFO)     2. Daftarkan permintaan baru");
        System.out.println(" 3. Layani yang terlama      4. Layani yang paling mendesak");
        System.out.println(" 5. Muat 5 contoh permintaan 6. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        switch (pilih) {
            case "1": {
                List<Penerima> isi = layanan.isiAntrean();
                if (isi.isEmpty()) {
                    System.out.println("Antrean kosong.");
                }
                int no = 1;
                for (Penerima p : isi) {
                    System.out.println("  " + (no++) + ". " + p);
                }
                System.out.println("Urutan prioritas:");
                for (Penerima p : layanan.isiAntreanPrioritas()) {
                    System.out.println("    - " + p.labelPrioritas() + " : " + p.getNama()
                            + " (" + p.getJumlahJiwa() + " jiwa)");
                }
                break;
            }
            case "2": {
                int id = layanan.nomorPenerimaBerikutnya();
                String nama = baca("Nama kepala keluarga: ");
                String desa = baca("Desa/kelurahan: ");
                int jiwa = bacaInt("Jumlah jiwa: ", 1);
                int prioritas = bacaInt("Prioritas (1 sangat mendesak - 5 normal): ", 3);
                String kebutuhan = baca("Kebutuhan: ");
                layanan.daftarPermintaan(new Penerima(id, nama, desa, jiwa, prioritas, kebutuhan));
                System.out.println(layanan.getPesanTerakhir());
                break;
            }
            case "3": {
                Penerima p = layanan.layaniBerikutnya();
                System.out.println(p == null ? "Antrean kosong." : layanan.getPesanTerakhir());
                break;
            }
            case "4": {
                Penerima p = layanan.layaniPalingMendesak();
                System.out.println(p == null ? "Antrean prioritas kosong." : layanan.getPesanTerakhir());
                break;
            }
            case "5":
                for (String[] row : layanan.dataPermintaanCsv()) {
                    if (row.length >= 6) {
                        layanan.daftarPermintaan(new Penerima(
                                CsvUtil.parseInt(row[0], layanan.nomorPenerimaBerikutnya()),
                                row[1], row[2], CsvUtil.parseInt(row[3], 1),
                                CsvUtil.parseInt(row[4], 3), row[5]));
                    }
                }
                System.out.println("Permintaan contoh dimuat. Total antrean: " + layanan.isiAntrean().size());
                break;
            default:
                break;
        }
    }

    // ------------------------------------------------------------------
    private void menuRelawan() {
        garis();
        System.out.println(" GILIRAN RELAWAN (Circular List)");
        System.out.println(" 1. Tampil giliran   2. Tambah relawan   3. Hapus relawan");
        System.out.println(" 4. Beri giliran berikutnya   5. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        switch (pilih) {
            case "1": {
                List<Relawan> daftar = layanan.semuaRelawan();
                if (daftar.isEmpty()) {
                    System.out.println("Belum ada relawan.");
                }
                int no = 1;
                for (Relawan r : daftar) {
                    System.out.println("  " + (no++) + ". " + r);
                }
                Relawan berikut = layanan.relawanBerikutnyaTanpaPutar();
                System.out.println("Giliran berikutnya: " + (berikut == null ? "-" : berikut.getNama()));
                break;
            }
            case "2":
                layanan.tambahRelawan(baca("Nama relawan: "), baca("Wilayah: "));
                System.out.println(layanan.getPesanTerakhir());
                break;
            case "3":
                layanan.hapusRelawan(bacaInt("ID relawan (angka): ", -1));
                System.out.println(layanan.getPesanTerakhir());
                break;
            case "4":
                Relawan r = layanan.giliranBerikutnya();
                System.out.println(r == null ? layanan.getPesanTerakhir() : layanan.getPesanTerakhir());
                break;
            default:
                break;
        }
    }

    // ------------------------------------------------------------------
    private void menuDonatur() {
        garis();
        System.out.println(" DATA DONATUR (BST)");
        System.out.println(" 1. Inorder (terurut)   2. Preorder   3. Postorder");
        System.out.println(" 4. Cari ID             5. Tambah     6. Hapus (termasuk dua anak)");
        System.out.println(" 7. Min / Max / Tinggi  8. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        switch (pilih) {
            case "1":
            case "2":
            case "3": {
                List<Donatur> hasil;
                if (pilih.equals("1")) {
                    hasil = layanan.donaturInorder();
                } else if (pilih.equals("2")) {
                    hasil = layanan.donaturPreorder();
                } else {
                    hasil = layanan.donaturPostorder();
                }
                for (Donatur d : hasil) {
                    System.out.println("  " + d);
                }
                System.out.println("Jumlah donatur: " + hasil.size());
                break;
            }
            case "4": {
                Donatur d = layanan.cariDonatur(bacaInt("ID donatur: ", -1));
                System.out.println(d == null ? "Donatur tidak ditemukan." : d.toString());
                break;
            }
            case "5":
                layanan.tambahDonatur(baca("Nama donatur: "), baca("Alamat: "),
                        baca("Telepon: "), bacaDouble("Total donasi (Rp): ", 0));
                System.out.println(layanan.getPesanTerakhir());
                break;
            case "6":
                layanan.hapusDonatur(bacaInt("ID donatur: ", -1));
                System.out.println(layanan.getPesanTerakhir());
                break;
            case "7":
                System.out.println("Min : " + layanan.donaturMin());
                System.out.println("Max : " + layanan.donaturMax());
                System.out.println("Tinggi BST: " + layanan.tinggiBst());
                System.out.println("Total donasi (rekursif): Rp"
                        + String.format("%,.0f", layanan.totalDonasiRekursif()));
                break;
            default:
                break;
        }
    }

    // ------------------------------------------------------------------
    private void menuRute() {
        garis();
        System.out.println(" RUTE DISTRIBUSI (Graf Berbobot)");
        System.out.println(" 1. Daftar titik   2. Daftar jalan   3. Rute tercepat (Dijkstra)");
        System.out.println(" 4. Tutup / buka jalan   5. BFS   6. DFS   7. Cek keterhubungan   8. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        GrafDistribusi graf = layanan.getGraf();
        switch (pilih) {
            case "1":
                for (int i = 0; i < graf.jumlahSimpul(); i++) {
                    TitikDistribusi t = graf.getSimpul(i);
                    System.out.println("  [" + t.getId() + "] " + t.getKode() + " - " + t.getNama()
                            + " (" + t.getJenis() + ")");
                }
                break;
            case "2":
                for (String jalan : layanan.daftarJalan()) {
                    System.out.println("  " + jalan);
                }
                break;
            case "3":
                System.out.println(layanan.ruteTercepat(baca("Kode asal: ").toUpperCase(),
                        baca("Kode tujuan: ").toUpperCase()));
                break;
            case "4": {
                String a = baca("Kode titik A: ").toUpperCase();
                String b = baca("Kode titik B: ").toUpperCase();
                boolean ditutup = baca("Tutup jalan? (y/n): ").equalsIgnoreCase("y");
                layanan.tutupJalan(a, b, ditutup);
                System.out.println(layanan.getPesanTerakhir());
                break;
            }
            case "5":
                System.out.println("BFS: " + kodeUrutan(graf.bfs(0)));
                break;
            case "6":
                System.out.println("DFS: " + kodeUrutan(graf.dfs(0)));
                break;
            case "7":
                System.out.println("Komponen terhubung: " + graf.komponenTerhubung().size()
                        + " | terhubung penuh: " + graf.terhubungPenuh()
                        + " | simpul terisolasi: " + graf.simpulTerisolasi().size());
                break;
            default:
                break;
        }
    }

    private String kodeUrutan(List<Integer> indeks) {
        StringBuilder sb = new StringBuilder();
        for (int i : indeks) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(layanan.getGraf().getSimpul(i).getKode());
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    private void menuLaporan() {
        garis();
        System.out.println(" LAPORAN STOK REKURSIF");
        garis();
        System.out.println("Total stok seluruh barang      : " + layanan.totalStok());
        System.out.println("Jumlah barang (rekursif)       : " + layanan.hitungBarangRekursif());
        System.out.println();
        System.out.println("Total stok per kategori:");
        System.out.print(layanan.ringkasanKategori());
        System.out.println();
        System.out.println("Donasi yang kedaluwarsa <= 7 hari:");
        List<Barang> hampir = layanan.hampirKedaluwarsa(7);
        if (hampir.isEmpty()) {
            System.out.println("  (tidak ada)");
        }
        for (Barang b : hampir) {
            System.out.println("  " + b + " | sisa " + b.sisaHari() + " hari");
        }
        baca("Tekan Enter untuk kembali...");
    }

    // ------------------------------------------------------------------
    private void menuRiwayat() {
        garis();
        System.out.println(" RIWAYAT TRANSAKSI (Stack)");
        System.out.println(" 1. Lihat riwayat   2. Undo terakhir   3. Kosongkan riwayat   4. Kembali");
        garis();
        String pilih = baca("Pilih: ");
        switch (pilih) {
            case "1": {
                List<Transaksi> riwayat = layanan.riwayatTerbaru();
                if (riwayat.isEmpty()) {
                    System.out.println("Riwayat kosong.");
                }
                for (Transaksi t : riwayat) {
                    System.out.println("  " + t);
                }
                System.out.println("Isi stack: " + layanan.jumlahRiwayat()
                        + "/" + layanan.kapasitasRiwayat());
                break;
            }
            case "2":
                System.out.println(layanan.undoTerakhir() == null
                        ? layanan.getPesanTerakhir() : layanan.getPesanTerakhir());
                break;
            default:
                break;
        }
    }

    private void simpan() {
        try {
            layanan.simpanSemua();
            System.out.println(layanan.getPesanTerakhir());
        } catch (IOException ex) {
            System.out.println("Gagal menyimpan: " + ex.getMessage());
        }
    }

    private String baca(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            return "0";
        }
        return scanner.nextLine().trim();
    }

    /** Membaca angka dengan nilai bawaan bila input kosong atau bukan angka. */
    private int bacaInt(String prompt, int bawaan) {
        String nilai = baca(prompt);
        if (nilai.isEmpty() || nilai.equalsIgnoreCase("kembali")) {
            return bawaan;
        }
        try {
            return Integer.parseInt(nilai);
        } catch (NumberFormatException ex) {
            System.out.println("Input bukan angka, memakai nilai bawaan " + bawaan + ".");
            return bawaan;
        }
    }

    private double bacaDouble(String prompt, double bawaan) {
        String nilai = baca(prompt);
        if (nilai.isEmpty() || nilai.equalsIgnoreCase("kembali")) {
            return bawaan;
        }
        try {
            return Double.parseDouble(nilai.replace(".", "").replace(",", "."));
        } catch (NumberFormatException ex) {
            System.out.println("Input bukan angka, memakai nilai bawaan " + bawaan + ".");
            return bawaan;
        }
    }

    private void garis() {
        System.out.println("================================================================");
    }
}
