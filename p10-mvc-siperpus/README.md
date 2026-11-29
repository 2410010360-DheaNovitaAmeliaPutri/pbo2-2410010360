# Tugas PBO2 Pertemuan 10

## Jawaban Eksperimen
1\. Ketika BukuDaoMemori.denganContoh() diganti menjadi new BukuDaoMemori(), Saat aplikasi dibuka, tabel buku akan tampil kosong karena DAO dibuat tanpa data contoh. Kelas yang perlu diubah hanya AplikasiBuku.java, tepatnya pada bagian pembuatan objek DAO.

2\.Akan muncul pesan kesalahan karena kode PBO-001 sudah digunakan. Setelah pesan kesalahan ditutup, dialog tambah buku muncul kembali dengan data yang sebelumnya telah diisi tetap tersimpan.

3\.PanelBuku harus mengimpor interface BukuDao agar dapat memanggil fungsi hapus melalui DAO. Hal ini melanggar pola MVC karena View menjadi berhubungan langsung dengan akses data. Seharusnya, proses penghapusan ditangani oleh Controller, sedangkan View hanya mengatur tampilan dan interaksi pengguna.

4\. Kelas BukuDaoMemori.java akan langsung gagal dikompilasi karena mengimplementasikan interface BukuDao, tetapi belum memiliki implementasi method stokHabis(). Setiap method yang ditambahkan ke interface harus diimplementasikan oleh kelas yang menggunakannya.

5\. Kelas yang perlu diubah adalah BukuController.java dengan menambahkan ActionListener pada tombol Cetak agar tombol tersebut dapat menjalankan perintah. PanelBuku.java hanya perlu ditambah getter getCetakButton() agar tombolnya bisa diakses controller. Aksinya tidak ditulis di PanelBuku.java, karena PanelBuku hanya bertugas menyusun dan menampilkan komponen, sedangkan Controller bertanggung jawab mengatur proses dan tindakan yang dilakukan aplikasi sesuai pola MVC.

### Deklarasi AI
Saya menggunakan Claude untuk merapikan kalimat jawaban dari hasil eksperimen yang telah saya lakukan.
