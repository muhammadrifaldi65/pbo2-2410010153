# JAWABAN PRAKIKUM

1. Tambahkan satu buku, tutup aplikasi, lalu jalankan lagi. Bandingkan dengan perilaku aplikasi Pertemuan 10.
2. Pilih buku PBO-001 lalu klik Hapus. Mengapa penghapusan ditolak, dan dari mana pesan tersebut berasal?
3. Klik Stop di Laragon, lalu klik tombol Cari. Pesan apa yang muncul? Jalankan kembali MySQL setelahnya.
4. Di HeidiSQL, jalankan UPDATE buku SET judul = 'Pro Git Edisi 2' WHERE kode = 'GIT-001',
lalu klik Cari di aplikasi. Mengapa tabel langsung berubah?
5. Ganti kembali new BukuDaoJdbc() menjadi BukuDaoMemori.denganContoh(). Apakah aplikasi masih
berjalan saat MySQL mati?

Jawaban 
1. Bedanya yang 10 gak tersimpan sedangkan p12 datanya disimpan di database
2. Penghapusan ditolak karena buku PBO-001 masih direferensikan oleh tabel peminjaman (memiliki riwayat peminjaman), sehingga MySQL menolak perintah DELETE akibat constraint foreign key (SQLIntegrityConstraintViolationException).
3. Data buku gagal di baca dan kalau di hidupin sudah bisa dan berfungsi
4. Karena saat tombol Cari diklik, BukuController menjalankan method muatData() yang langsung memanggil dao.semua() atau dao.cari(kata) pada BukuDaoJdbc.
5. berjalan karena data membaca dari list dan ram bukan dari database

# Memakai Ai GEMINI untuk menjelaskan eror di kode 
