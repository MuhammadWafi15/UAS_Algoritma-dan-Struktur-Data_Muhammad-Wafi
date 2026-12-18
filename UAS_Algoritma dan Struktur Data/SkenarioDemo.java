package uas.silumbung;

/**
 * Skenario demo yang wajib ditampilkan saat presentasi dan video.
 * Urutannya mengikuti alur kerja nyata bank pangan, bukan demo struktur terpisah.
 *
 * @author Muhammad Wafi
 */
public class SkenarioDemo {

    private SkenarioDemo() {
    }

    public static void jalankan(LayananLumbung layanan, boolean cetak) {
        StringBuilder log = new StringBuilder();
        log.append("\n=== SKENARIO DEMO SiLUMBUNG ===\n");

        // 1. Muat 20+ barang dari CSV (P10)
        int jumlahBarang = layanan.semuaBarang().size();
        log.append("[1] Barang dimuat dari CSV: ").append(jumlahBarang).append(" item (linked list).\n");

        // 2. Lima permintaan masuk antrean (P13)
        int awal = layanan.isiAntrean().size();
        for (String[] row : layanan.dataPermintaanCsv()) {
            if (row.length >= 6 && layanan.isiAntrean().size() < awal + 5) {
                layanan.daftarPermintaan(new Penerima(
                        CsvUtil.parseInt(row[0], layanan.nomorPenerimaBerikutnya()),
                        row[1], row[2], CsvUtil.parseInt(row[3], 1),
                        CsvUtil.parseInt(row[4], 3), row[5]));
            }
        }
        log.append("[2] Permintaan masuk antrean: ").append(layanan.isiAntrean().size())
                .append(" permintaan menunggu.\n");

        // 3. Layani dua permintaan: satu FIFO, satu prioritas (P13)
        Penerima p1 = layanan.layaniBerikutnya();
        log.append("[3] Layani terlama     : ").append(p1 == null ? "-" : p1.getNama()).append("\n");
        Penerima p2 = layanan.layaniPalingMendesak();
        log.append("    Layani termendesak : ").append(p2 == null ? "-" : p2.getNama())
                .append(" (").append(p2 == null ? "-" : p2.labelPrioritas()).append(")\n");

        // 4. Tugaskan tiga relawan bergiliran (P11)
        log.append("[4] Penugasan relawan bergiliran (circular list):\n");
        for (int i = 0; i < 3; i++) {
            Relawan r = layanan.giliranBerikutnya();
            log.append("    -> ").append(r == null ? "-" : r.getNama()).append("\n");
        }

        // 5. Rute awal sebelum penutupan jalan (P15)
        String ruteAwal = layanan.ruteTercepat("GDG", "DAP-2");
        log.append("[5] Rute awal GDG -> DAP-2 : ").append(ruteAwal).append("\n");

        // 6. Dua jalan ditutup, rute berubah
        layanan.tutupJalan("MSJ-1", "DAP-1", true);
        layanan.tutupJalan("MSJ-2", "DAP-2", true);
        String ruteBaru = layanan.ruteTercepat("GDG", "DAP-2");
        log.append("[6] Dua jalan ditutup (MSJ-1-DAP-1, MSJ-2-DAP-2).\n");
        log.append("    Rute baru GDG -> DAP-2 : ").append(ruteBaru).append("\n");
        log.append("    BFS setelah penutupan : ");
        for (int i : layanan.getGraf().bfs(0)) {
            log.append(layanan.getGraf().getSimpul(i).getKode()).append(" ");
        }
        log.append("\n");

        // 7. Cari donatur dan laporan rekursif (P14 + P09)
        Donatur d = layanan.cariDonatur(60);
        log.append("[7] Cari donatur ID 60 (BST): ").append(d == null ? "tidak ada" : d.getNama()).append("\n");
        log.append("    Total stok gudang (rekursif): ").append(layanan.totalStok()).append("\n");
        log.append("    Total donasi (rekursif)     : Rp")
                .append(String.format("%,.0f", layanan.totalDonasiRekursif())).append("\n");

        // 8. Undo satu aksi (P12)
        layanan.tutupJalan("MSJ-1", "DAP-1", false);
        layanan.tutupJalan("MSJ-2", "DAP-2", false);
        int stokSebelum = layanan.totalStok();
        layanan.ubahStok("BRG-001", -20, "Distribusi ke Dapur Umum RW 07");
        Transaksi undo = layanan.undoTerakhir();
        log.append("[8] Ubah stok BRG-001 -20, lalu undo: ").append(undo == null ? "-" : undo.toString()).append("\n");
        log.append("    Total stok kembali ke: ").append(layanan.totalStok())
                .append(" (sebelum ").append(stokSebelum).append(")\n");
        log.append("=== SKENARIO SELESAI ===\n");

        if (cetak) {
            System.out.println(log);
        }
        layanan.setPesanTerakhir("Skenario demo selesai dijalankan.");
    }

