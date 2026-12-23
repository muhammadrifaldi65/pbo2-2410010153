# JAWABAN EKSPERIMEN PRAKTIKUM 6

1. Di LaporanDaoJdbc.peminjamanAktif, ganti IS NULL menjadi = NULL. Apa yang tampil di halaman Peminjaman? Kembalikan seperti semula.
2. Pinjamkan buku kepada anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang menghasilkannya?
3. Kembalikan buku dengan tanggal kembali setelah jatuh tempo. Buka tab Buku, lalu jelaskan mengapa stok langsung berubah tanpa menekan tombol apa pun.

Jawaban
1. Tabel peminjaman jadi kosong dan tidak ada data yang tampil, karena di SQL tidak bisa pakai = NULL, harus pakai IS NULL untuk cek data yang masih kosong.
2. Muncul pesan peringatan bahwa anggota sudah meminjam 3 buku dan harus mengembalikan salah satu buku terlebih dahulu. Pesan ini dihasilkan oleh kelas PeminjamanService di method pinjam lewat AturanPeminjamanException.
3. Karena waktu buku dikembalikan, stok di database langsung ditambah oleh PeminjamanService. Lalu saat pindah ke tab Buku, event stateChanged di JendelaUtama otomatis memanggil bukuController::segarkan, jadi data buku langsung dimuat ulang dari database tanpa menekan tombol apa pun.

# JAWABAN EKSPERIMEN TUGAS 2

1. Pada halaman Laporan, isi 01/09/2026 sampai 30/09/2026 dan pilih status Terlambat. Mengapa hasilnya dapat berbeda jika dicoba pada hari lain?
2. Klik Ekspor CSV, lalu buka file di Excel. Apakah kolom Denda dapat dijumlahkan dengan rumus SUM?
3. Klik Cetak dan pilih Microsoft Print to PDF. Periksa judul dan nomor halaman pada file PDF.

Jawaban
1. Karena status terlambat dibandingkan dengan tanggal hari ini dari LocalDate.now(). Jadi kalau dicoba di hari lain, peminjaman yang tadinya belum lewat jatuh tempo bisa berubah jadi terlambat.
2. Bisa, karena data denda di TableModel disimpan sebagai angka Long, bukan teks Rp3.000. Format Rp cuma dipakai saat tampil di tabel lewat RupiahRenderer, jadi pas diekspor ke CSV tetap angka biasa dan bisa dijumlahkan pakai rumus SUM di Excel.
3. Di file PDF sudah tampil judul laporan beserta rentang tanggalnya di bagian atas dan nomor halaman di bagian bawah (Halaman 1, dst.).

# Screenshoot 
<img width="1917" height="1077" alt="image" src="https://github.com/user-attachments/assets/c15b3a64-bdb8-41e2-bdca-8117b2b0da26" />


# Deklarasi Ai Memakai gemini untuk membantu mengerjakan Tugas 1 dan 2 
