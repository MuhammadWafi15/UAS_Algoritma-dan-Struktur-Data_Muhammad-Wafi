package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Graf berbobot tak berarah dengan adjacency list (P15).
 * Operasi wajib: adjacency list, BFS, DFS, Dijkstra.
 * Pengayaan: deteksi simpul terisolasi / graf tak terhubung, penutupan jalan.
 *
 * @author Muhammad Wafi
 */
public class GrafDistribusi {

    /** Satu sisi berbobot (jarak dalam kilometer, waktu dalam menit). */
    public static class Sisi {

        private final int tujuan;
        private final double jarakKm;
        private final int waktuMenit;
        private boolean ditutup;

        public Sisi(int tujuan, double jarakKm, int waktuMenit) {
            this.tujuan = tujuan;
            this.jarakKm = jarakKm;
            this.waktuMenit = waktuMenit;
            this.ditutup = false;
        }

        public int getTujuan() {
            return tujuan;
        }

        public double getJarakKm() {
            return jarakKm;
        }

        public int getWaktuMenit() {
            return waktuMenit;
        }

        public boolean isDitutup() {
            return ditutup;
        }

        public void setDitutup(boolean ditutup) {
            this.ditutup = ditutup;
        }
    }

    /** Hasil Dijkstra: jarak ke tiap simpul + pohon rute untuk rekonstruksi jalur. */
    public static class HasilRute {

        private final double[] jarak;
        private final int[] sebelum;
        private static final double TAK_HINGGA = Double.POSITIVE_INFINITY;

        HasilRute(double[] jarak, int[] sebelum) {
            this.jarak = jarak;
            this.sebelum = sebelum;
        }

        public boolean terjangkau(int simpul) {
            return jarak[simpul] < TAK_HINGGA;
        }

        public double getJarak(int simpul) {
            return jarak[simpul];
        }

        /** Rekonstruksi jalur dari asal ke tujuan. O(V). */
        public List<Integer> jalur(int tujuan) {
            List<Integer> hasil = new ArrayList<>();
            if (!terjangkau(tujuan)) {
                return hasil;
            }
            for (int curr = tujuan; curr != -1; curr = sebelum[curr]) {
                hasil.add(0, curr);
            }
            return hasil;
        }
    }

    private final List<TitikDistribusi> simpul;
    private final List<List<Sisi>> adjacency;

    public GrafDistribusi() {
        this.simpul = new ArrayList<>();
        this.adjacency = new ArrayList<>();
    }

    /** Tambah simpul baru, mengembalikan indeksnya. O(1). */
    public int tambahSimpul(TitikDistribusi titik) {
        simpul.add(titik);
        adjacency.add(new ArrayList<>());
        return simpul.size() - 1;
    }

    /**
     * Tambah sisi tak berarah. Bobot utama yang dipakai Dijkstra adalah waktu
     * tempuh (menit), jarak disimpan untuk laporan.
     *
     * @return false bila indeks tidak valid atau sisi sudah ada
     */
    public boolean tambahSisi(int a, int b, double jarakKm, int waktuMenit) {
        if (a == b || a < 0 || b < 0 || a >= simpul.size() || b >= simpul.size()) {
            return false;
        }
        if (cariSisi(a, b) != null) {
            return false;
        }
        adjacency.get(a).add(new Sisi(b, jarakKm, waktuMenit));
        adjacency.get(b).add(new Sisi(a, jarakKm, waktuMenit));
        return true;
    }

    public Sisi cariSisi(int a, int b) {
        for (Sisi sisi : adjacency.get(a)) {
            if (sisi.tujuan == b) {
                return sisi;
            }
        }
        return null;
    }

    /** Tandai jalan antara a dan b ditutup / dibuka kembali. O(deg). */
    public boolean setStatusJalan(int a, int b, boolean ditutup) {
        Sisi ab = cariSisi(a, b);
        Sisi ba = cariSisi(b, a);
        if (ab == null || ba == null) {
            return false;
        }
        ab.setDitutup(ditutup);
        ba.setDitutup(ditutup);
        return true;
    }

    public TitikDistribusi getSimpul(int indeks) {
        return simpul.get(indeks);
    }

    public int jumlahSimpul() {
        return simpul.size();
    }

    public int jumlahSisi() {
        int total = 0;
        for (List<Sisi> daftar : adjacency) {
            total += daftar.size();
        }
        return total / 2;
    }

    public List<Sisi> tetangga(int indeks) {
        return adjacency.get(indeks);
    }

