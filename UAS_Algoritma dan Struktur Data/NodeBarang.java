package uas.silumbung;

/**
 * Simpul linked list non-circular (P10).
 *
 * @author Muhammad Wafi
 */
public class NodeBarang {

    Barang data;
    NodeBarang next;

    public NodeBarang(Barang data) {
        this.data = data;
        this.next = null;
    }

    public Barang getData() {
        return data;
    }
}
