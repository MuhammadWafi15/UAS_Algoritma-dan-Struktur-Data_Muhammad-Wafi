package uas.silumbung;

/**
 * Entitas relawan pengantar donasi (payload circular linked list P11).
 *
 * @author Muhammad Wafi
 */
public class Relawan {

    private final int id;
    private String nama;
    private String wilayah;
    private int jumlahTugas;

    public Relawan(int id, String nama, String wilayah) {
        this.id = id;
        this.nama = nama;
        this.wilayah = wilayah;
        this.jumlahTugas = 0;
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

    public String getWilayah() {
        return wilayah;
    }

    public void setWilayah(String wilayah) {
        this.wilayah = wilayah;
    }

    public int getJumlahTugas() {
        return jumlahTugas;
    }

    public void tambahTugas() {
        jumlahTugas++;
    }

    @Override
    public String toString() {
        return "R" + String.format("%02d", id) + " | " + nama + " | " + wilayah
                + " | tugas: " + jumlahTugas;
    }
}
