# Matriks Kondisi Mockup — Ara Money

Legenda:
- ✅ **Didukung** — state sudah ada di aplikasi (mockup menggambarkan perilaku nyata).
- ⚠ **Sebagian** — state ada tapi tidak lengkap/inkonsisten.
- 🟡 **RENCANA** — komponen akan disiapkan, tetapi **belum didukung** ViewModel/UI aplikasi.
  Wajib diberi label pada mockup; jangan diklaim berfungsi.

Berkas mockup: `mockups/<layar>-<nomor>-<kondisi>.html`.
Setiap berkas memuat **dua frame**: 320dp & 411dp, dengan tombol light/dark dan
font scale 100%/200% (kendali pratinjau, bukan bagian dari aplikasi).
Data pada mockup = **ilustrasi** memakai salinan/ contoh aplikasi.

---

## 1. Beranda — `mockups/home-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Loading (skeleton) | ✅ | `home-01-loading.html` | `ListScreenSkeleton`, tinggi 260dp/3×72dp; `isLoading` |
| Kosong (belum ada transaksi) | ✅ | `home-02-empty.html` | `AraEmptyState`, aksi "Lihat riwayat di Laporan" |
| Kosong karena filter kategori | ✅ | `home-03-filter-empty.html` | varian "Tidak ada transaksi kategori ini hari ini" |
| Berisi (data lengkap) | ✅ | `home-04-filled.html` | hero + slot ringkasan + chip filter + daftar + watermark |
| Dialog konfirmasi hapus + transaksi >24j | ✅ | `home-05-dialogs.html` | overlay `DeleteTransactionDialog` & `OldTransactionWarningDialog` |
| Error layar | 🟡 RENCANA | `home-06-error-planned.html` | `AraErrorState` — wiring ke ViewModel adalah pekerjaan terpisah |
| Kondisi khusus: tanggal kiriman lewat | ✅ | `home-04-filled.html` (banner di dalam hero) | `needsAllowanceDateUpdate` |

Catatan desain: slot ringkasan harian **selalu dirender** (2 sel, placeholder "—"),
sehingga tinggi konten tidak berubah saat kosong/berisi.

## 2. Laporan — `mockups/report-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Loading | ✅ | `report-01-loading.html` | skeleton kartu ringkasan 140dp + 3 baris |
| Kosong periode | ✅ | `report-02-empty.html` | "Belum ada pengeluaran di periode ini" |
| Kosong karena filter kategori | ✅ | `report-03-filter-empty.html` | "Ketuk kategori yang sama sekali lagi untuk menghapus filter" |
| Segmen Ringkasan | ✅ | `report-04-ringkasan.html` | 3 kartu stat + donat 220dp |
| Segmen Kategori | ✅ | `report-05-kategori.html` | breakdown + progress + persen; ketuk untuk filter |
| Segmen Transaksi | ✅ | `report-06-transaksi.html` | header tanggal + item + aksi |
| "Muat lebih banyak" | ✅ | `report-07-load-more.html` | `displayLimit += 30`, tombol 48dp |
| Error layar | 🟡 RENCANA | `report-08-error-planned.html` | belum didukung |
| Filter periode | ✅ | tampil di semua berkas | Bulanan/Harian/Rentang **dipertahankan** di atas segmen konten |

## 3. Utang/Piutang — `mockups/splitbill-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Loading | ✅ | `splitbill-01-loading.html` | skeleton hero 120dp + 3 baris |
| Kosong per tab | ✅ | `splitbill-02-empty.html` | "Kakak belum punya utang" / "Belum ada yang berutang ke Kakak" |
| Berisi (daftar orang) | ✅ | `splitbill-03-filled.html` | hero ringkasan + tab + kartu per orang |
| Sheet detail per orang | ✅ | `splitbill-04-detail-sheet.html` | seksi **Aktif** & **Lunas** (lazy), "Catat Baru" |
| Dialog tandai lunas | ✅ | `splitbill-05-settle-dialog.html` | opsi "Catat sebagai pemasukan/pengeluaran" **tidak diubah** |
| Dialog hapus catatan | ✅ | `splitbill-05-settle-dialog.html` (varian) | destructive + Urungkan |
| Error layar | 🟡 RENCANA | `splitbill-06-error-planned.html` | belum didukung |

