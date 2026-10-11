# Inventaris Komponen — Ara Money

Hanya komponen yang **benar-benar ada** di kode yang dicatat di bawah.
Kolom **Status** memakai: ✅ sesuai · ⚠ perlu perbaikan · ❌ belum ada (RENCANA).
Tinggi minimum mengacu pada target sentuh 48dp.

Lokasi singkatan: `C/` = `app/src/main/java/com/aramoney/app/presentation/components/`.

---

## 1. Tombol

| Komponen | Lokasi | Keterangan | Tinggi min | Status |
|---|---|---|---|---|
| `AraPrimaryButton` | `C/AraComponents.kt:68` | tombol utama; `isLoading` → spinner 22dp + nonaktif; `leadingIcon` | 52dp | ✅ |
| `AraDangerButton` | `C/AraComponents.kt:120` | aksi destruktif | 48dp | ✅ |
| `AraSecondaryButton` | `C/AraComponents.kt:142` | tombol bergaris | 48dp | ✅ |
| `CuteFAB` | `C/CuteFAB.kt:44` | FAB gradien sakura, animasi scale 0.88 + rotate 45° saat ditekan | 62dp | ✅ |
| Tombol dialog "Simpan/Batal" tulis manual | `category/ManageCategoriesScreen.kt:548,599`, `profile/EditProfileDialog.kt:310` | duplikat `AraConfirmDialog`; radius 14dp | ~48dp | ⚠ ganti komponen bersama |
| Tombol "Tandai Lunas" | `splitbill/SplitBillScreen.kt:806` | radius 10dp, padding 4dp | **40dp** | ⚠ naikkan ke 48dp |

## 2. Pemilih & segmented

| Komponen | Lokasi | Keterangan | Tinggi min | Status |
|---|---|---|---|---|
| `AraSegmentedControl<T>` | `C/AraComponents.kt:175` | pil, animasi warna 180ms, `Role.Tab`, `selectableGroup` | **44dp** | ⚠ naikkan 48dp |
| `TransactionKindToggle` | `C/TransactionFormComponents.kt:70` | Pengeluaran/Pemasukan; INCOME memakai `Color(0xFF388E3C)` di dark | 44dp | ⚠ token warna |
| `ThemeSelectionRow` | `settings/SettingsScreen.kt:412` | 3 opsi tema, `Role.RadioButton`, `selectableGroup` | ~48dp | ✅ |
| `CategoryTabFilter` + segmented hitungan | `category/ManageCategoriesViewModel.kt:17`, `category/ManageCategoriesScreen.kt:165` | Semua/Pengeluaran/Pemasukan + jumlah | 44dp | ⚠ 48dp |

## 3. Input nominal & tanggal

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `AmountDisplay` | `C/TransactionFormComponents.kt:88` | nominal besar + pesan validasi inline; `liveRegion = Polite`, `mergeDescendants` | ✅ |
| `QuickAmountChips` | `C/TransactionFormComponents.kt:138` | +10rb/+20rb/+50rb/+100rb, haptic | 44dp → ⚠ 48dp |
| `RupiahVisualTransformation` | `C/RupiahVisualTransformation.kt` | pemformat ribuan saat mengetik | ✅ |
| `AraNumpad` | `C/TransactionFormComponents.kt:271` | 12 tombol, tekan-lama DEL = hapus semua; deskripsi "Tiga nol" | 52dp/tombol ✅ |
| `TransactionDateSelector` | `C/TransactionDateSelector.kt:59` | chip Hari ini / Kemarin / Pilih tanggal + `DatePickerDialog` | 40dp → ⚠ 48dp |
| `DateChip` | `C/TransactionDateSelector.kt:150` | `FilterChip` M3 | **40dp** | ⚠ |
| `AllowanceDateDialog` | `C/TransactionDateSelector.kt:114` | tanggal kiriman, hanya hari ini & setelahnya | ✅ |
| `DailyTargetPicker` | `C/DailyTargetPicker.kt:46` | preset 20rb/30rb/50rb + nominal kustom | 48dp ✅ |
| `araTextFieldColors()` | `C/AraComponents.kt:478` | warna field bersama | ✅ (dipakai tidak konsisten — `EditProfileDialog:235` tulis sendiri ⚠) |
| Field "Catatan (opsional)" | `addtransaction/AddTransactionSheet.kt:164`, `components/EditTransactionSheet.kt:166` | markup identik di 2 tempat | ⚠ ekstrak `AraNoteField` |

