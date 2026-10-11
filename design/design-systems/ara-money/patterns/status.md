# Pola Status — loading, kosong, berhasil, gagal, konfirmasi

Semua pola memakai token & komponen bersama. Status yang **belum didukung** aplikasi
ditandai **RENCANA (V3)** — artinya komponennya akan disiapkan pada tahap desain,
namun penyambungannya ke state ViewModel adalah pekerjaan terpisah.

---

## 1. Loading

### 1.1 Skeleton layar (index data besar)
- Komponen: `ListScreenSkeleton` + `SkeletonBlock` (`components/Skeleton.kt`).
- Aturan baru: tinggi skeleton **mencerminkan tinggi seksi asli** agar tidak terjadi
  lompatan layout saat data datang.

| Layar | Hero | Baris |
|---|---|---|
| Beranda | 260dp (hero jatah hari ini) | 3 × 72dp |
| Laporan | 140dp (kartu ringkasan) | 3 × 72dp |
| Utang/Piutang | 120dp (ringkasan belum lunas) | 3 × 72dp |

- Shimmer 800ms (sudah ada), label `contentDescription = "Memuat data"`.
- Pagination/Laporan: **tidak** menampilkan skeleton saat berganti periode — cukup
  membiarkan konten lama terlihat (menghindari flicker). Skeleton hanya untuk muat pertama.

### 1.2 Loading aksi
- Tombol proses: `AraPrimaryButton(isLoading = true)` → spinner 22dp + `enabled = false`
  (dipakai Onboarding & Sheet transaksi).
- Proses backup/restore: `LinearProgressIndicator` + tombol "Cadangkan"/"Pulihkan"
  nonaktif + `confirmEnabled = false` pada dialog pemulihan (pola yang sudah ada di Pengaturan).

---

## 2. Kosong (empty)

- Komponen: `AraEmptyState` (ikon 34dp di ornamen bunga 88dp, judul `titleMedium`,
  deskripsi `bodySmall`, aksi opsional `TextButton` 48dp).
- **Tinggi minimum 200dp**, tumbuh bila deskripsi panjang (tidak memaksa tinggi tetap).
- Tiga varian wajib tersedia:

| Varian | Contoh salinan (dari aplikasi) |
|---|---|
| Kosong total | "Belum ada transaksi hari ini" + "Ketuk tombol + di kanan bawah untuk mencatat jajan atau pemasukan hari ini." |
| Kosong karena filter | "Tidak ada transaksi kategori ini hari ini" + "Pilih \"Semua\" atau kategori lain untuk melihat transaksi lainnya." |
| Kosong khusus layar | "Belum ada pengeluaran di periode ini", "Kakak belum punya utang", "Belum ada kategori di sini" |

- Aturan: empty state **tidak boleh** mengubah tinggi slot sekitarnya (lihat §5).

---

## 3. Berhasil (success)

### 3.1 Snackbar + Undo (pola utama, sudah ada)
- `AraSnackbarController.show(message, actionLabel = "Urungkan", onAction = …)`
  dari `LocalAraSnackbar` (dipasang di `AraNavGraph`).
- Durasi: `Long` bila ada aksi, `Short` bila tidak.
- Catatan jujur: Undo saat ini **fire-and-forget** — bila gagal, pengguna tidak
  diberi tahu. Perbaikan ini bagian dari V3 (bukan desain).

### 3.2 Banner sukses inline — **RENCANA (V3)**
- Komponen baru: `AraSuccessBanner` (varian `AraInlineBanner` dengan
  `isError = false` + warna `safeContainer`/`onSafeContainer`).
- Kapan: konfirmasi singkat di dalam sheet/dialog yang tetap terbuka setelah simpan.
- Belum terhubung ke state apa pun.

