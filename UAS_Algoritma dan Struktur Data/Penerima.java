package uas.silumbung;

/**
 * Entitas penerima bantuan (payload antrean P13 / prioritas).
 *
 * @author Muhammad Wafi
 */
public class Penerima {

    private final int id;
    private String nama;
    private String desa;
    private int jumlahJiwa;
    private int prioritas;     // 1 = paling mendesak (lansia, balita, sakit), 5 = rendah
    private String kebutuhan;

    public Penerima(int id, String nama, String desa, int jumlahJiwa, int prioritas, String kebutuhan) {
        this.id = id;
        this.nama = nama;
        this.desa = desa;
        this.jumlahJiwa = jumlahJiwa;
        this.prioritas = prioritas;
        this.kebutuhan = kebutuhan;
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

    public String getDesa() {
        return desa;
    }

    public void setDesa(String desa) {
        this.desa = desa;
    }

    public int getJumlahJiwa() {
        return jumlahJiwa;
    }

    public void setJumlahJiwa(int jumlahJiwa) {
        this.jumlahJiwa = jumlahJiwa;
    }

    public int getPrioritas() {
        return prioritas;
    }

    public void setPrioritas(int prioritas) {
        this.prioritas = prioritas;
    }

    public String getKebutuhan() {
        return kebutuhan;
    }

    public void setKebutuhan(String kebutuhan) {
        this.kebutuhan = kebutuhan;
    }

    /** Label prioritas untuk ditampilkan di antrean. */
    public String labelPrioritas() {
        switch (prioritas) {
            case 1:
                return "SANGAT_MENDESAK";
            case 2:
                return "MENDESAK";
            case 3:
                return "SEDANG";
            case 4:
                return "RENDAH";
            default:
                return "NORMAL";
        }
    }

    @Override
    public String toString() {
        return "P" + String.format("%03d", id) + " | " + nama + " | " + desa
                + " | " + jumlahJiwa + " jiwa | " + labelPrioritas() + " | " + kebutuhan;
    }
}
