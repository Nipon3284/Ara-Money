---
name: ara-money
description: Design system produk Ara Money (aplikasi Android Kotlin + Jetpack Compose untuk pengelolaan uang saku mahasiswi). Pakai saat membuat atau meninjau mockup, komponen Compose, wireframe, atau spesifikasi visual agar konsisten dengan tema "Sakura Refine" yang sudah ada di kode.
---

# Ara Money — Design System (Sakura Refine)

## Menerapkan aturan ini kapan pun
Anda membuat/mengubah mockup Desain, wireframe, spesifikasi komponen Compose,
atau meninjau UI Ara Money. Acuan wajib: token di `tokens/colors_and_type.css`
dan inventaris di `components.md`.

## Prinsip inti
1. **Identitas sakura dipertahankan, disiplin dinaikkan.** Gradien hanya boleh di
   tiga tempat: hero card Beranda, `CuteFAB`, hero ringkasan Utang/Piutang.
   Semua permukaan lain datar dari token.
2. **Token adalah satu-satunya sumber nilai.** Tidak ada `Color(0xFF…)`, spacing
   di luar skala, radius di luar skala, atau `fontSize` absolut di layar.
3. **Satu komponen, satu tempat.** Tombol dialog, banner, empty state, badge
   status, dan snackbar hanya dari komponen bersama — tidak ditulis ulang per layar.
4. **Target sentuh minimum 48dp** untuk setiap kontrol interaktif.
5. **Teks tidak pernah hilang tanpa jejak.** Semua teks panjang memakai
   `maxLines` + `overflow = Ellipsis` atau wrap; tinggi memakai **minimum**, bukan tetap.
6. **State jujur.** Loading, kosong, berisi, dan error adalah bagian dari desain.
   Kondisi yang belum didukung aplikasi diberi label RENCANA, bukan diklaim berfungsi.

## Peta isi folder
- `tokens/colors_and_type.css` — token warna/tipografi/bentuk/spacing (dari kode).
- `components.md` — inventaris komponen nyata + status + perbaikan.
- `patterns/status.md` — pola loading/empty/success/error/konfirmasi.
- `rules/tokens.md` — skala & daftar nilai terlarang.
- `rules/a11y.md` — aksesibilitas & daftar pelanggaran saat ini.
- `decisions.md` — keputusan terkunci & batas scope.
- `README.md` — indeks + daftar berkas kode yang sudah diverifikasi.

## Warna cepat
| Peran | Light | Dark |
|---|---|---|
| Aksen dekoratif | `PrimarySakuraPink #F48FB1` | sama |
| Aksi (tombol isi) | `PrimaryAction #C2185B`, teks putih | sama |
| Bahaya | `DangerAction #C62828` | sama |
| Teks kuat / berry | `DeepBerryDark #4A154B` / `DeepBerry #6A1B9A` | `TextPrimaryDark #F8E9F0` |
| Kartu / elevated | `SurfaceCard #FFF0F5` / `#FFFFFF` | `SurfaceCardDark #432849` / `#4F3057` |
| Latar | `BackgroundCream #FFF9FB` | `BackgroundDark #2A1B2E` |
| Masuk / keluar | `IncomeGreen #2E7D32` / `DeepBerryDark` | `#81C784` / `PrimarySakuraPink` |
| Status | pasangan `StatusSafe/Warning/Danger Bg+Text` | varian gelap |

Detail lengkap + peran semantik (`AraTheme.colors.*`) ada di `tokens/colors_and_type.css`.

## Aturan pemakaian Compose (ringkas)
- Warna: selalu `AraTheme.colors.*` (atau `MaterialTheme.colorScheme`). Warna palet
  mentah hanya untuk gradien hero/FAB dan ornamen dekoratif.
- Spacing: `AraSpacing` (`4/8/12/16/20/24/32`), `AraSpacing.screen` = 20dp untuk padding layar.
- Bentuk: `AraShape.chip/button/card/sheet/dialog`.
- Elevasi: 1dp kartu tipis, 3dp kartu standar, 6dp kartu terangkat, 12dp hero.
  Shadow berwarna pink hanya lewat `softShadow()` pada hero & FAB.
- Tipografi: hanya `MaterialTheme.typography.*`. Minimum 12sp.
- Tombol: `AraPrimaryButton` (52dp), `AraSecondaryButton`/`AraDangerButton` (48dp).
- Dialog: `AraConfirmDialog`. Banner: `AraInlineBanner` (+ `AraSuccessBanner` rencana).
- Empty: `AraEmptyState`. Error layar penuh: `AraErrorState` (rencana).
- Snackbar: `AraSnackbarController` lewat `LocalAraSnackbar`.

## Yang dilarang di artefak dan implementasi
- `Color(0xFF…)` di file layar (kecuali token tema).
- Spacing `6/10/14/18/24dp`, radius `16/18/26dp`, tombol < 48dp.
- `fontSize = …sp` absolut (mis. ukuran huruf avatar inisial).
- Mengarang komponen yang belum ada; menandai komponen rencana sebagai tersedia.
- Memindahkan string UI ke `strings.xml` tanpa menyebutkan dampaknya (pekerjaan terpisah).