## 4. Pengaturan — `mockups/settings-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Berisi | ✅ | `settings-01-filled.html` | profil, keuangan, tema, cadangan, tentang |
| Backup/restore berjalan | ✅ | `settings-02-backup-running.html` | `LinearProgressIndicator`, tombol nonaktif |
| Dialog konfirmasi pemulihan | ✅ | `settings-03-restore-confirm.html` | pratinjau isi berkas |
| Dialog profil / target / tanggal | ✅ | `settings-04-dialogs.html` | `EditProfileDialog`, `DailyTargetPicker`, `AllowanceDateDialog` |
| Loading awal | ⚠ | — | tidak ada skeleton; hanya progres backup |
| Error layar | 🟡 RENCANA | — | kini hanya snackbar `feedbackMessage` |

## 5. Kelola Kategori — `mockups/categories-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Kosong per tab | ✅ | `categories-01-empty.html` | "Belum ada kategori di sini" + aksi |
| Berisi | ✅ | `categories-02-filled.html` | segmented hitungan + kartu kategori + chip Bawaan/Sistem |
| Dialog form kategori | ✅ | `categories-03-form-dialog.html` | pratinjau 60dp, nama, toggle jenis, warna, grid ikon |
| Dialog hapus kategori | ✅ | `categories-04-delete-dialog.html` | destructive + penjelasan pengalihan transaksi |
| Loading | ⚠ | — | tidak ada indikator |
| Error layar | 🟡 RENCANA | — | kini hanya snackbar |

## 6. Sheet transaksi — `mockups/sheets-*.html`

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Tambah transaksi | ✅ | `sheets-01-add-transaction.html` | numpad, kategori, tanggal, catatan, Simpan |
| Ubah transaksi | ✅ | `sheets-02-edit-transaction.html` | banner "> 24 jam" + tombol Hapus/Simpan |
| Simpan gagal / validasi | ✅ | `sheets-03-error-banner.html` | `AraInlineBanner(isError = true)` |
| Sukses (banner inline) | 🟡 RENCANA | — | hari ini snackbar; banner inline rencana |

---

## 7. Onboarding — `mockups/onboarding-*.html` (baru)

| Kondisi | Status | Berkas | Catatan |
|---|---|---|---|
| Langkah 1 — Selamat datang | ✅ | `onboarding-01-welcome.html` | logo asli 105dp + field nama + watermark |
| Langkah 2 — Saldo saat ini | ✅ | `onboarding-02-balance.html` | `FloralDecoration` 110dp lavender + ikon Savings 44dp |
| Langkah 3 — Target harian | ✅ | `onboarding-03-target.html` | preset picker + kartu estimasi |
| Langkah 4 — Tanggal kiriman | ✅ | `onboarding-04-date.html` | DatePicker (hanya hari ini & setelahnya) + aksi sekunder "Lewati" |

Catatan: onboarding memakai `SakuraBackground` yang sama dengan layar utama; indikator
langkah pil `PrimarySakuraPink`; logo memakai **aset asli** (`mockups/assets/app_logo.png`,
salinan dari `res/drawable/`). Pager tidak bisa digeser bebas (`userScrollEnabled = false`).

---

## Cakupan pemeriksaan setiap mockup
1. Lebar 320dp & 411dp — nominal, nama kategori, tanggal, status tidak terpotong/bertumpuk.
2. Font scale 100% & 200% — teks tetap terbaca; kontrol tetap ≥ 48dp.
3. Light & dark — kontras terjaga.
4. Setiap kontrol punya deskripsi; ornamen disembunyikan.
5. Pilihan punya `Role` + status terpilih.
6. Tidak ada kontrol < 48dp.

