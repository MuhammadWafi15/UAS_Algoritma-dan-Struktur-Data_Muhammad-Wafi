package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Linked list non-circular buatan sendiri untuk data master barang donasi (P10).
 * Operasi wajib: insert depan/belakang, hapus, cari, tampil.
 *
 * @author Muhammad Wafi
 */
public class LinkedListBarang {

    private NodeBarang head;
    private NodeBarang tail;
    private int size;

    public LinkedListBarang() {
        head = null;
        tail = null;
        size = 0;
    }

    /** Insert di depan, O(1). */
    public void insertDepan(Barang barang) {
        NodeBarang baru = new NodeBarang(barang);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.next = head;
            head = baru;
        }
        size++;
    }

    /** Insert di belakang, O(1) karena menyimpan tail. */
    public void insertBelakang(Barang barang) {
        NodeBarang baru = new NodeBarang(barang);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
        size++;
    }

    /** Hapus berdasarkan ID. O(n). */
    public boolean hapus(String id) {
        if (head == null) {
            return false;
        }
        if (head.data.getId().equalsIgnoreCase(id)) {
            head = head.next;
            if (head == null) {
                tail = null;
            }
            size--;
            return true;
        }
        NodeBarang curr = head;
        while (curr.next != null) {
            if (curr.next.data.getId().equalsIgnoreCase(id)) {
                if (curr.next == tail) {
                    tail = curr;
                }
                curr.next = curr.next.next;
                size--;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    /** Cari berdasarkan ID. O(n), sekaligus mengembalikan referensi objek asli. */
    public Barang cari(String id) {
        NodeBarang curr = head;
        while (curr != null) {
            if (curr.data.getId().equalsIgnoreCase(id)) {
                return curr.data;
            }
            curr = curr.next;
        }
        return null;
    }

    /** Cari berdasarkan potongan nama. O(n). */
    public List<Barang> cariBerdasarkanNama(String kataKunci) {
        List<Barang> hasil = new ArrayList<>();
        String kunci = kataKunci.toLowerCase();
        NodeBarang curr = head;
        while (curr != null) {
            if (curr.data.getNama().toLowerCase().contains(kunci)) {
                hasil.add(curr.data);
            }
            curr = curr.next;
        }
        return hasil;
    }

    /** Tampil semua data dari depan ke belakang. O(n). */
    public List<Barang> tampil() {
        List<Barang> hasil = new ArrayList<>();
        NodeBarang curr = head;
        while (curr != null) {
            hasil.add(curr.data);
            curr = curr.next;
        }
        return hasil;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public NodeBarang getHead() {
        return head;
    }

    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }
}
