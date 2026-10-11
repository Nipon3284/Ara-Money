# Ara Money — Design System (Sakura Refine)

Design system produk untuk **Ara Money**: aplikasi Android (Kotlin + Jetpack Compose)
pencatat uang saku mahasiswi — Beranda, Laporan, Utang/Piutang, Pengaturan,
Kelola Kategori, plus sheet & dialog transaksi.

Arah visual: **Sakura Refine** — identitas sakura dipertahankan, penggunaan token
dirapikan. Mulai implementasi dari **Beranda** (lihat `decisions.md`).

---

## Sumber yang diverifikasi (dibaca langsung, bukan rekaan)

| Berkas kode | Dipakai untuk |
|---|---|
| `app/src/main/java/com/aramoney/app/presentation/theme/Color.kt` | palet warna light/dark, gradien, shadow, palet status |
| `.../presentation/theme/Theme.kt` | `ColorScheme` Material + token semantik `AraColors` |
| `.../presentation/theme/Type.kt` | Poppins + Nunito, skala tipografi |
| `.../presentation/theme/Shape.kt` | `AraShapes`, `AraSpacing`, `AraShape`, `softShadow()` |
| `.../presentation/components/*.kt` (16 berkas) | inventaris komponen nyata |
| `.../presentation/{home,report,splitbill,settings,category,onboarding,addtransaction,profile}/*.kt` | struktur layar, salinan teks, state |
| `app/src/main/res/values/strings.xml` | teks yang sudah bersumber resource |

Tidak ada token, komponen, atau perilaku yang ditulis di sini tanpa ada padanannya
di kode. Komponen yang **belum ada** ditandai eksplisit sebagai **RENCANA**.

---

## Isi folder

```
design-systems/ara-money/
├── GUIDELINES.md                  aturan pakai singkat (marker folder)
├── README.md                 berkas ini
├── decisions.md              keputusan terkunci + batas scope
├── tokens/
│   └── colors_and_type.css   token warna/tipografi/bentuk/spacing/elevasi (light + dark)
├── components.md             inventaris ~30 komponen: varian, tinggi minimum, status a11y
├── patterns/
│   └── status.md             loading / empty / success / error / konfirmasi
└── rules/
    ├── tokens.md             skala + daftar nilai terlarang
    └── a11y.md               aksesibilitas + daftar pelanggaran saat ini
```

Wireframe ada di `../../mockups/` (matriks kondainya: `../../mockups/matrix.md`).

---

## Cara memakai berkas ini

1. **Sebelum membuat/mengubah UI**: baca `rules/tokens.md` (nilai boleh) dan
   `rules/a11y.md` (target sentuh, deskripsi, fokus/terpilih).
2. **Saat memilih pola keadaan**: baca `patterns/status.md`.
3. **Saat memakai/membuat komponen**: baca `components.md` — jangan membuat komponen
   baru yang sudah punya padanan.
4. **Saat meninjau mockup HTML**: mockup di `mockups/` memakai token yang sama
   (`../../tokens/colors_and_type.css` + `../../_shared.css`), frame 320dp & 411dp,
   dapat diuji pada font scale 100% dan 200%.

## Catatan jujur tentang mockup
- Mockup HTML adalah **wireframe/spec visual**, **bukan** render Compose asli.
- Data pada mockup adalah **ilustrasi** memakai salinan & contoh yang sudah ada di
  aplikasi (mis. "Nabila", "boba taro", "Rp35.000", "Kiriman Ortu"), bukan data pengguna.
- Font Poppins/Nunito tidak tersedia di browser; mockup memakai fallback web-safe
  (tercatat di `tokens/colors_and_type.css`).
