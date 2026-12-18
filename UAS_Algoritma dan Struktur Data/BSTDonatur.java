package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Binary search tree buatan sendiri untuk data donatur berdasarkan ID (P14).
 * Operasi wajib: insert, search, inorder/preorder/postorder, min, max.
 * Pengayaan: hapus simpul dengan dua anak (pengganti inorder successor).
 *
 * @author Muhammad Wafi
 */
public class BSTDonatur {

    private static class Node {

        Donatur data;
        Node kiri;
        Node kanan;

        Node(Donatur data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;

    public BSTDonatur() {
        root = null;
        size = 0;
    }

    /** Insert berdasarkan ID. O(log n) rata-rata, O(n) terburuk. */
    public boolean insert(Donatur donatur) {
        if (root == null) {
            root = new Node(donatur);
            size++;
            return true;
        }
        return insertRekursif(root, donatur);
    }

    private boolean insertRekursif(Node node, Donatur donatur) {
        int cmp = donatur.compareTo(node.data);
        if (cmp == 0) {
            return false; // ID sudah ada
        }
        if (cmp < 0) {
            if (node.kiri == null) {
                node.kiri = new Node(donatur);
                size++;
                return true;
            }
            return insertRekursif(node.kiri, donatur);
        }
        if (node.kanan == null) {
            node.kanan = new Node(donatur);
            size++;
            return true;
        }
        return insertRekursif(node.kanan, donatur);
    }

    /** Cari donatur berdasarkan ID. O(log n) rata-rata, O(n) terburuk. */
    public Donatur search(int id) {
        Node curr = root;
        while (curr != null) {
            if (id == curr.data.getId()) {
                return curr.data;
            }
            curr = id < curr.data.getId() ? curr.kiri : curr.kanan;
        }
        return null;
    }

    /**
     * Hapus donatur berdasarkan ID, termasuk kasus dua anak. O(log n) rata-rata.
     *
     * @return true bila ada yang dihapus
     */
    public boolean hapus(int id) {
        int sebelum = size;
        root = hapusRekursif(root, id);
        return size < sebelum;
    }

    private Node hapusRekursif(Node node, int id) {
        if (node == null) {
            return null;
        }
        if (id < node.data.getId()) {
            node.kiri = hapusRekursif(node.kiri, id);
        } else if (id > node.data.getId()) {
            node.kanan = hapusRekursif(node.kanan, id);
        } else {
            // kasus 1 & 2: nol atau satu anak
            if (node.kiri == null) {
                size--;
                return node.kanan;
            }
            if (node.kanan == null) {
                size--;
                return node.kiri;
            }
            // kasus 3: dua anak -> ganti dengan inorder successor (minimum di kanan)
            Node pengganti = cariMinNode(node.kanan);
            node.data = pengganti.data;
            node.kanan = hapusRekursif(node.kanan, pengganti.data.getId());
        }
        return node;
    }

    /** Nilai terkecil (ID terkecil) dalam subtree. O(h). */
    public Donatur min() {
        if (root == null) {
            return null;
        }
        return cariMinNode(root).data;
    }

    /** Nilai terbesar (ID terbesar) dalam subtree. O(h). */
    public Donatur max() {
        if (root == null) {
            return null;
        }
        Node curr = root;
        while (curr.kanan != null) {
            curr = curr.kanan;
        }
        return curr.data;
    }

    private Node cariMinNode(Node node) {
        Node curr = node;
        while (curr.kiri != null) {
            curr = curr.kiri;
        }
        return curr;
    }

    /** Traversal inorder menghasilkan donatur terurut naik. O(n). */
    public List<Donatur> inorder() {
        List<Donatur> hasil = new ArrayList<>();
        inorderRekursif(root, hasil);
        return hasil;
    }

    private void inorderRekursif(Node node, List<Donatur> hasil) {
        if (node == null) {
            return;
        }
        inorderRekursif(node.kiri, hasil);
        hasil.add(node.data);
        inorderRekursif(node.kanan, hasil);
    }

    /** Traversal preorder (akar, kiri, kanan). O(n). */
    public List<Donatur> preorder() {
        List<Donatur> hasil = new ArrayList<>();
        preorderRekursif(root, hasil);
        return hasil;
    }

    private void preorderRekursif(Node node, List<Donatur> hasil) {
        if (node == null) {
            return;
        }
        hasil.add(node.data);
        preorderRekursif(node.kiri, hasil);
        preorderRekursif(node.kanan, hasil);
    }

    /** Traversal postorder (kiri, kanan, akar). O(n). */
    public List<Donatur> postorder() {
        List<Donatur> hasil = new ArrayList<>();
        postorderRekursif(root, hasil);
        return hasil;
    }

    private void postorderRekursif(Node node, List<Donatur> hasil) {
        if (node == null) {
            return;
        }
        postorderRekursif(node.kiri, hasil);
        postorderRekursif(node.kanan, hasil);
        hasil.add(node.data);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return root == null;
    }

    /** Tinggi pohon untuk laporan kompleksitas. O(n). */
    public int tinggi() {
        return tinggiRekursif(root);
    }

    private int tinggiRekursif(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(tinggiRekursif(node.kiri), tinggiRekursif(node.kanan));
    }

    /** Jumlah nilai donasi seluruh donatur secara rekursif. O(n). */
    public double totalDonasiRekursif() {
        return totalDonasiRekursif(root);
    }

    private double totalDonasiRekursif(Node node) {
        if (node == null) {
            return 0;
        }
        return node.data.getTotalDonasi()
                + totalDonasiRekursif(node.kiri)
                + totalDonasiRekursif(node.kanan);
    }

    public void clear() {
        root = null;
        size = 0;
    }
}
