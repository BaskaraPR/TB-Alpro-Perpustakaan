# Implementasi dan Analisis Perbandingan Algoritma Sorting & Searching

**Studi Kasus: Perpustakaan (`Tahun Terbit`, 1990–2026)**

Proyek ini dibuat untuk memenuhi **Tugas Besar Mata Kuliah Algoritma dan Pemrograman** di Program Studi Informatika, Fakultas Teknik, Universitas Muhammadiyah Malang (2026). Program ini mengimplementasikan dan membandingkan kinerja dua algoritma *sorting* (**Quick Sort** dan **Selection Sort**) serta dua algoritma *searching* (**Linear Search** dan **Fibonacci Search**) menggunakan bahasa pemrograman Java.

---
## Live Demo
[![Run on OnlineGDB](https://img.shields.io/badge/Run%20on-OnlineGDB-007396?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.onlinegdb.com/edit/8Mz076oKh)
---
Jalankan Code Langsung Tanpa Instalasi! Klik badge di atas untuk mengakses live demo.

---
## 👥 Identitas Kelompok

* **Kelas:** Algoritma Pemrograman 3A
* **Kelompok:** ChopThe Tree
* **Anggota:**
  1. Air Ronald Jusuf (`202510370110223`)
  2. Baskara Putra Ramadhan (`202510370110221`)

---

## 📋 Deskripsi Studi Kasus & Data

* **Studi Kasus:** Perpustakaan
* **Atribut Numerik:** Tahun Terbit (`int[]`)
* **Rentang Data:** `1990` – `2026` (duplikasi diperbolehkan)
* **Jumlah Data Utama:** `10.000` elemen (dibangkitkan menggunakan `Random(42)` agar *reproducible*)
* **Ukuran Pengujian:** `100`, `1.000`, `5.000`, dan `10.000` elemen
* **Pengukuran:** Menggunakan `System.nanoTime()` dengan rata-rata **5 percobaan** per skenario (array dikembalikan ke kondisi awal sebelum setiap pengulangan).

---

## 📂 Struktur File

```text
├── DataGenerator.java     # Pembangkit 10.000 data acak tahun terbit
├── QuickSort.java         # Implementasi Quick Sort (middle-element pivot)
├── SelectionSort.java     # Implementasi Selection Sort
├── LinearSearch.java      # Implementasi Linear Search
├── FibonacciSearch.java   # Implementasi Fibonacci Search
├── Helpers.java           # Fungsi Formater dan Uji coba algortima
├── RunMode.java           # Fungsi Mode pada Aplikasi (Mode Demo & Mode Tabel Average)
└── MainExperiment.java    # Menu utama 
```

---

## 🚀 Cara Menjalankan Program

Pastikan Anda sudah menginstal **JDK (Java Development Kit)**.

1. *Clone* repository ini:
   ```bash
   git clone <url-repository-anda>
   cd <nama-folder-repository>
   ```

2. Kompilasi seluruh file Java:
   ```bash
   javac *.java
   ```

3. Jalankan program utama:
   ```bash
   java MainExperiment
   ```

4. Pilih mode yang diinginkan pada menu terminal:
   * **`1` (Mode Demo):** Menampilkan *preview* 20 data pertama sebelum & sesudah *sorting*, serta fitur pencarian target manual.
   * **`2` (Mode Tabel Rata - Rata):** Menjalankan seluruh skenario eksperimen (rata-rata 5 percobaan) dan menampilkan tabel hasil.

---

## 📊 Ringkasan Hasil Eksperimen

### 1. Sorting (Kondisi *Random*)

| Ukuran Data | Quick Sort (ns) | Selection Sort (ns) | Quick Sort (Perbandingan) | Selection Sort (Perbandingan) |
| :---: | :---: | :---: | :---: | :---: |
| 100 | 415.520 | 992.528 | 689 | 4.950 |
| 1.000 | 359.371 | 3.094.537 | 19.492 | 499.500 |
| 5.000 | 456.464 | 8.079.896 | 365.891 | 12.497.500 |
| 10.000 | 1.509.056 | 29.262.640 | 1.420.720 | 49.995.000 |

### 2. Searching (Target *Akhir*, Data Terurut *Ascending*)

| Ukuran Data | Linear Search (ns) | Fibonacci Search (ns) | Linear Search (Perbandingan) | Fibonacci Search (Perbandingan) |
| :---: | :---: | :---: | :---: | :---: |
| 100 | 1.937 | 874 | 97 | 3 |
| 1.000 | 16.873 | 630 | 974 | 2 |
| 5.000 | 125.413 | 1.581 | 4.870 | 3 |
| 10.000 | 77.499 | 909 | 9.722 | 5 |

*(Pada kondisi **Tidak Ditemukan** untuk 10.000 data, Linear Search memerlukan **10.000** perbandingan sedangkan Fibonacci Search hanya memerlukan **19** perbandingan.)*

---

## ⏱️ Analisis Kompleksitas (Big-O)

| Algoritma | Best Case | Average Case | Worst Case | Space Complexity |
| :--- | :---: | :---: | :---: | :---: |
| **Quick Sort** | $O(n \log n)$ | $O(n \log n)$ | $O(n^2)$ | $O(\log n)$ avg / $O(n)$ worst |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | $O(n^2)$ | $O(1)$ |
| **Linear Search** | $O(1)$ | $O(n)$ | $O(n)$ | $O(1)$ |
| **Fibonacci Search** | $O(1)$ | $O(\log n)$ | $O(\log n)$ | $O(1)$ |
