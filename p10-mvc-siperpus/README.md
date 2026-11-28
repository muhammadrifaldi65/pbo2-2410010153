# JAWABAN PRAKIKUM

1. new BukuDaoMemori() → aplikasi terbuka dengan data buku kosong. Yang perlu diubah hanya AplikasiBuku.
2. ika menambahkan kode PBO-001, muncul pesan kode sudah dipakai, lalu dialog kembali dengan isian sebelumnya agar tidak perlu mengetik ulang.
3. PanelBuku harus mengimpor BukuDao. Ini melanggar MVC karena View jadi menangani akses data/DAO, padahal seharusnya controller yang menghubungkan View dengan DAO.
4. Yang langsung gagal dikompilasi adalah BukuDaoMemori, karena sudah implements BukuDao tetapi belum memiliki method stokHabis().
5. Yang perlu diubah adalah BukuController, karena controller yang menangani aksi tombol. Bukan PanelBuku karena View hanya bertugas menampilkan komponen, bukan menjalankan logika aplikasi.


# Memakai Ai GEMINI untuk menjelaskan eror di kode 

```
  new BukuController(dao, jendela.getBukuPanel());
```
