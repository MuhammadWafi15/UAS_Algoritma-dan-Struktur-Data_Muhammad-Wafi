# UAS_Algoritma-dan-Struktur-Data_Muhammad-Wafi
Ujian Akhir Semester Algoritma dan Struktur Data


# SiLumbung - Bank Pangan dan Distribusi Donasi

Proyek UAS Struktur Data (P09-P15) dengan tema **SiLumbung**.
Tema ini menyelesaikan masalah bank pangan komunitas: donasi kedaluwarsa sebelum
dibagikan, penerima tidak terdata, dan distribusi tidak merata.
Target SDG 2 (Tanpa Kelaparan) dan SDG 12 (Konsumsi dan Produksi Bertanggung Jawab).

## Cara Menjalankan

### Lewat NetBeans (disarankan)
1. `File > Open Project`, pilih folder `SiLumbung`.
2. Klik kanan proyek > `Run` (F6) untuk membuka GUI.
3. Untuk mode konsol: klik kanan `Main.java` > `Run File`, atau atur argumen `konsol`
   di `Project Properties > Run > Arguments`.


## Struktur Proyek

```
SiLumbung/
├── build.xml, manifest.mf       # proyek Ant NetBeans
├── nbproject/                   # konfigurasi NetBeans
├── data/                        # data awal CSV
│   ├── barang.csv               # 24 barang donasi
│   ├── relawan.csv              # 7 relawan pengantar
│   ├── donatur.csv              # 12 donatur (BST)
│   ├── titik_distribusi.csv     # 9 simpul graf
│   ├── jalan.csv                # 15 sisi berbobot
│   └── penerima.csv             # contoh permintaan bantuan
├── src/uas/silumbung/           # kode program
│   ├── Main.java                # titik masuk (GUI / konsol)
│   ├── MenuKonsol.java          # menu teks
│   ├── GuiLumbung.java          # GUI Swing (palet sage & krem)
│   ├── LayananLumbung.java      # logika aplikasi
│   ├── RekursiLaporan.java      # P09 rekursi
│   ├── LinkedListBarang.java    # P10 linked list
│   ├── CircularListRelawan.java # P11 circular list
│   ├── StackTransaksi.java      # P12 stack
│   ├── QueuePenerima.java       # P13 queue
│   ├── PriorityQueuePenerima.java # pengayaan heap
│   ├── BSTDonatur.java          # P14 BST
│   ├── GrafDistribusi.java      # P15 graf + Dijkstra
│   ├── CsvUtil.java             # baca/tulis CSV
│   ├── SkenarioDemo.java        # alur demo untuk video
│   └── (kelas entitas + node)
├── test/uas/silumbung/          # unit test JUnit
└── laporan/                     # laporan PDF + gambar
```

## Pemetaan Struktur Data

| Pertemuan | Struktur | Dipakai untuk |
|---|---|---|
| P09 | Rekursi | total stok, total per kategori, donasi hampir kedaluwarsa, total donasi BST |
| P10 | Linked list | data master barang donasi |
| P11 | Circular list | giliran relawan pengantar |
| P12 | Stack | riwayat transaksi dan undo |
| P13 | Queue | antrean penerima bantuan (+ priority queue buatan sendiri) |
| P14 | BST | donatur berdasarkan ID, laporan terurut |
| P15 | Graf berbobot | jaringan titik distribusi, Dijkstra, BFS/DFS, penutupan jalan |

## Fitur Pengayaan

1. GUI Swing sederhana (palet sage dan krem, kontras lembut).
2. Unit test JUnit (17 test, kasus batas termasuk).
3. Deteksi graf tak terhubung dan simpul terisolasi.
4. Hapus simpul BST dengan dua anak.
5. Priority queue buatan sendiri (min-heap array).
6. Simpan data kembali ke CSV.

## Catatan

- Seluruh struktur data inti dibuat sendiri; `java.util.PriorityQueue` hanya dipakai
  di dalam Dijkstra sesuai izin ketentuan.
- Data bersifat fiktif, tidak memuat data pribadi asli.
- Catatan penggunaan AI ada di Lampiran C laporan.

# Identitas
Nama : Muhammad Wafi
NIM  : 2511016310006
