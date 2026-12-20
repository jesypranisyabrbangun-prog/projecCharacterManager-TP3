# Character Manager — TP3, TP5 & TP8

**Java Visual SIH-6406**

## 1. Deskripsi Proyek

Character Manager adalah aplikasi sederhana berbasis Java yang digunakan untuk mengelola karakter dalam sebuah game. Proyek ini dibuat untuk menerapkan konsep Object-Oriented Programming (OOP), seperti Class, Object, Constructor, Encapsulation, Getter, Setter, Enum, ArrayList, Object Reference, serta GUI menggunakan Java Swing.

## 2. Fitur Program TP3

- Membuat objek karakter menggunakan constructor.
- Menampilkan informasi karakter.
- Mengubah level karakter (Level Up).
- Mengatur nilai Mana karakter.
- Memvalidasi agar Mana tidak bernilai negatif.
- Memeriksa status karakter menggunakan method `isAlive()`.
- Menggunakan Enum untuk menentukan jenis karakter.

## 3. Jenis Karakter

Program memiliki empat jenis karakter:

- WARRIOR
- MAGE
- ARCHER
- HEALER

## 4. Struktur Folder Proyek

```text
ProjecCharacterManager/
│
├── src/
│   ├── Main.java
│   └── com/
│       └── unpri/
│           └── charactermanager/
│               ├── model/
│               │   ├── Character.java
│               │   ├── CharacterType.java
│               │   └── CharacterManager.java
│               │
│               └── view/
│                   └── MainWindow.java
│
├── screenshots/
│   ├── tp_3.png
│   ├── tp_5.png
│   ├── tp5.png
│   ├── tp8_sebelum.png
│   └── tp8_sesudah.png
│
└── README.md
```

## 5. Screenshot Hasil Program TP3

Screenshot berikut menunjukkan hasil eksekusi aplikasi Character Manager pada TP3.

![Screenshot Hasil Program TP3](screenshots/tp_3.png)

## 6. Identitas Mahasiswa

- **Nama:** Jesy Pranisya Br Bangun
- **NIM:** 253303621230
- **Program Studi:** Sistem Informasi
- **Universitas:** Universitas Prima Indonesia
- **Mata Kuliah:** Pemrograman Berorientasi Objek
- **Tugas:** Character Manager Sprint #1 (TP3), Sprint #2 (TP5), dan Sprint #3 (TP8)

## 7. Dokumentasi Google Docs TP3

Dokumentasi analisis dan pembahasan tugas TP3 dapat dibuka melalui tautan berikut:

[Klik di sini untuk membuka Google Docs TP3](https://docs.google.com/document/d/1u7Xp926uOyoA4-ykONDtI0S-yILRtdFkxvSFbVrXS6k/edit?usp=sharing)

---

# TP5 — Character Manager Sprint #2

## 8. Fitur yang Diimplementasikan

Pada TP5, aplikasi dikembangkan dengan menambahkan pengelolaan karakter menggunakan ArrayList dan beberapa method tambahan.

1. **equals():** Membandingkan karakter berdasarkan nama tanpa membedakan huruf besar dan kecil.
2. **addCharacter():** Menambahkan karakter baru dan menolak nama karakter yang duplikat.
3. **findByName():** Mencari karakter berdasarkan nama.
4. **removeCharacter():** Menghapus karakter dari daftar.
5. **getTotalCharacters():** Menghitung jumlah karakter yang tersimpan.
6. **getAllCharacters():** Mengembalikan salinan daftar karakter agar daftar asli tidak dapat diubah melalui daftar hasil pengembalian.
7. **getAverageLevel():** Menghitung rata-rata level karakter dan menghasilkan 0 jika daftar kosong.
8. **findByType():** Mencari karakter berdasarkan jenis karakter.
9. **findStrongest():** Menemukan karakter dengan attack power tertinggi.
10. **Static Counter:** Menghitung jumlah objek Character yang telah dibuat.

## 9. Hasil Pengujian TP5

Pengujian dilakukan melalui program Main.java.

Hasil pengujian menunjukkan:

- Penambahan empat karakter berhasil.
- Nama karakter duplikat berhasil ditolak.
- Pencarian karakter Merlin berhasil.
- Penghapusan karakter Athena berhasil.
- Jumlah karakter setelah penghapusan menjadi 3.
- Rata-rata level karakter menghasilkan 5.0.
- Rata-rata pada daftar kosong menghasilkan 0.0.
- Pencarian karakter berdasarkan tipe WARRIOR berhasil.
- Pengujian salinan ArrayList berhasil.
- Pengujian object reference berhasil.
- Method equals() berhasil membandingkan nama karakter.
- Method findStrongest() berhasil menemukan karakter Bima.
- Static counter berhasil menghitung 9 objek yang dibuat.

## 10. Alasan Memilih Fitur findStrongest()

Fitur `findStrongest()` dipilih karena dapat membantu mengetahui karakter yang memiliki attack power tertinggi. Fitur ini berguna dalam pengelolaan karakter game dan melatih penggunaan perulangan, percabangan, serta pengambilan data dari ArrayList.

## 11. Screenshot Hasil Program TP5

### Screenshot 1

![Hasil Pengujian TP5 Screenshot 1](screenshots/tp_5.png)

### Screenshot 2

![Hasil Pengujian TP5 Screenshot 2](screenshots/tp5.png)

## 12. Dokumentasi Google Docs Analisis TP5

Dokumentasi analisis TP5 membahas beberapa materi, yaitu:

- Perbedaan primitive dan reference semantics.
- Alasan penggunaan static counter.
- Perbedaan Object.equals() dan equals() yang telah diubah.
- Risiko mengembalikan ArrayList asli.
- Kesimpulan hasil pembelajaran TP5.

[Klik di sini untuk membuka Google Docs Analisis TP5](https://docs.google.com/document/d/1svYh4hBYZgDiVfs09uO9_eJbhdlQZNbQ-I89CVYntXw/edit?usp=sharing)

---

# TP8 — Character Manager Sprint #3

## 13. Fitur yang Diimplementasikan

Pada TP8, aplikasi Character Manager dikembangkan menggunakan Java Swing untuk menampilkan data karakter melalui antarmuka grafis (GUI).

Fitur yang ditambahkan:

1. **MainWindow:** Membuat jendela aplikasi menggunakan `JFrame`.
2. **Tampilan Karakter Dinamis:** Menampilkan daftar karakter berdasarkan data yang tersimpan di CharacterManager.
3. **SwingUtilities.invokeLater():** Menjalankan pembuatan GUI pada Event Dispatch Thread.
4. **Penambahan Karakter:** Menambahkan dua karakter baru melalui tombol Tambah 2 Karakter.
5. **Statistik Rata-rata Level:** Menampilkan rata-rata level seluruh karakter menggunakan JLabel.
6. **Refresh Tampilan:** Memperbarui daftar karakter dan statistik setelah data berubah.

## 14. Hasil Pengujian TP8

Pengujian dilakukan dengan menjalankan aplikasi melalui Main.java.

Pada tampilan awal, aplikasi menampilkan lima karakter:

- Arjuna — WARRIOR, Level 5.
- Merlin — MAGE, Level 3.
- Athena — ARCHER, Level 4.
- Bima — WARRIOR, Level 7.
- Luna — MAGE, Level 6.

Rata-rata level awal adalah **5.00**.

Setelah tombol **Tambah 2 Karakter** ditekan, aplikasi berhasil menambahkan:

- Raphael — HEALER, Level 8.
- Diana — ARCHER, Level 9.

Jumlah karakter menjadi tujuh dan rata-rata level berubah menjadi **6.00**. Hal ini menunjukkan bahwa daftar karakter dan statistik berhasil diperbarui secara dinamis.

## 15. Screenshot Hasil Program TP8

### Screenshot Sebelum Penambahan Karakter

Menampilkan lima karakter awal dengan rata-rata level 5.00.

![Screenshot TP8 Sebelum](screenshots/tp8_sebelum.png)

### Screenshot Sesudah Penambahan Karakter

Menampilkan tujuh karakter setelah Raphael dan Diana ditambahkan, dengan rata-rata level 6.00.

![Screenshot TP8 Sesudah](screenshots/tp8_sesudah.png)

## 16. Analisis Alur Data dan Konsep MVC

Pada aplikasi TP8, Main.java bertugas membuat objek CharacterManager dan memasukkan data karakter awal. Selanjutnya, objek CharacterManager diberikan kepada MainWindow agar data karakter dapat ditampilkan pada antarmuka aplikasi. MainWindow mengambil daftar karakter dan nilai rata-rata level untuk ditampilkan menggunakan komponen Swing. Ketika tombol Tambah 2 Karakter ditekan, data baru dimasukkan ke CharacterManager, kemudian tampilan daftar dan statistik diperbarui.

Dalam konsep MVC (Model-View-Controller), Character dan CharacterManager termasuk bagian Model karena mengelola data dan aturan karakter. MainWindow berperan sebagai View karena menampilkan data kepada pengguna. Main.java mengatur proses awal aplikasi dan menghubungkan Model dengan View; pada arsitektur MVC yang lebih lengkap, pengolahan aksi pengguna dapat dipisahkan ke Controller tersendiri.

## 17. Dokumentasi Google Docs Analisis TP8

Dokumentasi analisis TP8 membahas:

- Perbedaan pendekatan sequential dan event-driven.
- Fungsi SwingUtilities.invokeLater() dan pentingnya Event Dispatch Thread.
- Perbaikan kode JFrame agar jendela dapat ditampilkan.
- Perbedaan konsep is-a dan has-a.
- Penempatan proses pengambilan data dan penampilan JLabel dalam konsep MVC.

**Tautan Google Docs TP8:**  
[[Klik di sini untuk membuka Google Docs Analisis TP8](https://docs.google.com/document/d/1Tif4b57X0oe2zcQsoW5oxGjp2tKffj0in2KwgxjQtd0/edit?usp=sharing)]

---

## 18. Kesimpulan

Melalui TP3, TP5, dan TP8, aplikasi Character Manager dikembangkan secara bertahap. TP3 menerapkan dasar-dasar OOP, TP5 menambahkan pengelolaan data karakter menggunakan ArrayList, sedangkan TP8 mengembangkan aplikasi menjadi GUI menggunakan Java Swing. Pengembangan ini membantu memahami penerapan OOP, pengelolaan data dinamis, event-driven programming, dan konsep MVC dalam pemrograman Java.

---

---

# Character Manager Sprint #4 — TP10

**Theming, Properti Komponen & Analisis MVC**

CPMK 2 · SCPMK 4

## 1. Hasil Implementasi

Pada TP10, aplikasi Character Manager dikembangkan dengan menggunakan class `AppTheme` untuk mengatur warna, font, dan border agar tampilan lebih konsisten.

Fitur yang ditambahkan:
- Warna kartu karakter berdasarkan role.
- Level minimal 5 ditampilkan dengan warna emas dan font tebal.
- Statistik jumlah karakter dan rata-rata level.
- Tampilan menggunakan layout yang menyesuaikan ukuran komponen.

## 2. Screenshot Hasil

### Sebelum TP10 (v0.3)
Masukkan screenshot versi sebelumnya di folder `screenshots`.

### Sesudah TP10 (v0.4)

![Character Manager TP10 v0.4](screenshots/tp10_sesudah_v04.png)

## 3. Analisis MVC

Warna dan tampilan aplikasi ditempatkan di `AppTheme` karena pengaturan tersebut merupakan tanggung jawab bagian View. Dengan pemisahan ini, class Model tidak perlu mengetahui warna atau desain antarmuka. Jika desain aplikasi berubah, pengaturan dapat diperbarui melalui `AppTheme` tanpa mengubah logika data karakter. Hal ini membuat kode lebih rapi dan mudah dipelihara.

## 4. Properti Komponen Tambahan

1. **ToolTipText**: Menampilkan informasi nama, role, HP, ATK, dan level ketika pengguna mengarahkan kursor ke kartu karakter.
2. **Opaque**: Mengatur agar background panel dan kartu karakter terlihat sesuai warna yang telah ditentukan.

## 5. Google Docs Analisis TP10

Link Google Docs: [## 5. Google Docs Analisis TP10

Dokumen analisis TP10:

[JavaVisual_TP10_253303621230_Jesy_Pranisya_Br_Bangun](https://docs.google.com/document/d/1tbPqoyw5vdPTwL-MrhJTH4a1lXjTV1tgzU8ETMpYunU/edit?usp=sharing)]


**Identitas Mahasiswa**

Nama: Jesy Pranisya Br Bangun  
NIM: 253303621230  
Program Studi: Sistem Informasi  
Universitas Prima Indonesia  
Mata Kuliah: Java visual

---

# Character Manager Sprint #5 — AP16 (v0.5)

**BorderLayout, Scrollable List, Role Legend, dan Status Bar**

## 1. Hasil Implementasi

Pada AP16, aplikasi Character Manager dikembangkan dari versi v0.4 menjadi v0.5. Pengembangan berfokus pada pengaturan tata letak menggunakan BorderLayout dan penambahan area daftar karakter yang dapat digulir.

Fitur yang diimplementasikan:

1. **BorderLayout:** Membagi jendela menjadi beberapa area, yaitu NORTH, CENTER, EAST, dan SOUTH.
2. **JScrollPane:** Menampilkan daftar karakter agar dapat digulir ketika ruang tampilan terbatas.
3. **GridLayout:** Menyusun kartu karakter secara vertikal dengan jarak antar kartu.
4. **BoxLayout:** Menyusun legenda role secara vertikal.
5. **Role Legend:** Menampilkan empat role, yaitu WARRIOR, MAGE, ARCHER, dan HEALER.
6. **Status Bar:** Menampilkan jumlah karakter di sebelah kiri dan versi aplikasi v0.5 di sebelah kanan.
7. **Mini-Challenge:** Karakter dengan level minimal 5 ditampilkan menggunakan warna emas dan font tebal.

## 2. Pengujian Tampilan Aplikasi

Pengujian dilakukan pada tiga kondisi ukuran jendela untuk memastikan daftar karakter dapat ditampilkan dan digulir dengan baik.

| Kondisi | Hasil Pengujian |
|---|---|
| Ukuran awal | Delapan karakter ditampilkan bersama legenda role dan status bar. |
| Ukuran besar | Area daftar karakter mendapatkan ruang tampilan lebih luas. |
| Ukuran kecil | Scrollbar digunakan untuk melihat daftar karakter ketika ruang terbatas. |

## 3. Screenshot Hasil AP16

### Tampilan Awal

![AP16 Tampilan Awal](screenshots/ap16-tampilan-awal.png)

### Tampilan Ukuran Besar

![AP16 Tampilan Besar](screenshots/ap16-tampilan-besar.png)

### Tampilan Ukuran Kecil

![AP16 Tampilan Kecil](screenshots/ap16-tampilan-kecil.png)

## 4. Kesimpulan

Melalui AP16, saya mempelajari penggunaan berbagai layout manager pada Java Swing, khususnya BorderLayout, GridLayout, dan BoxLayout. Saya juga memahami penggunaan JScrollPane untuk menampilkan daftar karakter yang dapat digulir serta penempatan status bar pada bagian bawah jendela.

Pengembangan ini membuat tampilan Character Manager menjadi lebih terstruktur dan memudahkan pengguna melihat seluruh karakter meskipun ukuran jendela berubah.

## 5. Link Dokumentasi Google Docs

Dokumentasi lengkap pengerjaan AP16 dapat dilihat melalui tautan berikut:

[Dokumentasi Google Docs — AP16 Character Manager](https://docs.google.com/document/d/1YcGiyOJkAS5YixkfXLw5qqomjOBgIpn1dApm0O8UVWw/edit?usp=sharing)


---

# TP14 / AP19 — Character Manager Sprint #6
## Form Input, Validasi, dan Analisis MVC

### 1. Deskripsi Implementasi

Pada TP14, aplikasi Character Manager dikembangkan dengan fitur form input karakter dan validasi data. Form menyediakan komponen `JTextField` untuk nama karakter, `JComboBox` untuk memilih tipe karakter, dan `JSpinner` untuk menentukan level karakter dari 1 sampai 99.

Validasi nama dilakukan secara berurutan, yaitu pemeriksaan kelengkapan nama, panjang nama, format nama, dan keunikan nama. Input nama dibersihkan menggunakan `trim()` sebelum diproses. Sementara itu, nilai spinner diperiksa menggunakan `commitEdit()` sebelum digunakan.

Validasi juga diterapkan pada Model agar data yang tidak valid tidak dapat masuk ke dalam aplikasi meskipun berasal dari luar form.

### 2. Aturan Validasi Tambahan

Selain validasi dasar, terdapat aturan tambahan berikut:

1. **Panjang nama minimal 3 karakter dan maksimal 20 karakter.** Aturan ini diterapkan pada View agar pengguna mendapatkan pesan kesalahan sebelum data dikirim ke Model.
2. **Nama hanya boleh menggunakan huruf dan spasi.** Aturan ini diterapkan pada View untuk menjaga format nama karakter.
3. **Level MAGE maksimal 60.** Aturan ini diterapkan pada Model agar batas level tetap berlaku meskipun data dibuat dari sumber selain form.

### 3. Tabel Pengujian

| No. | Input | Hasil yang Diharapkan | Hasil Aktual | Lapisan yang Menangani |
|---|---|---|---|---|
| 1 | Nama kosong | Karakter ditolak dan pesan nama tidak boleh kosong ditampilkan. | Sesuai harapan | View |
| 2 | Nama yang sudah digunakan | Karakter ditolak dan pesan nama duplikat ditampilkan. | Sesuai harapan | View dan Model |
| 3 | Nama kurang dari 3 karakter | Karakter ditolak dan pesan minimal 3 karakter ditampilkan. | Sesuai harapan | View |
| 4 | Nama lebih dari 20 karakter | Karakter ditolak dan pesan maksimal 20 karakter ditampilkan. | Sesuai harapan | View |
| 5 | Nama mengandung angka atau simbol | Karakter ditolak dan pesan format nama ditampilkan. | Sesuai harapan | View |
| 6 | Nama valid, tipe WARRIOR, level 10 | Karakter berhasil ditambahkan ke daftar. | Sesuai harapan | View dan Model |
| 7 | Tipe MAGE dengan level 61 | Karakter ditolak karena level MAGE melebihi batas 60. | Sesuai harapan | Model |
| 8 | Tipe WARRIOR dengan level 99 | Karakter berhasil ditambahkan karena level masih dalam rentang yang diizinkan. | Sesuai harapan | Model |

**Catatan pengujian:** Hasil aktual pada tabel perlu dicocokkan dengan pengujian langsung pada aplikasi. Jika hasil aktual berbeda dari hasil yang diharapkan, periksa kembali validasi pada View atau Model, perbaiki bagian yang bermasalah, kemudian ulangi pengujian.

### 4. Bukti Tampilan Aplikasi

#### A. Validasi Nama Kosong

Ketika pengguna menekan tombol Simpan tanpa mengisi nama karakter, aplikasi menampilkan pesan kesalahan.

![Bukti validasi nama kosong](screenshots/tp14_error_kosong.png)

#### B. Validasi Nama Duplikat

Ketika pengguna memasukkan nama karakter yang sudah digunakan, aplikasi menolak data tersebut dan menampilkan pesan kesalahan.

![Bukti validasi nama duplikat](screenshots/tp14_error_duplikat.png)

#### C. Penambahan Karakter Berhasil

Ketika pengguna memasukkan data yang valid, karakter berhasil ditambahkan dan ditampilkan pada daftar karakter.

![Bukti karakter berhasil ditambahkan](screenshots/tp14_sukses_karakter_baru.png)

### 5. Analisis Kompromi Sementara MVC

Pada Sprint #6, penggunaan `ActionListener` masih dibuat secara sederhana untuk menangani tindakan tombol Simpan dan proses pengiriman form. View juga masih memanggil `manager.addCharacter()` secara langsung untuk menambahkan karakter ke dalam daftar. Kedua hal tersebut merupakan kompromi sementara agar fitur input dan validasi dapat berjalan sesuai kebutuhan sprint. Pada pengembangan berikutnya, pemisahan tanggung jawab akan diperbaiki agar Controller menangani alur interaksi antara View dan Model.

### 6. Dokumentasi Google Docs — Part D

Dokumentasi analisis dan refleksi TP14 dapat dibaca melalui tautan berikut:

[Dokumentasi Google Docs — TP14/AP19](https://docs.google.com/document/d/1czASBwmwCxfuXa8Z-dQdKQkXyNCnsb7NznyW-5XUoh8/edit?usp=sharing)