    /** Versi yang mengembalikan log sebagai teks untuk ditampilkan di GUI. */
    public static String jalankanTeks(LayananLumbung layanan) {
        StringBuilder log = new StringBuilder();
        log.append("=== SKENARIO DEMO SiLUMBUNG ===\n");
        int jumlahBarang = layanan.semuaBarang().size();
        log.append("[1] Barang dimuat dari CSV: ").append(jumlahBarang).append(" item (linked list).\n");

        for (String[] row : layanan.dataPermintaanCsv()) {
            if (row.length >= 6 && layanan.isiAntrean().size() < 5) {
                layanan.daftarPermintaan(new Penerima(
                        CsvUtil.parseInt(row[0], layanan.nomorPenerimaBerikutnya()),
                        row[1], row[2], CsvUtil.parseInt(row[3], 1),
                        CsvUtil.parseInt(row[4], 3), row[5]));
            }
        }
        log.append("[2] Permintaan dalam antrean: ").append(layanan.isiAntrean().size()).append("\n");

        Penerima p1 = layanan.layaniBerikutnya();
        log.append("[3] Layani terlama: ").append(p1 == null ? "-" : p1.getNama()).append("\n");
        Penerima p2 = layanan.layaniPalingMendesak();
        log.append("    Layani termendesak: ").append(p2 == null ? "-" : p2.getNama()).append("\n");

        log.append("[4] Giliran relawan:\n");
        for (int i = 0; i < 3; i++) {
            Relawan r = layanan.giliranBerikutnya();
            log.append("    -> ").append(r == null ? "-" : r.getNama()).append("\n");
        }

        log.append("[5] Rute GDG -> DAP-2: ").append(layanan.ruteTercepat("GDG", "DAP-2")).append("\n");
        layanan.tutupJalan("MSJ-1", "DAP-1", true);
        layanan.tutupJalan("MSJ-2", "DAP-2", true);
        log.append("[6] Dua jalan ditutup.\n    Rute baru: ")
                .append(layanan.ruteTercepat("GDG", "DAP-2")).append("\n");

        log.append("[7] Total stok (rekursif): ").append(layanan.totalStok())
                .append(" | Total donasi: Rp")
                .append(String.format("%,.0f", layanan.totalDonasiRekursif())).append("\n");

        layanan.tutupJalan("MSJ-1", "DAP-1", false);
        layanan.tutupJalan("MSJ-2", "DAP-2", false);
        layanan.ubahStok("BRG-001", -20, "Distribusi ke Dapur Umum RW 07");
        layanan.undoTerakhir();
        log.append("[8] Stok dikembalikan lewat undo. Total stok: ").append(layanan.totalStok()).append("\n");
        log.append("=== SKENARIO SELESAI ===\n");
        layanan.setPesanTerakhir("Skenario demo selesai dijalankan.");
        return log.toString();
    }
}
