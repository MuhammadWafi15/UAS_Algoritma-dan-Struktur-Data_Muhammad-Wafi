package uas.silumbung;

import java.util.ArrayList;
import java.util.List;

/**
 * Queue array melingkar buatan sendiri untuk antrean penerima bantuan (P13).
 * Operasi wajib: enqueue, dequeue, isEmpty, isFull, clear, print.
 *
 * @author Muhammad Wafi
 */
public class QueuePenerima {

    public static final int KAPASITAS_DEFAULT = 30;

    private final Penerima[] data;
    private int front;
    private int rear;
    private int jumlah;
    private final int kapasitas;

    public QueuePenerima() {
        this(KAPASITAS_DEFAULT);
    }

    public QueuePenerima(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new Penerima[kapasitas];
        this.front = 0;
        this.rear = -1;
        this.jumlah = 0;
    }

    /** Enqueue di belakang antrean. O(1). */
    public boolean enqueue(Penerima penerima) {
        if (isFull()) {
            return false;
        }
        rear = (rear + 1) % kapasitas;
        data[rear] = penerima;
        jumlah++;
        return true;
    }

    /** Dequeue dari depan antrean. O(1). */
    public Penerima dequeue() {
        if (isEmpty()) {
            return null;
        }
        Penerima hasil = data[front];
        data[front] = null;
        front = (front + 1) % kapasitas;
        jumlah--;
        return hasil;
    }

    /** Lihat antrean terdepan tanpa menghapus. O(1). */
    public Penerima peek() {
        if (isEmpty()) {
            return null;
        }
        return data[front];
    }

    public boolean isEmpty() {
        return jumlah == 0;
    }

    public boolean isFull() {
        return jumlah == kapasitas;
    }

    public void clear() {
        for (int i = 0; i < kapasitas; i++) {
            data[i] = null;
        }
        front = 0;
        rear = -1;
        jumlah = 0;
    }

    public int size() {
        return jumlah;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    /** Isi antrean dari depan ke belakang tanpa mengubah state. O(n). */
    public List<Penerima> print() {
        List<Penerima> hasil = new ArrayList<>();
        for (int i = 0; i < jumlah; i++) {
            hasil.add(data[(front + i) % kapasitas]);
        }
        return hasil;
    }
}
