package uas.silumbung;

/**
 * Entitas donatur (payload simpul BST P14).
 *
 * @author Muhammad Wafi
 */
public class Donatur implements Comparable<Donatur> {

    private final int id;          // kunci BST
    private String nama;
    private String alamat;
    private String telepon;
    private double totalDonasi;    // nilai donasi kumulatif (rupiah)

    public Donatur(int id, String nama, String alamat, String telepon, double totalDonasi) {
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        this.telepon = telepon;
        this.totalDonasi = totalDonasi;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public String getTelepon() {
        return telepon;
    }

    public void setTelepon(String telepon) {
        this.telepon = telepon;
    }

    public double getTotalDonasi() {
        return totalDonasi;
    }

    public void tambahDonasi(double nilai) {
        totalDonasi += nilai;
    }

    @Override
    public int compareTo(Donatur other) {
        return Integer.compare(this.id, other.id);
    }

    @Override
    public String toString() {
        return "D" + String.format("%03d", id) + " | " + nama + " | " + alamat
                + " | " + telepon + " | Rp" + String.format("%,.0f", totalDonasi);
    }
}
