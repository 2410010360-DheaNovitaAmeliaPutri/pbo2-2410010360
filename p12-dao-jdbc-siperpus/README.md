# Tugas PBO2 Pertemuan 12: Integrasi GUI dan Database dengan DAO

## Jawaban Eksperimen Praktikum 6

1\. Buku yang ditambahkan tetap ada setelah aplikasi ditutup lalu dijalankan lagi, karena datanya disimpan di database MySQL. Pada Pertemuan 10, buku tambahan hilang karena data hanya disimpan di memori (List) selama aplikasi berjalan.

2\. Penghapusan buku PBO-001 ditolak karena buku tersebut sudah punya riwayat di tabel peminjaman. Foreign key `fk_peminjaman_buku` mencegah buku yang masih dipakai untuk dihapus. Pesan "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman." berasal dari method `hapus()` di `BukuDaoJdbc`, yang menangkap `SQLIntegrityConstraintViolationException` lalu melempar `DataAksesException`. Pesan itu ditampilkan oleh method `jalankan()` di `BukuController`, beserta detail kesalahan dari MySQL.

3\. Muncul pesan "Data buku gagal dibaca." dengan detail "Communications link failure". Artinya aplikasi tidak bisa terhubung ke MySQL. Aplikasi tidak tertutup, dan bisa dipakai lagi setelah MySQL dijalankan kembali.

4\. Tabel langsung berubah karena setiap tombol Cari diklik, aplikasi menjalankan SELECT baru ke database. Aplikasi tidak memakai salinan data lama, sehingga perubahan dari HeidiSQL ikut tampil.

5\. Aplikasi masih berjalan walaupun MySQL mati, karena `BukuDaoMemori` tidak membutuhkan database. Yang tampil hanya 5 buku contoh, dan perubahan data akan hilang saat aplikasi ditutup. Ini menunjukkan DAO bisa diganti tanpa mengubah view dan controller.

## Deklarasi AI

Saya menggunakan Claude untuk memeriksa kesesuaian proyek dengan modul dan menyusun jawaban eksperimen.