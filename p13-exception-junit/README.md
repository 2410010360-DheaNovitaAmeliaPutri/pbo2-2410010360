# Tugas PBO2 Pertemuan 13: Exception Handling dan Unit Test

## Tangkapan Layar Panel Test Results

![Panel test resul - menampilkan 33 test lulus](tangkapan%20layar/panel%20Test%20Results.png)

## Catatan Eksperimen Praktikum 6

1\. Mengubah DENDA_PER_HARI menjadi 2000

Hasil pengujian:
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:136 expected: <1000> but was: <2000>
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:136 expected: <5000> but was: <10000>
  PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:105 expected: <3000> but was: <6000>

Tiga pengujian gagal karena denda per hari berubah menjadi Rp2.000, sedangkan pengujian masih mengharapkan Rp1.000. Akibatnya, hasil perhitungan denda tidak sesuai dengan nilai yang diharapkan.

2\. Menghapus Math.max(0, hariTerlambat) pada hitungDenda

Hasil pengujian:
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:136 expected: <0> but was: <-2000>

Satu pengujian gagal karena buku yang dikembalikan sebelum jatuh tempo menghasilkan selisih hari negatif, sehingga dendanya ikut negatif. Seharusnya denda tetap Rp0 jika buku dikembalikan sebelum atau tepat pada tanggal jatuh tempo.

3\. Menjadikan pemeriksaan sudahKembali() sebagai komentar

Hasil pengujian:
  PerpanjanganTest.perpanjanganDitolakJikaSudahKembali:76 Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown.

Pengujian gagal karena pemeriksaan sudahKembali() tidak lagi dijalankan, sehingga peminjaman yang sudah dikembalikan masih dapat diproses. Akibatnya, aturan bahwa peminjaman yang sudah selesai tidak boleh diproses lagi tidak berjalan.

4\. Menghapus anotasi @BeforeEach pada PeminjamanServiceTest

Hasil pengujian: 8 dari 12 test pada PeminjamanServiceTest gagal (1 failure dan 7 error), sedangkan test berparameter hitungDenda tetap lulus. Contoh pesan: NullPointerException ... because "this.anggota" is null.

Pengujian error karena method siapkanData() tidak lagi dijalankan, sehingga bukuDao, service, buku, dan anggota bernilai null. Artinya, setiap test membutuhkan data awal yang sama, dan anotasi @BeforeEach yang menyiapkannya.

### Deklarasi Penggunaan AI

Saya menggunakan Claude untuk membantu menyusun catatan eksperimen. Seluruh hasil eksperimen saya jalankan dan periksa sendiri di NetBeans sebelum dicatat.