## PBO2 Pertemuan 11

### Tangkapan Layar Keluaran 

![Keluaran CrudAnggotaKonsol](tangkapan%20layar/Hasil_Keluaran_CrudAnggotaKonsol.png)

### Jawaban Eksperimen

1\. Ketika MySQL dihentikan melalui Laragon, program tidak dapat terhubung ke database. Akibatnya, muncul pesan kesalahan koneksi (connection refused atau communications link failure) karena server MySQL tidak aktif.

2\. Exception yang terjadi adalah IllegalStateException dengan pesan bahwa file config.properties tidak ditemukan. Kesalahan berasal dari method bacaKonfigurasi() pada class KoneksiDatabase, karena program mencari file dengan nama tersebut.

3\.  INSERT ditolak karena kode buku PBO-001 sudah digunakan oleh data buku lain. Penolakan terjadi karena kolom kode pada tabel buku memiliki constraint UNIQUE, sehingga setiap kode buku harus berbeda.

4\. Program akan mengalami SQLException karena parameter pada tanda tanya (?) belum diberikan nilai. Akibatnya, query tidak dapat dijalankan dengan benar dan proses pencarian gagal.

### Deklarasi Penggunaan AI

Saya menggunakan Claude sebagai alat bantu untuk memahami materi praktikum, membantu mengatasi kesalahan program, serta memberikan panduan dalam pengerjaan latihan mandiri CRUD Anggota.