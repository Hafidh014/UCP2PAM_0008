# Penjelasan Project TernakKU

Dokumen ini menjelaskan fungsi, class, dan alur utama aplikasi TernakKU.

## 1. Titik awal aplikasi

- `MainActivity.onCreate()` menjalankan Compose, menerapkan `TernakkuTheme`, lalu menampilkan `TernakKuNavHost`.
- `TernakKuApplication.onCreate()` menginisialisasi `ServiceLocator` ketika aplikasi dibuat.
- `ServiceLocator.initialize()` membuat `TokenStorage`, `ApiClient`, API Retrofit, serta repository yang dipakai oleh ViewModel.

## 2. Navigasi

- `Routes` menyimpan nama route aplikasi agar navigasi tidak menggunakan string berulang.
- `Routes.detail(id)` membuat route detail berdasarkan ID hewan.
- `Routes.form(editId)` membuat route form tambah atau edit.
- `TernakKuNavHost()` mengatur seluruh `NavHost`, route login, register, splash, dashboard, daftar hewan, detail, form, dan profile.
- `BottomBar()` menampilkan navigasi bawah untuk Dashboard, Hewan, dan Profil.

## 3. Koneksi API dan penyimpanan sesi

- `ApiClient` membuat Retrofit dan OkHttp untuk komunikasi dengan backend.
- `AuthApi.login()` mengirim email dan password ke endpoint login.
- `AuthApi.register()` mengirim data pendaftaran ke endpoint register.
- `HewanApi.getAll()` mengambil seluruh data hewan.
- `HewanApi.getById(id)` mengambil satu hewan berdasarkan ID.
- `HewanApi.create(request)` menambahkan data hewan.
- `HewanApi.update(id, request)` memperbarui data hewan.
- `HewanApi.delete(id)` menghapus data hewan.
- `AuthInterceptor.intercept()` menambahkan header JWT `Authorization` pada request yang membutuhkan login.
- `TokenStorage.getToken()` mengambil token dari SharedPreferences.
- `TokenStorage.saveToken()` menyimpan token setelah login.
- `TokenStorage.clearToken()` menghapus token saat logout.
- `TokenStorage.hasSession()` mengecek apakah token sesi masih tersedia.

## 4. Model dan hasil API

- `LoginRequest`, `RegisterRequest`, dan `HewanRequest` adalah objek request yang dikirim ke backend.
- `LoginResponse`, `RegisterResponse`, `HewanResponse`, dan `HewanListResponse` menampung response dari backend.
- `Hewan` merepresentasikan satu data ternak pada aplikasi.
- `MessageResponse` menampung pesan response seperti hasil penghapusan.
- `ApiResult` membagi hasil proses menjadi `Loading`, `Success`, atau `Error` sehingga UI dapat menampilkan kondisi yang sesuai.

## 5. Repository

- `AuthRepository.login()` memanggil API login, menyimpan token jika berhasil, dan mengubah exception menjadi pesan error.
- `AuthRepository.register()` memanggil endpoint pendaftaran dan mengembalikan hasilnya.
- `AuthRepository.logout()` menghapus token lokal.
- `AuthRepository.hasSession()` mengecek sesi login.
- `HewanRepository.getAll()` mengambil daftar hewan.
- `HewanRepository.getById(id)` mengambil detail hewan.
- `HewanRepository.create(request)` menjalankan proses tambah.
- `HewanRepository.update(id, request)` menjalankan proses edit.
- `HewanRepository.delete(id)` menjalankan proses hapus.

## 6. ViewModel dan state

### AuthViewModel

- `updateEmail()` memperbarui input email.
- `updatePassword()` memperbarui input password.
- `login()` memvalidasi input, menjalankan login coroutine, lalu mengubah state UI.
- `logout()` menghapus sesi login.

### RegisterViewModel

- `updateUsername()`, `updateEmail()`, dan `updatePassword()` memperbarui input register.
- `register()` memvalidasi field, mengirim data pendaftaran, lalu mengaktifkan pesan pendaftaran berhasil.

### SplashViewModel dan SessionViewModel

- `SplashViewModel.checkSession()` menentukan apakah pengguna diarahkan ke Dashboard atau Login.
- `SessionViewModel.checkSession()` mengecek status sesi saat aplikasi berjalan.
- `clearUnauthorized()` menghapus status unauthorized setelah ditangani.

