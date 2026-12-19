# HASIL EKSPERIMEN PRAKTIKUM 6

<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/37cf1b85-161f-494c-a028-4e7b0ee736c5" />


1. Ubah DENDA_PER_HARI menjadi 2000.
* Results:

Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:133 expected: <1000> but was: <2000>
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:133 expected: <5000> but was: <10000>
  PeminjamanServiceTest.kembaliTerlambatDikenaiDenda:102 expected: <3000> but was: <6000>

2. Pada hitungDenda, ganti Math.max(0, hariTerlambat) * DENDA_PER_HARI menjadi hariTerlambat
* DENDA_PER_HARI.
* Failures: 
  PeminjamanServiceTest.hitungDendaSesuaiHariTerlambat:133 expected: <0> but was: <-2000>

3. Pada kembalikan, jadikan pemeriksaan sudahKembali() sebagai komentar.
* Failures: 
  PeminjamanServiceTest.kembalikanDuaKaliDitolak:112 Expected id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException to be thrown, but nothing was thrown.

4. Hapus anotasi @BeforeEach pada PeminjamanServiceTest.
* Hasil: 1 Failure dan 7 Errors (8 test gagal).
Failure (1):
pinjamDitolakJikaAnggotaTidakAda: mengharapkan AturanPeminjamanException, tetapi yang muncul NullPointerException.
Errors (7):
kembaliTepatWaktu, kembaliTerlambatDikenaiDenda, kembalikanDuaKaliDitolak, pinjamDitolakJikaMencapaiBatas, pinjamDitolakJikaStokHabis, pinjamMengurangiStokDanMenetapkanJatuhTempo, tanggalKembaliSebelumPinjamDitolak: semuanya gagal dengan NullPointerException karena this.anggota, this.buku, atau this.bukuDao bernilai null.
Penyebab: Tanpa @BeforeEach, method siapkanData() tidak dijalankan sebelum setiap test sehingga objek data awal tidak pernah diinisialisasi.

# MENGGUNAKAN AI GEMINI UNTUK 
```
Menambahkan method public Peminjaman perpanjang(int peminjamanId, LocalDate tanggal) throws AturanPeminjamanException di PeminjamanService.java
```
