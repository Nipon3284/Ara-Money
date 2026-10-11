# Aturan Token — spacing, radius, elevasi, larangan

Sumber: `presentation/theme/Shape.kt` (AraSpacing, AraShape, AraShapes, softShadow),
`presentation/theme/Color.kt`, `presentation/theme/Type.kt`.

## Skala yang WAJIB dipakai

### Spacing (`AraSpacing`)
| Token | Nilai | Kapan |
|---|---|---|
| `xxs` | 4dp | jarak ikon–teks dalam satu baris sangat rapat |
| `xs` | 8dp | jarak antar elemen kecil |
| `sm` | 12dp | padding chip, jarak dalam kartu |
| `md` | 16dp | jarak antar kartu, padding internal kartu |
| `screen` | 20dp | **padding horizontal layar** (kiri & kanan) |
| `lg` | 24dp | jarak antar grup besar |
| `xl` | 32px | margin layar kosong/empty state vertikal |

### Radius
| Token | Nilai | Dipakai untuk |
|---|---|---|
| `AraShape.chip` | 12dp | chip, badge, segmen segmented |
| `AraShape.button` | 16dp | tombol, field input |
| `AraShape.card` | 20dp | kartu transaksi, kartu kategori, baris daftar |
| `AraShape.sheet` | 28dp (atas) | ModalBottomSheet |
| `AraShape.dialog` | 28dp | dialog & pemilih tanggal |
| `AraShapes.large/extraLarge` | 28/32dp | hero card (28dp) |

### Elevasi & shadow
| Level | Nilai | Dipakai untuk |
|---|---|---|
| Datar | 0dp | baris `--plain`, surface polos |
| Tipis | 1dp | kartu kecil, item daftar |
| Standar | 3dp | kartu standar (`AraCard`, `TransactionListItem` saat ini 3dp) |
| Terangkat | 6dp | chip terpilih, tombol primer |
| Hero | 12dp | hero card, FAB |

Shadow berwarna (`softShadow`) **hanya** untuk hero card, FAB, dan chip terpilih.
Semua shadow lain memakai netral.

## Nilai yang DILARANG (ditemukan saat audit)
| Nilai | Lokasi saat ini | Ganti |
|---|---|---|
| spacing 6dp / 10dp / 14dp / 18dp / 24dp | `ReportScreen`, `SplitBillScreen`, `SettingsScreen`, `CategoryChip` | skala 8/12/16/20/24 |
| spacing 2dp / 3dp / 5dp / 1.5dp / 0.5dp | banyak tempat (spacer, border) | 4dp / border 1dp |
| radius 10dp / 14dp / 18dp / 26dp | tombol lokal, badge, bottom bar | 12/16/20/28 |
| `Color(0xFF…)` di layar | `ReportScreen:825`, `ManageCategoriesScreen:534`, `AraBottomBar:70,76,145`, `ProfileAvatarHelper` (16 warna preset), `ManageCategoriesScreen:372-375` (8 swatch) | token `Color.kt` / `AraTheme.colors` |
| `fontSize = …sp` absolut | `ProfileAvatarHelper:179` avatar inisial | `MaterialTheme.typography` |
| shadow pink > 3 tempat | `softShadow` pada banyak kartu | terbatas hero/FAB/chip terpilih |
| tinggi tetap pada konten teks | – | `heightIn(min=…)` + tumbuh |

## Tipografi
- Hanya `MaterialTheme.typography.*` (skala ada di `tokens/colors_and_type.css`).
- Minimum 12sp (`labelSmall`, `bodySmall`).
- Judul layar: `headlineMedium` Bold. Judul seksi: `titleMedium` Bold.
- Nominal uang: `titleSmall`/`displayMedium` + `fontVariant` tabular (Compose:
  `TextStyle(featureSettings = "tnum")` bila tersedia) + `maxLines = 1` + Ellipsis.

## Gradien
`HeroGradientStart #E27399 → HeroGradientEnd #A566B0`. Hanya di:
1. Hero card Beranda (`SafeToSpendHeroCard`)
2. `CuteFAB`
3. Hero ringkasan Utang/Piutang (`DebtSummaryHeroCard`)
