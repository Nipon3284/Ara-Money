# Keputusan Desain Terkunci — Ara Money (Sakura Refine)

Keputusan ini disetujui sebelum artefak dibuat. Dipakai agar tidak ada ambiguitas
saat implementasi nanti.

## Arah & ruang lingkup
1. **Arah visual**: Sakura Refine. Identitas sakura (gradien hero, kelopak latar,
   `FloralDecoration`, `CuteFAB`, watermark "hansara") dipertahankan; pemakaian token dirapikan.
2. **Layar terdampak desain**: Beranda, Laporan, Utang/Piutang, Pengaturan, Kelola Kategori
   (+ sheet & dialog terkait).
3. **Laporan**: tiga segmen konten **Ringkasan | Kategori | Transaksi**. Filter periode
   yang sudah ada (Bulanan / Harian / Rentang) **dipertahankan** dan tetap di atas segmen.
4. **Urutan implementasi nanti**: per layar, dimulai dari **Beranda**.
   Urutan: Beranda → Pengaturan → Kelola Kategori → Utang/Piutang → Laporan.
5. **Error state & success banner** yang belum didukung aplikasi diberi label
   **RENCANA**, tidak diklaim sudah berfungsi.
6. **Nama folder**: `./design/design-systems/ara-money/`. Bahasa artefak Indonesia.
7. **Nama wireframe**: deskriptif + bernomor, mis. `home-01-loading.html`.
8. **`matrix.md`** adalah dokumentasi matriks kondisi utama; versi HTML hanya bila
   benar-benar didukung viewer.
9. **Data contoh** diberi tanda ilustrasi bila bukan data aktual pengguna.
10. **Contoh kode Compose** hanya untuk komponen baru/berubah, dan ditandai
    **belum diuji**.

## Batas scope (TIDAK dikerjakan pada tahap desain/implementasi visual)
- Refactor arsitektur: `SavedStateHandle`, meratakan `combine` 7–11 flow,
  memindahkan state dialog keluar dari ViewModel, enum untuk `type`/`direction`.
- Logika data & bisnis: aturan transaksi, validasi nominal, aturan pelunasan
  Utang/Piutang (termasuk opsi "Catat sebagai pemasukan/pengeluaran"), filter laporan,
  backup/restore JSON, seed kategori, migrasi Room.
- Penyimpanan: memperbaiki Undo yang gagal senyap, kegagalan simpan senyap,
  kegagalan onboarding, dan pencadangan preferensi DataStore.
- Menghapus kode mati, menambah fitur baru, mengubah bahasa/teks produk.

## Status state di aplikasi saat ini (fakta, dipakai untuk melabeli mockup)
| Layar | Loading | Empty | Error visual |
|---|---|---|---|
| Beranda | ✅ skeleton (`isLoading`) | ✅ + varian filter | ❌ RENCANA |
| Laporan | ✅ skeleton | ✅ periode kosong & filter | ❌ RENCANA |
| Utang/Piutang | ✅ skeleton | ✅ per tab | ❌ RENCANA |
| Pengaturan | ⚠ hanya progres backup | ⚠ "0 kategori aktif" | ❌ RENCANA (kini snackbar) |
| Kelola Kategori | ❌ | ✅ per tab | ❌ RENCANA (kini snackbar) |
| Sheet transaksi | ✅ spinner tombol | ✅ kategori kosong | ✅ banner validasi |

## Sifat mockup
- Wireframe/spec visual HTML, **bukan** render Compose asli.
- Frame 320dp & 411dp, light/dark, font scale 100% & 200%.
- Data contoh = ilustrasi.
