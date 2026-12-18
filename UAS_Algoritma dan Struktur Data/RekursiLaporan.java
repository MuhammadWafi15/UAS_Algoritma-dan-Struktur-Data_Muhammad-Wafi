package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Kumpulan method rekursif (P09) untuk pelaporan gudang bank pangan.
 * Setiap method punya base case yang jelas dan bekerja langsung di atas
 * simpul linked list / BST, bukan sekadar demo terpisah.
 *
 * @author Muhammad Wafi
 */
public class RekursiLaporan {

    private RekursiLaporan() {
        // kelas utilitas statis
    }

    /**
     * Menjumlah seluruh stok barang pada linked list secara rekursif.
     * Base case: simpul null -> 0. Rekurens: stok simpul + total sisa.
     * O(n).
     */
    public static int totalStok(NodeBarang node) {
        if (node == null) {
            return 0;
        }
        return node.data.getStok() + totalStok(node.next);
    }

    /**
     * Menjumlah stok hanya untuk satu kategori secara rekursif.
     * Base case: simpul null -> 0. O(n).
     */
    public static int totalStokPerKategori(NodeBarang node, String kategori) {
        if (node == null) {
            return 0;
        }
        int tambahan = node.data.getKategori().equalsIgnoreCase(kategori) ? node.data.getStok() : 0;
        return tambahan + totalStokPerKategori(node.next, kategori);
    }

    /**
     * Mengumpulkan donasi yang kedaluwarsa dalam N hari ke depan secara rekursif.
     * Base case: simpul null -> berhenti. O(n).
     */
    public static List<Barang> cariHampirKedaluwarsa(NodeBarang node, int batasHari) {
        List<Barang> hasil = new ArrayList<>();
        kumpulkanHampirKedaluwarsa(node, batasHari, hasil);
        return hasil;
    }

    private static void kumpulkanHampirKedaluwarsa(NodeBarang node, int batasHari, List<Barang> hasil) {
        if (node == null) {
            return; // base case
        }
        long sisa = node.data.sisaHari();
        if (sisa <= batasHari) {
            hasil.add(node.data);
        }
        kumpulkanHampirKedaluwarsa(node.next, batasHari, hasil);
    }

    /**
     * Menghitung banyak barang pada linked list secara rekursif (pembanding size()).
     * Base case: simpul null -> 0. O(n).
     */
    public static int hitungBarang(NodeBarang node) {
        if (node == null) {
            return 0;
        }
        return 1 + hitungBarang(node.next);
    }

    /**
     * Menghitung total stok per kategori untuk semua kategori yang ada pada
     * linked list. Dipakai menu laporan agar satu kali traversal rekursif
     * menghasilkan ringkasan lengkap. O(n * k) dengan k jumlah kategori.
     */
    public static String ringkasanKategori(NodeBarang node) {
        List<String> kategori = new ArrayList<>();
        kumpulkanKategori(node, kategori);
        StringBuilder sb = new StringBuilder();
        for (String k : kategori) {
            sb.append(String.format("%-12s : %d%n", k, totalStokPerKategori(node, k)));
        }
        return sb.toString();
    }

    private static void kumpulkanKategori(NodeBarang node, List<String> hasil) {
        if (node == null) {
            return;
        }
        if (!hasil.contains(node.data.getKategori())) {
            hasil.add(node.data.getKategori());
        }
        kumpulkanKategori(node.next, hasil);
    }
}