    /**
     * BFS dari satu simpul, mengembalikan urutan kunjungan. O(V + E).
     * Queue di sini memakai array biasa agar tidak bergantung java.util.
     */
    public List<Integer> bfs(int asal) {
        List<Integer> urutan = new ArrayList<>();
        if (asal < 0 || asal >= simpul.size()) {
            return urutan;
        }
        boolean[] dikunjungi = new boolean[simpul.size()];
        int[] antrean = new int[simpul.size()];
        int depan = 0;
        int belakang = 0;
        antrean[belakang++] = asal;
        dikunjungi[asal] = true;
        while (depan < belakang) {
            int curr = antrean[depan++];
            urutan.add(curr);
            for (Sisi sisi : adjacency.get(curr)) {
                if (!sisi.isDitutup() && !dikunjungi[sisi.tujuan]) {
                    dikunjungi[sisi.tujuan] = true;
                    antrean[belakang++] = sisi.tujuan;
                }
            }
        }
        return urutan;
    }

    /** DFS rekursif dari satu simpul. O(V + E). */
    public List<Integer> dfs(int asal) {
        List<Integer> urutan = new ArrayList<>();
        if (asal < 0 || asal >= simpul.size()) {
            return urutan;
        }
        boolean[] dikunjungi = new boolean[simpul.size()];
        dfsRekursif(asal, dikunjungi, urutan);
        return urutan;
    }

    private void dfsRekursif(int curr, boolean[] dikunjungi, List<Integer> urutan) {
        dikunjungi[curr] = true;
        urutan.add(curr);
        for (Sisi sisi : adjacency.get(curr)) {
            if (!sisi.isDitutup() && !dikunjungi[sisi.tujuan]) {
                dfsRekursif(sisi.tujuan, dikunjungi, urutan);
            }
        }
    }

    /**
     * Dijkstra berbobot waktu tempuh (menit), mengabaikan jalan ditutup.
     * Memakai PriorityQueue hanya di dalam method ini, sesuai izin dokumen.
     * O((V + E) log V).
     */
    public HasilRute dijkstra(int asal) {
        int n = simpul.size();
        double[] jarak = new double[n];
        int[] sebelum = new int[n];
        for (int i = 0; i < n; i++) {
            jarak[i] = Double.POSITIVE_INFINITY;
            sebelum[i] = -1;
        }
        if (asal < 0 || asal >= n) {
            return new HasilRute(jarak, sebelum);
        }
        jarak[asal] = 0;
        boolean[] selesai = new boolean[n];
        java.util.PriorityQueue<double[]> pq = new java.util.PriorityQueue<>(
                (x, y) -> Double.compare(x[1], y[1]));
        pq.add(new double[]{asal, 0});
        while (!pq.isEmpty()) {
            double[] teratas = pq.poll();
            int curr = (int) teratas[0];
            if (selesai[curr]) {
                continue;
            }
            selesai[curr] = true;
            for (Sisi sisi : adjacency.get(curr)) {
                if (sisi.isDitutup()) {
                    continue;
                }
                double baru = jarak[curr] + sisi.getWaktuMenit();
                if (baru < jarak[sisi.tujuan]) {
                    jarak[sisi.tujuan] = baru;
                    sebelum[sisi.tujuan] = curr;
                    pq.add(new double[]{sisi.tujuan, baru});
                }
            }
        }
        return new HasilRute(jarak, sebelum);
    }

    /**
     * Pengayaan: deteksi graf tak terhubung dengan menghitung komponen
     * terhubung (DFS dari simpul yang belum dikunjungi). O(V + E).
     */
    public List<List<Integer>> komponenTerhubung() {
        List<List<Integer>> komponen = new ArrayList<>();
        boolean[] dikunjungi = new boolean[simpul.size()];
        for (int i = 0; i < simpul.size(); i++) {
            if (!dikunjungi[i]) {
                List<Integer> bagian = new ArrayList<>();
                dfsRekursif(i, dikunjungi, bagian);
                komponen.add(bagian);
            }
        }
        return komponen;
    }

    /** Pengayaan: simpul yang tidak punya tetangga sama sekali. O(V). */
    public List<Integer> simpulTerisolasi() {
        List<Integer> hasil = new ArrayList<>();
        for (int i = 0; i < simpul.size(); i++) {
            if (adjacency.get(i).isEmpty()) {
                hasil.add(i);
            }
        }
        return hasil;
    }

    public boolean terhubungPenuh() {
        return !simpul.isEmpty() && komponenTerhubung().size() == 1;
    }
}