## 4. Kategori

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `CategoryBubblePicker` + `CategoryBubble` | `C/TransactionFormComponents.kt:186` | `FlowRow`, `Role.RadioButton`, animasi scale/border | 44dp → ⚠ 48dp |
| `CategoryChip` / `AllCategoryChip` | `C/CategoryChip.kt:62,150` | chip filter, animasi scale 1.05 | **48dp** ✅ |
| `CategoryManageCard` | `category/ManageCategoriesScreen.kt:233` | kartu kategori + chip jenis + chip Bawaan/Sistem | radius 16dp ⚠ → 20dp |
| `getCategoryIconVector` / `availableCategoryIcons` | `C/CategoryIconHelper.kt:39` | **23 ikon** bawaan | ✅ |
| Pemilih warna (8 swatch) | `category/ManageCategoriesScreen.kt:372` | `#F48FB1` dll ditulis literal | ⚠ pindah ke token |
| Pemilih ikon (grid 5 kolom) | `category/ManageCategoriesScreen.kt:492` | `chunked(5)` manual; **`clickable` biasa tanpa `Role`/status terpilih** | ⚠ a11y |
| `parseColor(tintColorHex)` | 4 tempat: `TransactionListItem:109`, `CategoryChip:118`, `ManageCategoriesScreen:259,377,454`, `TransactionFormComponents:231`, `ReportScreen:841,893` | fallback `PrimarySakuraPink` | ⚠ ekstrak `parseCategoryColor()` |

## 5. Daftar & item

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `TransactionListItem` | `C/TransactionListItem.kt:54` | ikon 44dp, tombol hapus 48dp, `contentDescription` lengkap + `CustomAccessibilityAction("Hapus transaksi")`, `onClickLabel = "Ubah transaksi"` | ✅ **contoh baik** |
| `DateSectionHeader` | `report/ReportScreen.kt:640` | "Hari ini •"/"Kemarin •" + total masuk/keluar | ✅ |
| `CategoryBreakdownItem` | `report/ReportScreen.kt:887` | progress 6dp + persen, `clearAndSetSemantics` + status filter | ✅ |
| `PersonDebtGroupCard` | `splitbill/SplitBillScreen.kt:472` | avatar inisial 48dp tanpa deskripsi; kartu `clickable` tanpa `Role`/`onClickLabel` | ⚠ |
| `SubDebtItemCard` | `splitbill/SplitBillScreen.kt:695` | badge Lunas/Belum Lunas ditulis 2× (struktur identik) | ⚠ ekstrak `AraStatusBadge` |
| `PersonDetailSheet` | `splitbill/SplitBillScreen.kt:576` | daftar sub-catatan pakai `forEach` dalam `Column.verticalScroll` | ⚠ wajib jadi `LazyColumn` + `key` |

## 6. Kartu, hero, header

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `AraScreenHeader` | `C/AraComponents.kt:241` | overline + judul + back + actions, `heading()` | ✅ |
| `AraSectionTitle` | `C/AraComponents.kt:293` | judul seksi | ✅ |
| `AraCard` | `C/AraComponents.kt:489` | kartu + soft shadow | ✅ |
| `SafeToSpendHeroCard` | `C/SafeToSpendHeroCard.kt:56` | gradien, count-up 600ms, chip status, 2 metrik, footer saldo, banner tanggal kiriman **di dalam kartu** | ✅ |
| `DebtSummaryHeroCard` | `splitbill/SplitBillScreen.kt:392` | gradien horizontal; radius 24dp | ⚠ → 28dp (`AraShape.large`) |
| `ReportStatCards` / `StatSummaryCard` | `report/ReportScreen.kt:694,727` | radius 18dp, shadow 3dp | ⚠ → `AraShape.card` |
| `CustomDonutChartCard` | `report/ReportScreen.kt:766` | kotak 220dp, busur 32dp, animasi 900ms; deskripsi semantik lengkap | ✅ |
| `SettingsActionRow` | `settings/SettingsScreen.kt:367` | baris 56dp + ikon lingkaran 40dp + trailing | ✅ (trailing tanpa deskripsi ⚠) |
| `ProfileCard`, `AboutAppCard` | `settings/SettingsScreen.kt:283,462` | kartu profil & tentang | ✅ |
| `AraBottomBar` / `AraBottomNavItem` | `navigation/AraBottomBar.kt:62,117` | 4 tab, label tampil saat aktif, animasi 180ms, `Role.Tab` | ✅ (radius 26dp ⚠ → 28dp) |