## Cakupan pemeriksaan setiap mockup
1. Lebar 320dp & 411dp — nominal, nama kategori, tanggal, status tidak terpotong/bertumpuk.
2. Font scale 100% & 200% — teks tetap terbaca; kontrol tetap ≥ 48dp.
3. Light & dark — kontras terjaga.
4. Setiap kontrol punya deskripsi; ornamen disembunyikan.
5. Pilihan punya `Role` + status terpilih.
6. Tidak ada kontrol < 48dp.

## Hasil pemeriksaan (pada artefak HTML, bukan perangkat)
Pemeriksaan visual dilakukan dengan mengambil tangkapan layar headless (Microsoft Edge
`--headless --screenshot`) dari server pratinjau lokal, pada kombinasi:
light/dark × font 100%/200% × 320dp/411dp. Pratinjau kondisi tertentu juga bisa dibuka
langsung via parameter URL: `?theme=dark&fs=200&width=320`.

Temuan dan tindak lanjut:

| Temuan | Kondisi | Tindakan |
|---|---|---|
| Label segmented control saling tumpang tindih | 320dp + font 200% | Ditemukan saat pemeriksaan → **diperbaiki**: label dibungkus `.seg__label` (clamp 2 baris, putus di batas kata) dan pada frame ≤ 360dp segmented control menjadi gulir mendagar sehingga label lengkap tetap terbaca |
| Kartu "Muat lebih banyak" & tombol dialog sempat di bawah 48dp | 320dp + font 200% | Diperbaiki: `min-height` 48dp via token |
| Nominal & nama kategori pada baris `SpaceBetween` | 320dp + font 200% | Nominal `white-space: nowrap` + ellipsis; nama kategori `clip-1`; tanggal turun ke baris sendiri (wrap) |
| Teks panjang kartu ringkasan ("Sisa Saku (Pemasukan − Pengeluaran)") | 320dp + font 200% | Dibolehkan membungkus (tidak dipotong) — kartu tumbuh ke bawah |
| Karakter rusak (mojibake) pada 19 berkas batch penyegaran (report/settings/categories/sheets/splitbill) | semua kombinasi | Diperbaiki: UTF-8 ganda (terbaca cp1252) diterjemahkan ulang sekali laju; BOM dibuang agar konsisten dengan 12 berkas lain; verifikasi nol residu + tangkapan layar |
| Swatch warna 44dp & sel ikon 42dp (pelanggaran target sentuh di `rules/a11y.md`) | dialog kategori | Diperbaiki di `_shared.css`: keduanya `var(--touch-min)` (48dp) |
| Spacing/radius di luar skala di `_shared.css` & gaya inline (2/5/6/10/14px, radius 18px) | semua layar | Diganti token (`--space-*`, `--radius-*`); blok inline berulang diganti utilitas bersama (`.summary-grid`, `.badge-pair`, `.center-block`, `.btn-row`, `.date-head`, `.date-sub`) |
| Tinggi `AraPrimaryButton` 52dp ditulis inline tanpa token | sheet transaksi | Token `--touch-primary: 52px` ditambahkan; `.btn--primary` memakainya, inline `min-height:52px` dihapus; baris tombol campuran diratakan via `.btn-row` (`align-items: stretch`) |
| Identitas sakura berkurang setelah refinement (kelopak 18× → 4 blob, bunga hero/empty/FAB jadi lingkaran polos, watermark hanya di Beranda, onboarding tanpa mockup) | semua layar | Dipulihkan dari kode: `.app` memakai 18 kelopak (ukuran/warna/alpha = `SakuraBackground.kt`), `.floral` (SVG 5 kelopak bernombuk + 10 benang sari) di hero 116dp/empty 88dp/FAB 54dp/onboarding 110dp, watermark dipasang di 5 layar sesuai aplikasi, 4 mockup onboarding baru + logo asli |

Trade-off yang dicatat (untuk tahap implementasi Compose):
- Pada 320dp + font 200%, segmented control **menggulir mendatar**; segmen ketiga tidak
  terlihat penuh tanpa menggulir. Alternatif di Compose: pola `ScrollableTabRow`/segmen
  yang lebih sedikit, atau label lebih pendek — **tidak diubah** di tahap desain karena
  salinan label harus sama dengan aplikasi.