### HewanListViewModel

- `loadHewan()` mengambil daftar hewan dari server.
- `updateQuery()` menyimpan kata kunci pencarian.
- Data yang tampil difilter berdasarkan nama, jenis, atau status.

### HewanFormViewModel

- `loadForEdit()` mengambil data lama ketika form dibuka dalam mode edit.
- `updateNama()`, `updateJenis()`, `updateTanggalLahir()`, `updateHarga()`, dan `updateStatus()` memperbarui input form.
- `save()` memvalidasi form lalu memilih proses create atau update berdasarkan `editId`.
- `toFormState()` mengubah model `Hewan` menjadi state yang dapat ditampilkan pada form.

### HewanDetailViewModel

- `loadDetail()` mengambil data detail berdasarkan ID.
- `delete()` menghapus data setelah pengguna mengonfirmasi dialog.

### DashboardViewModel

- `load()` mengambil daftar hewan dan menghitung total hewan untuk KPI dashboard.

## 7. Screen Compose

- `SplashScreen()` menampilkan layar pembuka dan menjalankan pemeriksaan sesi.
- `LoginScreen()` menampilkan form login, error, loading, dan tombol menuju register.
- `RegisterScreen()` menampilkan form pendaftaran dan pesan sukses setelah akun dibuat.
- `DashboardScreen()` menampilkan ringkasan total hewan dari server.
- `HewanListScreen()` menampilkan daftar, search, loading, error, empty state, dan FAB tambah hewan.
- `HewanDetailScreen()` menampilkan detail ternak serta tombol Edit dan Hapus.
- `HewanFormScreen()` dipakai untuk tambah maupun edit data ternak, termasuk date picker.
- `ProfileScreen()` menampilkan informasi sesi dan dialog konfirmasi logout.

## 8. Komponen UI reusable

- `AppButton()` membuat tombol standar dengan tinggi, radius, dan indikator loading yang konsisten.
- `AppTextField()` membuat input teks reusable, termasuk mode password dan tombol tampil/sembunyikan password.
- `BrandHeader()` membuat header branding TernakKU.
- `KpiCard()` menampilkan label dan nilai ringkasan dashboard.
- `StatusBadge()` menampilkan status hewan dengan warna berbeda.
- `ConfirmDialog()` menampilkan dialog konfirmasi untuk aksi penting seperti hapus dan logout.
- `LoadingView()` menampilkan indikator loading.
- `EmptyView()` menampilkan kondisi ketika data belum tersedia.
- `ErrorView()` dan `ErrorBanner()` menampilkan informasi kesalahan.
- `formatRupiah()` memformat angka menjadi mata uang Rupiah.
- `formatTanggal()` mengubah format tanggal API agar lebih mudah dibaca.
- `formatUmurTernak()` menghitung umur ternak berdasarkan tanggal lahir.

## 9. Tema dan resource

- `TernakkuTheme()` menerapkan tema warna dan typography Material 3.
- `ternakkuColorScheme()` mengambil warna aplikasi dari resource XML.
- `ternakkuTypography()` mengatur hierarki ukuran teks.
- `strings.xml` menyimpan semua teks UI.
- `colors.xml` menyimpan warna aplikasi.
- `dimens.xml` menyimpan padding, jarak, radius, ukuran komponen, dan ukuran teks.

## 10. Alur CRUD

1. Pengguna membuka menu Hewan.
2. `HewanListViewModel.loadHewan()` mengambil data melalui repository dan API.
3. Tombol tambah membuka `HewanFormScreen` tanpa `editId`.
4. `save()` memanggil `repository.create()`.
5. Menekan kartu hewan membuka `HewanDetailScreen`.
6. Tombol Edit membuka form dengan `editId`, lalu `save()` memanggil `repository.update()`.
7. Tombol Hapus menampilkan `ConfirmDialog`; setelah dikonfirmasi, `delete()` memanggil `repository.delete()`.
8. Setelah berhasil, aplikasi kembali ke daftar dan data dapat dimuat ulang.

## 11. Pola arsitektur

Aplikasi menggunakan pola sederhana **UI - ViewModel - Repository - API**:

`Screen -> ViewModel -> Repository -> Retrofit API -> Backend`

ViewModel menyimpan state agar UI tetap reaktif, Repository memisahkan logika akses data, dan Screen hanya bertugas menampilkan UI serta menerima interaksi pengguna.
