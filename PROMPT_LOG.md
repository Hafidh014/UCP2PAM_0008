# Prompt Log TernakKU

## Ringkasan

Project ini dibuat sebagai aplikasi mobile TernakKU menggunakan Kotlin, Jetpack Compose, Material 3, MVVM, Navigation Compose, Retrofit, OkHttp, Gson, Coroutines, StateFlow, dan ServiceLocator sederhana.

## Keputusan integrasi API

- Base URL emulator: `http://10.0.2.2:3000/api/v1/`
- Endpoint autentikasi: `POST /auth/register` dan `POST /auth/login`
- Endpoint katalog: `GET /hewan/`, `GET /hewan/:id`, `POST /hewan`, `PUT /hewan/:id`, dan `DELETE /hewan/:id`
- Field backend dipertahankan persis, termasuk `tanggal_lahir`.
- JWT dikirim dengan header `Authorization: Bearer <token>`.
- Token disimpan di SharedPreferences.
- HTTP 401 menghapus token lokal.

## Keputusan arsitektur

- `MainActivity` menjadi entry point tipis.
- `ServiceLocator` menyediakan dependency aplikasi.
- Repository mengubah exception jaringan menjadi `ApiResult.Error`.
- ViewModel mengekspos state melalui StateFlow.
- Resource warna, string, dan dimensi digunakan untuk UI.
- Backend tidak dibuat atau diubah.

## Aturan pengerjaan

- Perubahan berarti dipisahkan dalam commit Conventional Commit berbahasa Indonesia.
- Push terakhir dilakukan atas permintaan pengguna. Setelah itu pengerjaan berikutnya hanya commit lokal dan tidak push.
- Validasi build dilakukan dengan `assembleDebug` setelah perubahan fitur.
