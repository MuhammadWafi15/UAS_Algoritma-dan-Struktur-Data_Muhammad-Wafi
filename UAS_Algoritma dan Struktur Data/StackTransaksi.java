package uas.silumbung;

/**
 * Stack array buatan sendiri untuk riwayat transaksi dan undo (P12).
 * Operasi wajib: push, pop, peek, isEmpty, isFull, clear. Kapasitas tetap.
 *
 * @author Muhammad Wafi
 */
public class StackTransaksi {

    public static final int KAPASITAS_DEFAULT = 50;

    private final Transaksi[] data;
    private int top;
    private final int kapasitas;

    public StackTransaksi() {
        this(KAPASITAS_DEFAULT);
    }

    public StackTransaksi(int kapasitas) {
        this.kapasitas = kapasitas;
        this.data = new Transaksi[kapasitas];
        this.top = -1;
    }

    /** Push ke puncak stack. O(1). */
    public boolean push(Transaksi transaksi) {
        if (isFull()) {
            return false;
        }
        data[++top] = transaksi;
        return true;
    }

    /** Pop dari puncak stack. O(1). */
    public Transaksi pop() {
        if (isEmpty()) {
            return null;
        }
        Transaksi hasil = data[top];
        data[top] = null;
        top--;
        return hasil;
    }

    /** Lihat puncak tanpa menghapus. O(1). */
    public Transaksi peek() {
        if (isEmpty()) {
            return null;
        }
        return data[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == kapasitas - 1;
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            data[i] = null;
        }
        top = -1;
    }

    public int size() {
        return top + 1;
    }

    public int getKapasitas() {
        return kapasitas;
    }

    /** Isi stack dari puncak ke bawah (yang paling baru lebih dulu). O(n). */
    public Transaksi[] riwayatTerbaru() {
        Transaksi[] hasil = new Transaksi[size()];
        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = data[top - i];
        }
        return hasil;
    }
}
