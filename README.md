AP19 – Character Manager

Java Visual – Character Manager Sprint

Identitas Mahasiswa

- Nama: [Tan Lisaifung Gambriela]
- NIM: [253303621288]
- Kelas: [3 pagi B]
- Mata Kuliah: Java Visual
- Dosen: Dr. Evta Indra

---

1. Deskripsi Proyek

Character Manager merupakan aplikasi desktop berbasis Java Swing yang digunakan untuk menambahkan dan menampilkan data karakter. Aplikasi ini menerapkan konsep Model-View-Controller (MVC) sederhana dengan memisahkan pengelolaan data karakter dan tampilan antarmuka.

Fitur yang tersedia:

- Input nama karakter.
- Pemilihan role karakter.
- Pengaturan level karakter dari 1 sampai 99.
- Validasi nama kosong, panjang nama, format nama, dan nama duplikat.
- Pembatasan level maksimum untuk role MAGE.
- Menampilkan karakter yang berhasil ditambahkan dalam bentuk kartu.
- Menampilkan jumlah karakter.

2. Struktur Folder

CharacterManagerAP19/
├── README.md
└── src/
    └── com/unpri/charactermanager/
        ├── Main.java
        ├── model/
        │   ├── Character.java
        │   ├── CharacterManager.java
        │   └── CharacterType.java
        └── view/
            ├── CharacterFormPanel.java
            └── MainWindow.java

3. Implementasi Validasi

Validasi nama dilakukan melalui method "validateName()" pada "CharacterFormPanel".

Urutan validasi:

1. Memastikan nama tidak kosong.
2. Memastikan panjang nama antara 2 sampai 20 karakter.
3. Memastikan nama hanya berisi huruf dan spasi.
4. Memastikan nama belum digunakan oleh karakter lain.

Input nama menggunakan "trim()" agar spasi di awal dan akhir tidak ikut dihitung.

Level menggunakan "JSpinner" dengan batas minimum 1 dan maksimum 99. Sebelum mengambil nilai spinner, aplikasi memanggil "commitEdit()".

Model juga melakukan validasi untuk memastikan data tetap benar meskipun dibuat tanpa melalui form.

Role MAGE memiliki batas level maksimum 60. Jika level tidak sesuai, Model melempar "IllegalArgumentException" dan pesan kesalahannya ditampilkan oleh View.

4. Dokumentasi Screenshot

A. Error Nama Kosong

Masukkan nama karakter dalam keadaan kosong, kemudian klik tombol Tambah Karakter.

Screenshot:
Simpan gambar dengan nama "ap19-error-kosong.png".

"Error nama kosong" (![alt text](<Screenshot 2026-11-18 182425.png>))

B. Error Nama Duplikat

Masukkan nama karakter yang sebelumnya sudah ditambahkan.

Screenshot:
Simpan gambar dengan nama "ap19-error-duplikat.png".

"Error nama duplikat" (![alt text](<Screenshot 2026-11-18 182458.png>))

C. Karakter Berhasil Ditambahkan

Masukkan nama, pilih role, tentukan level, lalu klik Tambah Karakter. Pastikan kartu karakter muncul pada tampilan utama.

Screenshot:
Simpan gambar dengan nama "ap19-berhasil.png".

"Karakter berhasil ditambahkan" (![alt text](<Screenshot 2026-11-18 181409.png>))

5. Tabel Pengujian

No.| Input| Hasil yang Diharapkan| Hasil Aktual| Layer
1| Nama kosong| Pesan nama wajib diisi| Isi setelah pengujian| View
2| Nama satu karakter| Pesan panjang nama tidak valid| Isi setelah pengujian| View
3| Nama lebih dari 20 karakter| Pesan panjang nama tidak valid| Isi setelah pengujian| View
4| Nama berisi angka| Pesan format nama tidak valid| Isi setelah pengujian| View
5| Nama duplikat| Pesan nama sudah digunakan| Isi setelah pengujian| View dan Model
6| Nama valid, WARRIOR level 10| Karakter berhasil ditambahkan| Isi setelah pengujian| Model
7| MAGE level 70| Pesan level maksimum MAGE| Isi setelah pengujian| Model
8| Level di luar 1–99| Nilai ditolak| Isi setelah pengujian| View dan Model

6. Analisis Kompromi Implementasi

Pada implementasi ini, View masih menggunakan "ActionListener" sederhana untuk menangani tombol tambah karakter. Selain itu, "CharacterFormPanel" memanggil "CharacterManager" secara langsung untuk memeriksa nama duplikat dan menambahkan karakter.

Pendekatan tersebut digunakan agar proses pengembangan lebih sederhana dan mudah dipahami. Namun, dalam pengembangan selanjutnya, pemisahan Controller dapat dilakukan agar tanggung jawab View, Model, dan Controller menjadi lebih terstruktur.

7. Kesimpulan

Aplikasi Character Manager berhasil menerapkan validasi input menggunakan komponen Swing serta validasi aturan bisnis pada Model. Pemisahan Model dan View membantu menjaga agar aturan pengelolaan data tidak bergantung pada tampilan antarmuka.

8. Google Docs

Dokumen analisis AP19:

[https://docs.google.com/document/d/1QbidevYVhl18lnbYiu7gtHkInOLdK9GC/edit?usp=drivesdk&ouid=115604189359564607117&rtpof=true&sd=true]