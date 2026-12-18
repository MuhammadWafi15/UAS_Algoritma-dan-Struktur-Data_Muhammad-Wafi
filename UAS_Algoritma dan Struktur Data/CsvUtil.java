package uas.silumbung;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Pembaca dan penulis file CSV sederhana (pengayaan: simpan ke file CSV).
 * Data awal dibaca dari folder data/, hasil perubahan bisa disimpan kembali.
 *
 * @author Muhammad Wafi
 */
public class CsvUtil {

    /** Lokasi folder data relatif terhadap root proyek saat dijalankan NetBeans. */
    private static final Path FOLDER_DATA = Paths.get("data");

    private CsvUtil() {
    }

    public static Path getFolderData() {
        return FOLDER_DATA;
    }

    /** Membaca CSV dengan baris pertama sebagai header. Melewati baris kosong. */
    public static List<String[]> baca(String namaFile) throws IOException {
        List<String[]> baris = new ArrayList<>();
        Path path = FOLDER_DATA.resolve(namaFile);
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (line.trim().isEmpty() || line.trim().startsWith("#")) {
                    continue;
                }
                baris.add(splitCsv(line));
            }
        }
        return baris;
    }

    /**
     * Membaca CSV dari dalam JAR (fallback bila folder data tidak ada), supaya
     * aplikasi tetap jalan saat dipresentasikan dari file ZIP.
     */
    public static List<String[]> bacaDariResource(String namaResource) throws IOException {
        List<String[]> baris = new ArrayList<>();
        InputStream in = CsvUtil.class.getResourceAsStream("/data/" + namaResource);
        if (in == null) {
            throw new IOException("Resource data/" + namaResource + " tidak ditemukan");
        }
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            boolean header = true;
            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (line.trim().isEmpty() || line.trim().startsWith("#")) {
                    continue;
                }
                baris.add(splitCsv(line));
            }
        }
        return baris;
    }

    /** Menulis CSV lengkap (dengan header) ke folder data/. */
    public static void tulis(String namaFile, String header, List<String> baris) throws IOException {
        Files.createDirectories(FOLDER_DATA);
        Path path = FOLDER_DATA.resolve(namaFile);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(header);
            writer.newLine();
            for (String b : baris) {
                writer.write(b);
                writer.newLine();
            }
        }
    }

    /** Parser CSV sederhana yang mendukung tanda kutip ganda. */
    static String[] splitCsv(String line) {
        List<String> kolom = new ArrayList<>();
        StringBuilder curr = new StringBuilder();
        boolean dalamKutip = false;
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c == '"') {
                dalamKutip = !dalamKutip;
            } else if (c == ',' && !dalamKutip) {
                kolom.add(curr.toString().trim());
                curr.setLength(0);
            } else {
                curr.append(c);
            }
        }
        kolom.add(curr.toString().trim());
        return kolom.toArray(new String[0]);
    }

    public static int parseInt(String nilai, int bawaan) {
        try {
            return Integer.parseInt(nilai.trim());
        } catch (NumberFormatException ex) {
            return bawaan;
        }
    }

    public static double parseDouble(String nilai, double bawaan) {
        try {
            return Double.parseDouble(nilai.trim());
        } catch (NumberFormatException ex) {
            return bawaan;
        }
    }

    public static LocalDate parseTanggal(String nilai) {
        try {
            return LocalDate.parse(nilai.trim());
        } catch (Exception ex) {
            return LocalDate.now().plusDays(30);
        }
    }
}
