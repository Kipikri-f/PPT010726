# Rangkuman Materi OOP — Array, Method, dan Pengulangan

**Mata Kuliah:** OOP — Semester 2
**Dosen/Penyusun materi:** Aisah Rini Susanti
**Prodi:** Ilmu Komputer (ILKOM), Universitas Djuanda Bogor

---

## 1. Array / Larik

Array adalah **struktur data yang berisi kumpulan data bertipe sama**.

**Ciri-ciri utama:**
- Ukuran larik **bersifat tetap** — sudah ditentukan sejak awal dibuat, tidak bisa berubah.
- Larik di Java adalah **obyek** (tipe referensi). Elemennya bisa bertipe primitif maupun referensi.
- Indeks elemen **dimulai dari 0**.
- Cara akses elemen: `namaLarik[indeks]`.

**Deklarasi & pembuatan larik** (dua cara, hasilnya sama):

```java
// Cara 1: deklarasi sekaligus diciptakan
int A[] = new int[10];

// Cara 2: deklarasi dulu, baru diciptakan
int A[];
A = new int[10];
```

### Array Multi Dimensi (2 Dimensi)

Array dua dimensi = larik yang tipe elemennya adalah larik lain → bisa dibayangkan seperti **tabel (baris × kolom)**.

```java
int data_lulus[2][3];
```

Cara akses selalu diikuti indeks baris dan kolom: `data_lulus[baris][kolom]`.

---

## 2. Kelas String

`String` adalah kelas bawaan Java untuk menangani **deretan karakter**.

**Konstruktor String yang umum:**

| Konstruktor | Keterangan |
|---|---|
| `String()` | String kosong (0 karakter) |
| `String(char[] v)` | String dari isi array karakter `v` |
| `String(String v)` | String salinan dari String lain |

**Metode penting dalam String:** `length()`, `trim()`, `concat(String s)`, `valueOf(...)`, `copyValueOf(...)`, dll.

> **Catatan:** `StringBuffer` berbeda dengan `String` — begitu obyek `String` dibuat, isinya **tidak bisa diubah** (immutable), sedangkan `StringBuffer` bisa diubah.

---

## 3. Method

Method (fungsi/prosedur) adalah **sub-program** yang membagi masalah besar menjadi bagian-bagian kecil agar program lebih mudah dikelola (modular).

**6 komponen deklarasi method:**

1. **Modifier** — contoh: `public`, `private`
2. **Tipe kembalian (return type)** — tipe data hasil, atau `void` jika tidak mengembalikan nilai
3. **Nama method**
4. **Daftar parameter** — dipisah koma, harus ada kurung `()` walau kosong
5. **Daftar exception** — (tidak dibahas mendalam di modul ini)
6. **Isi method** — kode di antara `{ }`

**Format umum:**
```java
tipe_return-value
nama_method(parameter1, parameter2, ..., parameterN)
{
    deklarasi dan pernyataan;
}
```

### Parameter Formal vs Aktual

- **Parameter formal** → parameter yang tertulis dalam definisi method.
- **Parameter aktual** → nilai/parameter yang diberikan saat method dipanggil.

Jumlah, urutan, dan tipe parameter aktual **harus sesuai** dengan parameter formal.

### Cara Pengiriman Variabel ke Method

| Tipe | Penjelasan |
|---|---|
| **Pass-by-value** | Method menerima **salinan** nilai variabel. Perubahan di dalam method **tidak** mempengaruhi variabel aslinya. |
| **Pass-by-reference** | Method menerima **alamat memori** dari variabel. Perubahan di dalam method **langsung mempengaruhi** variabel aslinya, walau nama variabelnya berbeda. |

---

## 4. Pengulangan (Looping)

Digunakan untuk mengeksekusi satu/beberapa pernyataan **berulang kali** tanpa harus menulis ulang kodenya.

### a. `while` — cek kondisi di depan

```java
while (ungkapan)
    Pernyataan;
```
- Kondisi dicek **sebelum** pernyataan dijalankan.
- Jika kondisi awal sudah salah, pernyataan **tidak pernah dijalankan sama sekali**.

### b. `do...while` — cek kondisi di belakang

```java
do
{
    pernyataan1;
    pernyataan2;
    ...
} while (ungkapan);
```
- Kondisi dicek **setelah** blok pernyataan dijalankan.
- Blok pernyataan **minimal dijalankan 1 kali**, walau kondisinya salah sejak awal.

### c. `for` — jumlah pengulangan sudah pasti

```java
for (ungkapan1; ungkapan2; ungkapan3)
    Pernyataan;
```
- **ungkapan1** → inisialisasi
- **ungkapan2** → kondisi pengulangan
- **ungkapan3** → pengatur/pengubah variabel kendali

Cocok dipakai ketika jumlah perulangan **sudah diketahui pasti** di awal (berbeda dengan `while`/`do-while` yang jumlahnya bisa tidak pasti).

### d. Rekursi

Rekursi = proses di mana **sebuah method memanggil dirinya sendiri**.

**Langkah mendefinisikan rekursi:**
1. **Langkah basis** — tentukan kondisi/anggota awal (kapan rekursi berhenti).
2. **Langkah rekursif** — aturan membentuk anggota baru dari anggota sebelumnya.

**Kelebihan:** kode jadi lebih sederhana.
**Kekurangan:** bisa memakan banyak memori jika kedalaman rekursi besar.

Contoh klasik: perhitungan **faktorial**.

---

## Daftar File Kode (folder `kode/`)

| No | Nama File | Topik |
|---|---|---|
| 1 | `01_Larik1.java` | Array 1 dimensi + input Scanner |
| 2 | `02_ArrayDimensiDua.java` | Array 2 dimensi |
| 3 | `03_ContohString.java` | Kelas String & konstruktornya |
| 4 | `04_Fungsi2.java` | Method tanpa parameter |
| 5 | `05_FungsiParameter.java` | Method dengan parameter |
| 6 | `06_UlangWhile1.java` | Pengulangan `while` |
| 7 | `07_UlangDo2.java` | Pengulangan `do...while` (konversi suhu) |
| 8 | `08_UlangFor.java` | Pengulangan `for` |
| 9 | `09_Factorial.java` | Rekursi (faktorial) |
| 10 | `10_Main_ModulGabungan.java` | Gabungan array + method + pengulangan |

Setiap file `.java` bisa langsung di-compile dan dijalankan satu per satu (`javac NamaFile.java` lalu `java NamaKelas`), karena masing-masing sudah berdiri sendiri sesuai contoh aslinya di PPT.
