package uas.silumbung;

/**
 * Titik distribusi pada graf P15 (gudang, masjid, dapur umum, posyandu, desa).
 *
 * @author Muhammad Wafi
 */
public class TitikDistribusi {

    private final int id;      // indeks simpul pada graf 0..n-1
    private final String kode; // kode unik, contoh GDG, MSJ-1, DAP-2
    private String nama;
    private String jenis;      // GUDANG, MASJID, DAPUR_UMUM, POSYANDU, DESA

    public TitikDistribusi(int id, String kode, String nama, String jenis) {
        this.id = id;
        this.kode = kode;
        this.nama = nama;
        this.jenis = jenis;
    }

    public int getId() {
        return id;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJenis() {
        return jenis;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }

    @Override
    public String toString() {
        return kode + " (" + nama + ")";
    }
}
