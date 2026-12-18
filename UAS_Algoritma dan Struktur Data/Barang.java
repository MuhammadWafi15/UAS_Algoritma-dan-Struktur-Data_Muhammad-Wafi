package uas.silumbung;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Entitas barang donasi pangan (P10 linked list node payload).
 *
 * @author Muhammad Wafi
 */
public class Barang {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private String id;          // contoh: BRG-001
    private String nama;
    private String kategori;    // Beras, Sayur, Protein, Buah, Minyak, Susu
    private int stok;           // jumlah dalam satuan
    private String satuan;      // kg, liter, pcs
    private LocalDate kedaluwarsa;

    public Barang(String id, String nama, String kategori, int stok, String satuan, LocalDate kedaluwarsa) {
        this.id = id;
        this.nama = nama;
        this.kategori = kategori;
        this.stok = stok;
        this.satuan = satuan;
        this.kedaluwarsa = kedaluwarsa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    public String getSatuan() {
        return satuan;
    }

    public void setSatuan(String satuan) {
        this.satuan = satuan;
    }

    public LocalDate getKedaluwarsa() {
        return kedaluwarsa;
    }

    public void setKedaluwarsa(LocalDate kedaluwarsa) {
        this.kedaluwarsa = kedaluwarsa;
    }

    /** Sisa hari sampai kedaluwarsa; negatif berarti sudah lewat. */
    public long sisaHari() {
        if (kedaluwarsa == null) {
            return Long.MAX_VALUE;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), kedaluwarsa);
    }

    /** Status kelayakan yang dipakai bank pangan sebelum distribusi. */
    public String status() {
        long sisa = sisaHari();
        if (sisa < 0) {
            return "KEDALUWARSA";
        }
        if (sisa <= 7) {
            return "SEGERA_DIBAGIKAN";
        }
        return "AMAN";
    }

    public Barang copy() {
        return new Barang(id, nama, kategori, stok, satuan, kedaluwarsa);
    }

    @Override
    public String toString() {
        return id + " | " + nama + " | " + kategori + " | " + stok + " " + satuan
                + " | exp " + (kedaluwarsa == null ? "-" : FMT.format(kedaluwarsa))
                + " | " + status();
    }
}
