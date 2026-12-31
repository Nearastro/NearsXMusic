# NearsXMusic (fork tampilan dari Rustify)

Yang diubah:
- **Default: Doff Black Glossy Glass** — background `#0A0A0C`, card `#17171B`, surface semi-transparan + border glossy tipis, sudut lebih bulat (22–32dp), bottom nav glass.
- **Tema bisa ganti** di Settings > Appearance: NearsX Doff Black, Glass Emerald, Midnight Glass, Violet Glass, Rose Glass, Amber Glass (+ tema bawaan lama tetap ada). Pilihan kesimpan otomatis.
- **Atas: NearsXMusic** — pill glass dengan shimmer glossy animated jalan terus di Home + layar lirik fullscreen. Nama app Android/Wear/desktop juga jadi NearsXMusic.
- **Lirik ala Spotify asli** — rata kiri, ExtraBold gede (23sp / 34sp fullscreen), baris aktif putih terang, baris lain redup bertingkat sesuai jarak, transisi warna + scale halus, kartu lirik glass. Tap baris tetap seek, terjemahan/romanisasi/share tetap jalan.
- **Download** — fitur download bawaan Rustify tetap utuh (menu Downloads di Home).

## Build APK (di PC/laptop lu)
Butuh JDK 21 + Android SDK (sandbox Muse nggak punya Java/Android SDK, jadi APK belum di-build di sini — source-nya yang udah jadi & bisa didownload).

```bash
./gradlew :app:assembleRelease   # atau assembleDebug buat coba cepat
# APK keluar di app/build/outputs/apk/
```

Desktop:
```bash
./gradlew :desktopApp:run
```

File kunci: `ui/components/NearsXBrand.kt` (judul glossy + glass), `ui/theme/ColourTheme.kt` + `Look.kt` (tema/default), `ui/theme/Theme.kt` (glass surface), `ui/screens/TrackLyrics.kt` (lirik), `ui/screens/HomeScreen.kt` (header).