## 7. Status & feedback

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `AraEmptyState` | `C/AraComponents.kt:418` | ornamen bunga 88dp + ikon 34dp + judul + deskripsi + aksi | ✅ |
| `SkeletonBlock` / `ListScreenSkeleton` | `C/Skeleton.kt:28,51` | shimmer 800ms, `contentDescription = "Memuat data"` | ⚠ samakan tinggi dengan seksi asli |
| `AraInlineBanner` | `C/AraComponents.kt:503` | inline warning/error | ✅ |
| `AraSnackbarController` + `LocalAraSnackbar` | `C/AraSnackbar.kt:21,53` | snackbar global (bertahan saat sheet/dialog ditutup), aksi Urungkan | ✅ |
| `AraConfirmDialog` | `C/AraComponents.kt:311` | dialog konfirmasi + `extraContent`, tombol 48dp | ✅ |
| `OldTransactionWarningDialog`, `DeleteTransactionDialog` | `C/AraComponents.kt:378,395` | salinan dari `strings.xml` | ✅ |
| `AraSuccessBanner` | — | banner sukses inline (varian `AraInlineBanner`, warna `safeContainer`) | ❌ RENCANA |
| `AraErrorState` | — | error layar penuh + tombol "Coba lagi" | ❌ RENCANA (wiring V3) |
| `AraStatusBadge` | — | badge Lunas/Belum Lunas/Bawaan/Kategori sistem (satu komponen) | ❌ RENCANA |
| `AraStatCard` | — | kartu angka Laporan (label + nominal + Ellipsis) | ❌ RENCANA |
| `HomeDailySummarySlot` | — | slot ringkasan Beranda 2 kolom, tinggi tetap, placeholder "—" | ❌ RENCANA |
| `ScreenFooter` | — | watermark + spacer bawah gabungan (kini diulang di 2 layar) | ❌ RENCANA |

## 8. Profil & ornamen

| Komponen | Lokasi | Keterangan | Status |
|---|---|---|---|
| `UserAvatar` | `profile/ProfileAvatarHelper.kt:115` | foto galeri (decode dari file internal) atau 8 preset avatar | ✅ (ukuran huruf inisial `fontSize` absolut ⚠) |
| `ProfileAvatarHelper` | `profile/ProfileAvatarHelper.kt:50` | 8 preset (Sakura Girl, Hijab Chic, Anabul Paw, Mahasiswi Pintar, Sweet Heart, Boba Lover, Ceria Selalu, Sparkle Magic) | ✅ warna harus pindah ke token ⚠ |
| `EditProfileDialog` | `profile/EditProfileDialog.kt:70` | Photo Picker, pratinjau 88dp, grid avatar 4 kolom | ⚠ nama kosong diam-diam kembali ke nama lama; tidak memakai `araTextFieldColors()` |
| `SakuraBackground` | `C/SakuraBackground.kt:40` | 18 kelopak Canvas + gradien vertikal tipis (parallax `scrollYOffset` — parameter belum dipakai di AraNavGraph) | ✅ dekoratif |
| `FloralDecoration` | `C/FloralDecoration.kt:26` | bunga sakura 5 kelopak + putik (Canvas) | ✅ dekoratif |
| `HansaraWatermark` | `C/HansaraWatermark.kt:24` | "✨ hansara 🌸", disembunyikan dari pembaca layar | ✅ |

## 9. Contoh kode untuk komponen baru/berubah

Contoh potongan Compose untuk komponen RENCANA ada di `patterns/status.md` dan
akan dilengkapi pada tahap implementasi. **Semua contoh ditandai belum diuji.**
Ketentuan:
- `HomeDailySummarySlot`: `Row` 2 sel `weight(1f)`, `heightIn(min = 56.dp)`,
  nilai kosong → teks "—" (`textMuted`), tidak pernah `if (kosong) hilangkan`.
- `AraStatusBadge`: `Surface(shape = AraShape.chip)` + `Icon(14.dp) + Text(labelSmall)`,
  warna dari pasangan `safe/warning/dangerContainer`.
- `AraStatCard`: `Surface(shape = AraShape.card, color = surfaceElevated)` +
  judul `labelSmall` + nominal `titleSmall` dengan `maxLines = 1` + Ellipsis.
- `ScreenFooter`: `Column { HansaraWatermark(); Spacer(72.dp) }` menggantikan blok
  watermark + spacer yang kini diulang di `ReportScreen` & `SplitBillScreen`.
- `parseCategoryColor()`: satu fungsi di `components/` menggantikan 8 duplikat
  `runCatching { Color(Color.parseColor(hex)) }.getOrDefault(PrimarySakuraPink)`.
