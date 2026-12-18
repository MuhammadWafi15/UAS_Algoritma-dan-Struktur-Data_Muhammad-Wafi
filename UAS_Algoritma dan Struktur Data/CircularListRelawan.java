package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Circular linked list buatan sendiri untuk giliran relawan pengantar (P11).
 * Operasi wajib: insert, hapus, putar ke berikutnya.
 *
 * @author Muhammad Wafi
 */
public class CircularListRelawan {

    private static class Node {

        Relawan data;
        Node next;

        Node(Relawan data) {
            this.data = data;
        }
    }

    private Node terakhir; // simpul terakhir, next-nya adalah simpul pertama
    private Node giliran;  // simpul yang akan mendapat tugas berikutnya
    private int size;

    public CircularListRelawan() {
        terakhir = null;
        giliran = null;
        size = 0;
    }

    /** Insert setelah simpul terakhir sehingga urutan tetap melingkar. O(1). */
    public void insert(Relawan relawan) {
        Node baru = new Node(relawan);
        if (terakhir == null) {
            terakhir = baru;
            baru.next = baru;
            giliran = baru;
        } else {
            baru.next = terakhir.next;
            terakhir.next = baru;
            terakhir = baru;
        }
        size++;
    }

    /** Hapus relawan berdasarkan ID. O(n). */
    public boolean hapus(int id) {
        if (terakhir == null) {
            return false;
        }
        Node curr = terakhir;
        do {
            Node depan = curr.next;
            if (depan.data.getId() == id) {
                if (depan == terakhir) {      // hanya tersisa satu simpul
                    if (depan == giliran) {
                        giliran = null;
                    }
                    terakhir = null;
                } else {
                    if (depan == giliran) {
                        giliran = depan.next;
                    }
                    curr.next = depan.next;
                    terakhir = curr;
                }
                size--;
                return true;
            }
            curr = depan;
        } while (curr != terakhir);
        return false;
    }

    /**
     * Putar ke berikutnya dan kembalikan relawan yang mendapat giliran. O(1).
     */
    public Relawan putarKeBerikutnya() {
        if (giliran == null) {
            return null;
        }
        Relawan hasil = giliran.data;
        giliran = giliran.next;
        hasil.tambahTugas();
        return hasil;
    }

    /** Relawan yang akan mendapat giliran tanpa memutarnya. O(1). */
    public Relawan peek() {
        return giliran == null ? null : giliran.data;
    }

    /** Seluruh isi lingkaran mulai dari simpul giliran saat ini. O(n). */
    public List<Relawan> tampil() {
        List<Relawan> hasil = new ArrayList<>();
        if (terakhir == null) {
            return hasil;
        }
        Node curr = giliran;
        do {
            hasil.add(curr.data);
            curr = curr.next;
        } while (curr != giliran);
        return hasil;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return terakhir == null;
    }

    public void clear() {
        terakhir = null;
        giliran = null;
        size = 0;
    }
}
