# UI Improvement Log

## Audit awal

- Skala dimensi belum mencakup ikon, FAB, touch target, radius tombol/dialog, dan elevation.
- Splash, login, dan register masih minimal secara visual.
- Search daftar hewan masih berupa field standar tanpa clear action atau empty state khusus.
- Kartu hewan belum memiliki hierarchy informasi dan avatar/icon ternak.
- Detail hewan masih berupa teks linear tanpa grouping informasi.
- Form tambah/edit belum memiliki grouping visual dan tipe input khusus.
- KPI dashboard masih sederhana.
- Profile belum memakai kartu sesi dan avatar inisial.
- BottomBar belum memiliki transisi layar.
- Preview reusable component belum tersedia.

## Keputusan perbaikan

1. Menambah design token dimensi untuk spacing, radius, ikon, touch target, FAB, dan elevation.
2. Memperjelas typography Material 3 melalui resource dimensi.
3. Menambah resource string untuk content description dan aksi UI.
4. Memperkuat komponen status, KPI, header, dan tombol tanpa mengubah logika bisnis.
5. Backend, DTO, endpoint, dan database tidak diubah.

## Status

- Audit selesai.
- Perbaikan fondasi resource sedang dikerjakan.
- Commit dan push ditunda sesuai instruksi pengguna.
