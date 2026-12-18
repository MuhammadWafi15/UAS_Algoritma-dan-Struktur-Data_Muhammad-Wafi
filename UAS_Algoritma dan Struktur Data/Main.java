package uas.silumbung;

import java.io.IOException;

/**
 * Titik masuk aplikasi SiLumbung. Dijalankan tanpa argumen akan membuka GUI,
 * dengan argumen "konsol" akan menjalankan aplikasi menu teks.
 *
 * @author Muhammad Wafi
 */
public class Main {

    public static void main(String[] args) {
        boolean modeKonsol = args.length > 0 && args[0].equalsIgnoreCase("konsol");
        if (modeKonsol) {
            LayananLumbung layanan = new LayananLumbung();
            new MenuKonsol(layanan).jalankan();
            return;
        }
        javax.swing.SwingUtilities.invokeLater(() -> {
            try {
                new GuiLumbung().setVisible(true);
            } catch (IOException ex) {
                System.err.println("Gagal memuat data: " + ex.getMessage());
                System.err.println("Jalankan dari root proyek agar folder data/ ditemukan,");
                System.err.println("atau jalankan mode konsol: java -jar SiLumbung.jar konsol");
            }
        });
    }
}
