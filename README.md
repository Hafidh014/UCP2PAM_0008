# TernakKU

Aplikasi Android Kotlin dan Jetpack Compose untuk manajemen katalog hewan ternak.

## Menjalankan aplikasi

1. Jalankan backend Express pada port `3000`.
2. Buka project melalui Android Studio.
3. Gunakan emulator Android.
4. Jalankan konfigurasi `app`.
5. Base URL emulator berada di `ApiClient.kt`:

```text
http://10.0.2.2:3000/api/v1/
```

Untuk perangkat fisik, ganti `10.0.2.2` dengan alamat IP komputer yang menjalankan backend.

## Akun testing

Buat akun melalui menu **Daftar**, atau gunakan akun yang sudah tersedia pada backend. Kredensial tidak disimpan di repository.

## Fitur

- Register dan login JWT
- Penyimpanan token SharedPreferences
- Daftar dan pencarian hewan
- Detail hewan
- Tambah, edit, dan hapus hewan
- Dashboard total hewan dari API
- Logout

## Build

```bash
./gradlew assembleDebug
```

API backend harus berjalan terpisah. Project Android tidak mengubah backend.
