# Pertemuan 14: Transaksi, Laporan, dan Uji Kegunaan

## Tangkapan Layar Panel Test Results

![Panel Test Result - menampilkan 39 test lulus](tangkapan%20layar/Test%20Results.png)

## Jawaban Eksperimen Praktikum 6

1\. Setelah IS NULL diubah menjadi = NULL dan aplikasi dijalankan, tabel
pada halaman Peminjaman menjadi kosong. Padahal, masih terdapat empat
buku yang belum dikembalikan. Hal ini terjadi karena pada SQL, nilai NULL tidak dapat dibandingkan
menggunakan operator =. Untuk memeriksa nilai yang kosong, harus
menggunakan IS NULL. Setelah kode dikembalikan seperti semula, daftar
peminjaman aktif dapat ditampilkan kembali.

2\. Pada peminjaman pertama sampai ketiga, proses peminjaman berhasil.
Namun, pada percobaan keempat muncul pesan:

Siti Rahmah sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu.

Pesan tersebut berasal dari kelas PeminjamanService karena batas
maksimal peminjaman anggota adalah tiga buku. Ketika batas tersebut
tercapai, peminjaman ditolak dan pesan peringatan ditampilkan melalui
PeminjamanController.

3\. Setelah buku dikembalikan dengan tanggal yang melewati jatuh tempo,
aplikasi menghitung denda keterlambatan dan menambah stok buku yang
dikembalikan.Stok baru sudah disimpan ke database lebih dulu oleh
PeminjamanService.kembalikan. Kemudian, saat tab Buku dibuka, event
halamanTabStateChanged pada kelas JendelaUtama memanggil method
segarkan(). Data buku dibaca kembali dari database sehingga stok terbaru
langsung ditampilkan tanpa perlu menekan tombol apa pun.

## Jawaban Eksperimen Tugas 2

1\. Hasil penyaring status Terlambat dapat berbeda karena status tersebut
dihitung berdasarkan tanggal hari ini, bukan disimpan secara tetap di
database. Pada data contoh terdapat empat peminjaman yang belum dikembalikan.
Semakin melewati tanggal jatuh tempo, semakin banyak peminjaman yang
masuk kategori terlambat. Buku yang sudah dikembalikan tetap berstatus
Kembali meskipun sebelumnya terlambat.

2\. Kolom Denda dapat dijumlahkan karena nilai yang diekspor berupa angka,
misalnya 3000, bukan teks Rp3.000. Format rupiah hanya digunakan
untuk tampilan pada tabel aplikasi. Dengan demikian, Excel dapat mengenali nilai tersebut sebagai angka dan
menghitung total denda menggunakan fungsi SUM. Total denda pada data
September adalah 6000.

3\. Judul laporan tampil pada bagian atas halaman, sedangkan nomor halaman
tampil pada bagian bawah. Keduanya diatur melalui MessageFormat pada
method JTable.print(). Tabel juga dicetak menggunakan mode FIT_WIDTH agar seluruh kolom dapat
menyesuaikan lebar halaman PDF.

## Deklarasi Penggunaan AI

Saya menggunakan Claude untuk memeriksa kesesuaian proyek dengan modul
dan membantu menyusun penjelasan jawaban eksperimen. Eksperimen saya jalankan langsung pada aplikasi. 
