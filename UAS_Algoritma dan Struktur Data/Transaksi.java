package uas.silumbung;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Catatan transaksi gudang, dipakai sebagai payload stack undo (P12).
 *
 * @author Muhammad Wafi
 */
public class Transaksi {

    public static final String MASUK = "MASUK";
    public static final String KELUAR = "KELUAR";
    public static final String TUGAS = "TUGAS";
    public static final String UBAH_STOK = "UBAH_STOK";

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    private final String jenis;
    private final String idBarang;
    private final int jumlah;
    private final String keterangan;
    private final LocalDateTime waktu;
    /** Salinan barang sebelum transaksi, dipakai saat undo mengembalikan stok. */
    private final Barang snapshot;

    public Transaksi(String jenis, String idBarang, int jumlah, String keterangan, Barang snapshot) {
        this.jenis = jenis;
        this.idBarang = idBarang;
        this.jumlah = jumlah;
        this.keterangan = keterangan;
        this.waktu = LocalDateTime.now();
        this.snapshot = snapshot;
    }

    public String getJenis() {
        return jenis;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public int getJumlah() {
        return jumlah;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public LocalDateTime getWaktu() {
        return waktu;
    }

    public Barang getSnapshot() {
        return snapshot;
    }

    @Override
    public String toString() {
        return "[" + FMT.format(waktu) + "] " + jenis + " " + idBarang
                + " x" + jumlah + " - " + keterangan;
    }
}
