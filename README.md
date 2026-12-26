# Ara Money

Aplikasi pencatat keuangan pribadi untuk Android yang bekerja **sepenuhnya offline**. Ara Money membantu kamu mengatur uang saku, mencatat pengeluaran dan pemasukan dengan cepat, serta memantau "jatah jajan" harian.

## Fitur

- **Jatah Jajan Hari Ini** — perhitungan otomatis kuota belanja harian dari sisa saldo dan target harian.
- **Catat Transaksi Cepat** — input dock dengan nominal yang selalu terlihat di atas numpad, pemilih kategori satu baris + dialog pencarian "Semua Kategori", catatan opsional yang bisa dilipat, dan tanggal.
- **Ubah/Hapus Transaksi** — edit transaksi riwayat dengan konfirmasi untuk transaksi berusia lebih dari 24 jam dan opsi urungkan saat menghapus.
- **Laporan** — evaluasi bulanan, harian, dan rentang tanggal, lengkap dengan komposisi pengeluaran per kategori.
- **Utang & Split Bill** — catat utang/piutang dan pembagian tagihan.
- **Kategori Kustom** — kelola kategori pengeluaran dan pemasukan sendiri.
- **Widget "Jajan Hari Ini"** — widget homescreen dengan ekspresi SpongeBob & Squidward dan tombol tambah transaksi cepat.
- **Backup & Restore** — ekspor dan impor data dalam format JSON.
- **Tema & Privasi** — mode terang/gelap; seluruh data tersimpan lokal di perangkat (Room + DataStore), tanpa server.

## Instalasi APK

File instalasi siap pakai tersedia di root repositori:

**[AraMoney-v1.0.0-hansara.apk](AraMoney-v1.0.0-hansara.apk)** (±20 MB)

### Cara memasang di HP

1. Unduh file `AraMoney-v1.0.0-hansara.apk` ke HP (ketuk tautan di atas, lalu pilih **Download/Unduh**; jika GitHub menampilkan halaman file, ketuk tombol **Download**).
2. Buka file APK tersebut dari aplikasi **File/Unduhan**.
3. Jika muncul peringatan **"Untuk keamanan, HP kamu tidak diizinkan memasang aplikasi tak dikenal dari sumber ini"**, ketuk **Setelan**, lalu aktifkan **Izinkan dari sumber ini** untuk aplikasi File/Peramban yang kamu pakai.
4. Ketuk **Instal**, lalu **Buka**.
5. Saat pertama kali dibuka, selesaikan **onboarding** singkat (nama panggilan, uang saku/saldo awal, target harian) untuk mulai mencatat.

Bisa juga lewat ADB:

```bash
adb install -r AraMoney-v1.0.0-hansara.apk
```

### Persyaratan

- Android 8.0 (Oreo, API 26) atau lebih baru.
- Ruang penyimpanan kosong ±50 MB.
- Tidak perlu koneksi internet.

### Catatan

- APK di atas adalah build **debug** dengan ID aplikasi `com.aramoney.app.debug`, sehingga bisa dipasang berdampingan dengan versi rilis/debug lain dan tidak menimpa data aplikasi lain.
- Karena dicatat di dalam repositori, pembaruan ke depan akan mengganti file APK yang sama.

## Build dari Source

Prasyarat: JDK 17, Android SDK (compileSdk 35), dan Android Studio (opsional).

```bash
# Build APK debug
./gradlew assembleDebug
# Hasil: app/build/outputs/apk/debug/app-debug.apk

# Jalankan unit test
./gradlew testDebugUnitTest
```

Di Windows gunakan `gradlew.bat`.

## Struktur Proyek

```
app/src/main/java/com/aramoney/app/
├── data/          # Room, DataStore, repository, backup JSON
├── domain/        # model, use case (validasi, hitung jatah jajan)
├── presentation/  # layar Compose, komponen, tema, navigasi
├── widget/        # widget Jajan Hari Ini
└── di/            # modul Hilt
```

## Keamanan & Privasi

- Tidak ada data pribadi yang dikirim ke server; semua data keuangan tersimpan di perangkat.
- File sensitif seperti `local.properties`, keystore, dan konfigurasi lokal editor tidak disertakan di repositori.
