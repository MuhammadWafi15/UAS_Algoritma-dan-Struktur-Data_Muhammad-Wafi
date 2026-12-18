package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Priority queue buatan sendiri (max-heap array) untuk mengurutkan penerima
 * bantuan berdasarkan tingkat kedaruratan (P13 pengayaan).
 *
 * Aturan prioritas: angka prioritas kecil = lebih mendesak, sehingga heap
 * diimplementasikan sebagai min-heap pada nilai prioritas. Bila prioritas sama,
 * yang jumlah jiwanya lebih banyak didahulukan.
 *
 * @author Muhammad Wafi
 */
public class PriorityQueuePenerima {

    private Penerima[] heap;
    private int size;

    public PriorityQueuePenerima() {
        this(30);
    }

    public PriorityQueuePenerima(int kapasitas) {
        this.heap = new Penerima[Math.max(2, kapasitas)];
        this.size = 0;
    }

    /** Enqueue dengan sift-up. O(log n). */
    public void enqueue(Penerima penerima) {
        if (size == heap.length) {
            perbesar();
        }
        heap[size] = penerima;
        siftUp(size);
        size++;
    }

    private void perbesar() {
        Penerima[] baru = new Penerima[heap.length * 2];
        System.arraycopy(heap, 0, baru, 0, heap.length);
        heap = baru;
    }

    /** Dequeue prioritas tertinggi dengan sift-down. O(log n). */
    public Penerima dequeue() {
        if (isEmpty()) {
            return null;
        }
        Penerima hasil = heap[0];
        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;
        if (size > 0) {
            siftDown(0);
        }
        return hasil;
    }

    /** Lihat prioritas tertinggi tanpa menghapus. O(1). */
    public Penerima peek() {
        return isEmpty() ? null : heap[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            heap[i] = null;
        }
        size = 0;
    }

    public int size() {
        return size;
    }

    /** Isi heap terurut menaik sesuai aturan prioritas, tanpa mengubah heap. O(n log n). */
    public List<Penerima> urutkan() {
        PriorityQueuePenerima salinan = new PriorityQueuePenerima(heap.length);
        salinan.heap = heap.clone();
        salinan.size = size;
        List<Penerima> hasil = new ArrayList<>();
        while (!salinan.isEmpty()) {
            hasil.add(salinan.dequeue());
        }
        return hasil;
    }

    private boolean lebihPrioritas(Penerima a, Penerima b) {
        if (a.getPrioritas() != b.getPrioritas()) {
            return a.getPrioritas() < b.getPrioritas();
        }
        if (a.getJumlahJiwa() != b.getJumlahJiwa()) {
            return a.getJumlahJiwa() > b.getJumlahJiwa();
        }
        return a.getId() < b.getId();
    }

    private void siftUp(int indeks) {
        while (indeks > 0) {
            int induk = (indeks - 1) / 2;
            if (lebihPrioritas(heap[indeks], heap[induk])) {
                tukar(indeks, induk);
                indeks = induk;
            } else {
                break;
            }
        }
    }

    private void siftDown(int indeks) {
        while (true) {
            int kiri = 2 * indeks + 1;
            int kanan = 2 * indeks + 2;
            int terkecil = indeks;
            if (kiri < size && lebihPrioritas(heap[kiri], heap[terkecil])) {
                terkecil = kiri;
            }
            if (kanan < size && lebihPrioritas(heap[kanan], heap[terkecil])) {
                terkecil = kanan;
            }
            if (terkecil == indeks) {
                break;
            }
            tukar(indeks, terkecil);
            indeks = terkecil;
        }
    }

    private void tukar(int a, int b) {
        Penerima sementara = heap[a];
        heap[a] = heap[b];
        heap[b] = sementara;
    }
}
