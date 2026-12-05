![alt text](image.png)

# JAWABAN DAN PERTANYAAN PRAKTIKUM 6 

1. Muncul pesan Eror koneksi gagal
2. file nya jadi gak bisa di temukan dari methon baca konfigurasi
3. INSERT ditolak karena kolom kode punya constrait unique
4. Program eror SQLException No value specified for parameter 1 karena ada tanda tanya di sql belum diisi nilainnya sehingga query gak bisa di eksekusi 


menggunakan AI CLAUDE menanyakan kenapa eror di bagian ubah email

```
    public static void main(String[] args) throws SQLException {
        tampilkanSemua();
        int id = tambah("2410099999", "Muhammad Rifaldi", "Informatika", "rifaldi@gmail.com");
        System.out.println("Buku baru disimpan dengan id " + id);
        ubahEmail("2410099999", "rifaldi@gmail.com");
        cariNama("Rifaldi");
        hapusNpm("2410099999");
        tampilkanSemua();
    }

```