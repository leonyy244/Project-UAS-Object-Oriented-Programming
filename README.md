# Aplikasi Kasir (POS) — Java Swing + MySQL

Project UAS: Aplikasi Kasir sederhana dengan arsitektur **MVC**, konsep **OOP**,
dan koneksi ke **MySQL (XAMPP)**.

## Struktur Project (MVC)

```
src/kasirapp/
 ├── model/        -> User, Kategori, Produk, Transaksi, DetailTransaksi
 ├── dao/          -> UserDAO, KategoriDAO, ProdukDAO, TransaksiDAO (akses ke database)
 ├── controller/   -> AuthController, KategoriController, ProdukController, TransaksiController
 ├── view/         -> LoginForm, MainDashboard, KategoriView, ProdukView, KasirView, LaporanView
 ├── util/Koneksi.java  -> koneksi JDBC ke MySQL
 └── Main.java     -> entry point aplikasi
database/db_kasir.sql -> script pembuatan database + data contoh
```

Relasi tabel: `kategori` → `produk` → `detail_transaksi` ← `transaksi` → `users`
(5 tabel saling terhubung, lebih dari syarat minimal 3 tabel).

## Cara Setup di NetBeans

### 1. Siapkan Database
1. Jalankan **Apache** dan **MySQL** di XAMPP Control Panel.
2. Buka `http://localhost/phpmyadmin`.
3. Klik tab **Import**, pilih file `database/db_kasir.sql`, lalu klik **Go**.
   (Ini otomatis membuat database `db_kasir` beserta 5 tabel dan data contoh.)

### 2. Buat Project di NetBeans
1. Buka NetBeans → **File > New Project > Java with Ant > Java Application**.
2. Beri nama project **KasirApp**, hilangkan centang "Create Main Class" (karena sudah ada).
3. Setelah project dibuat, **copy semua isi folder `src/kasirapp`** dari zip ini
   ke folder `src` project NetBeans kamu (replace/ganti folder `kasirapp` yang ada).
4. Klik kanan project → **Clean and Build** untuk memastikan tidak ada error struktur.

### 3. Tambahkan MySQL Connector/J (JDBC Driver)
1. Download **MySQL Connector/J** (file `mysql-connector-j-x.x.x.jar`) dari
   https://dev.mysql.com/downloads/connector/j/ (pilih "Platform Independent").
2. Klik kanan **Libraries** pada project NetBeans → **Add JAR/Folder** → pilih file `.jar` tadi.

### 4. Sesuaikan Koneksi Database (jika perlu)
Buka `util/Koneksi.java`, sesuaikan jika password MySQL kamu bukan kosong:
```java
private static final String USER = "root";
private static final String PASSWORD = ""; // ganti jika XAMPP kamu pakai password
```

### 5. Jalankan Aplikasi
1. Klik kanan `Main.java` → **Run File** (atau Shift+F6).
2. Login dengan akun default:
   - **Admin**: `admin` / `admin123` (akses penuh: kasir, produk, kategori, laporan)
   - **Kasir**: `kasir1` / `kasir123` (hanya akses menu Kasir & Laporan)

## Fitur yang Sudah Diimplementasikan

| Fitur | Keterangan |
|---|---|
| Login multi-role | Admin & Kasir, hak akses menu berbeda |
| CRUD Kategori | Tambah/ubah/hapus kategori produk |
| CRUD Produk | Tambah/ubah/hapus produk, terhubung ke kategori, ada pencarian |
| Transaksi Kasir (POS) | Keranjang belanja, hitung total & kembalian otomatis, validasi stok |
| Update Stok Otomatis | Stok berkurang otomatis setiap transaksi tersimpan (pakai DB transaction/rollback) |
| Laporan Transaksi | Riwayat transaksi + detail item per transaksi + total penjualan |

## Poin Penilaian yang Dipenuhi

- **OOP**: Encapsulation (getter/setter di semua model), method dengan business logic
  di dalam objek (`Produk.kurangiStok()`, `Transaksi.hitungTotal()`), pemisahan tanggung jawab antar class.
- **MVC + Clean Code**: Model (data), View (tampilan Swing), Controller (logika & validasi),
  DAO (akses database) — tidak ada query SQL di View, tidak ada logic UI di Controller.
- **Kompleksitas**: relasi 5 tabel, JOIN query, database transaction (commit/rollback) saat
  simpan transaksi + update stok sekaligus, validasi bertingkat (form → controller → DAO).
- **Kreativitas & UI**: dashboard dengan role-based menu, live search produk, kalkulasi
  kembalian real-time saat mengetik, konfirmasi sebelum hapus data.

## Ide Pengembangan Lanjutan (opsional, buat nilai plus)
- Cetak struk transaksi (export ke PDF/print).
- Grafik penjualan harian/bulanan (pakai JFreeChart).
- Export laporan ke Excel/CSV.
- Manajemen user (tambah/hapus akun kasir) khusus admin.
- Diskon per transaksi atau member/pelanggan (tambah 1 tabel lagi: `pelanggan`).