### 3.3 Konfirmasi non-blocking
- Teks snackbar sudah menggunakan salinan bahasa aplikasi ("Perubahan transaksi
  tersimpan", "Transaksi Rp35.000 dihapus", "Catatan untuk Nabila tersimpan").

---

## 4. Gagal (error)

### 4.1 Inline (di atas form / dalam sheet) — komponen sudah ada, wiring RENCANA
- Komponen: `AraInlineBanner(isError = true)` → `dangerContainer`/`onDangerContainer`,
  ikon peringatan, `bodySmall`.
- Sudah dipakai untuk pesan validasi nominal pada sheet Tambah Transaksi.
- Contoh salinan yang sudah ada: "Nominal harus lebih dari Rp0 ya, Kak".

### 4.2 Layar penuh — **RENCANA (V3), belum didukung state**
- Komponen baru: `AraErrorState` = struktur `AraEmptyState` + ikon peringatan +
  warna `dangerContainer` + tombol **Coba lagi** (aksesibilitas: tombol aksi 48dp).
- Menyediakan tiga tingkat: (a) error blokir layar, (b) error pada satu seksi,
  (c) error sementara lewat snackbar.
- **Tidak boleh diklaim berfungsi** sampai ViewModel mengembalikan `Result`
  (pekerjaan V3, di luar scope desain).

### 4.3 Salinan error yang harus distandarkan (V3)
"Gagal menyimpan transaksi. Coba lagi ya, Kak." · "Gagal menghapus catatan." ·
"Gagal memulihkan data. Berkas mungkin rusak, coba berkas cadangan lain." ·
"Tidak dapat membaca berkas cadangan."

---

## 5. Aturan stabilitas tinggi (mencegah lompatan layout)

Masalah audit: ringkasan harian Beranda hanya tampil saat ada transaksi → lompatan tinggi.
Solusi desain (visual, tanpa mengubah data):

1. Setiap bagian punya **slot dengan tinggi minimum**:
   - Ringkasan harian: 1 slot grid 2 kolangir (2 × 56dp) — **selalu dirender**;
     nilai kosong memakai placeholder "—" (bukan elemen hilang).
   - Filter kategori: tinggi tetap 48dp + LazyRow horizontal (tidak memengaruhi tinggi vertikal).
2. `LazyColumn` tetap memakai `Arrangement.spacedBy(16.dp)` konsisten.
3. Empty state memakai tinggi minimum 200dp, jadi mengganti daftar ↔ kosong
   tidak mengubah tinggi area konten.
4. Banner bertambah (mis. "tanggal kiriman sudah lewat") muncul **di dalam** hero,
   sehingga tinggi hero bertambah terkendali, bukan di luar slot.

---

## 6. Konfirmasi tindakan (dialog)

- Komponen: `AraConfirmDialog` (`components/AraComponents.kt`) — bentuk 28dp,
  ikon 32dp, judul `titleLarge`, isi `bodyMedium` + `extraContent` opsional,
  tombol konfirmasi 48dp (`AraDangerButton` bila destruktif), batal `TextButton` 48dp.
- Tabel pemakaian:

| Aksi | Dialog | Destruktif | Catatan |
|---|---|---|---|
| Hapus transaksi | `DeleteTransactionDialog` | ✅ | salinan dari `strings.xml` |
| Ubah transaksi > 24 jam | `OldTransactionWarningDialog` | ❌ | salinan dari `strings.xml` |
| Tandai lunas utang/piutang | `AraConfirmDialog` + `extraContent` (centang "Catat sebagai …") | ❌ | perilaku tidak diubah |
| Hapus catatan utang | `AraConfirmDialog` | ✅ | + Urungkan |
| Pulihkan backup | `AraConfirmDialog` + pratinjau isi berkas | ⚠ | `confirmEnabled = !isBackupInProgress` |
| Hapus kategori | `AlertDialog` lokal | ✅ | menjelaskan pengalihan kategori → sebaiknya memakai `AraConfirmDialog` |

- Dialog dengan isi panjang harus bisa di-scroll (`Column.verticalScroll`)
  dan tombol tetap berada di bawah (staggered), bukan terpotong.

---

## 7. Matriks ringkas (detail lengkap: `../../mockups/matrix.md`)

| Kondisi | Beranda | Laporan | Utang | Pengaturan | Kategori |
|---|---|---|---|---|---|
| Loading | ✅ skeleton | ✅ skeleton | ✅ skeleton | ⚠ progres backup | ❌ RENCANA |
| Kosong | ✅ (+filter) | ✅ (+filter) | ✅ per tab | ⚠ "0 kategori aktif" | ✅ per tab |
| Berisi | ✅ | ✅ + muat lebih banyak | ✅ + sheet detail | ✅ | ✅ |
| Sukses | ✅ snackbar+Undo | ✅ snackbar+Undo | ✅ snackbar+Undo | ✅ snackbar | ✅ snackbar |
| Error | ❌ RENCANA | ❌ RENCANA | ❌ RENCANA | ❌ RENCANA | ❌ RENCANA |
| Dialog/sheet | ✅ | ✅ | ✅ lunas/hapus/form | ✅ profil/target/tanggal/pulihkan | ✅ form/hapus |
| Kondisi khusus | — | — | — | ✅ backup berjalan | — |
