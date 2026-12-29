# Split Bill & Patungan — APK Aja

Aplikasi Android offline buatan [APK Aja](https://apkaja.com/apk/split-bill/). Tidak ada transfer uang di dalam aplikasi — angka per orang dipakai untuk bayar tunai atau transfer antar teman. Tanpa iklan, tanpa pelacakan.

## Fitur

- **Patungan tagihan** makan bersama, arisan, bensin, atau kost: masukkan total tagihan dan jumlah orang, aplikasi langsung membagi rata.
- Mendukung **diskon (%)**, **pajak / PB1 (%)**, dan **biaya layanan (%)** dengan urutan hitung yang transparan: diskon dikurangkan dari tagihan, lalu pajak dan layanan dihitung dari subtotal.
- Opsi **pembulatan ke atas ke Rp1.000** supaya tidak ada yang bayar pakai receh, beserta total yang terkumpul.
- Menampilkan **rincian langkah hitung** (subtotal, pajak, layanan, total akhir, per orang) yang bisa disalin.
- Isian tersimpan otomatis; **tanpa iklan, tanpa izin, tanpa internet**.

## Patokan perhitungan

| Bagian | Patokan |
|---|---|
| Subtotal | tagihan − (tagihan × diskon%) |
| Pajak | subtotal × pajak% (contoh PB1 10%) |
| Biaya layanan | subtotal × layanan% (contoh 5%) |
| Total akhir | subtotal + pajak + biaya layanan |
| Per orang | total akhir ÷ jumlah orang (atau dibulatkan ke atas ke Rp1.000) |



## Unduh

APK resmi hanya dirilis lewat **GitHub Releases** repositori ini:

- [Rilis terbaru](../../releases/latest) — `apkaja-splitbill-1.0.0.apk` + `.sha256`
- Halaman informasi & tautan: https://apkaja.com/apk/split-bill/

Verifikasi file setelah diunduh:

```bash
sha256sum apkaja-splitbill-1.0.0.apk
```

Bandingkan dengan isi `apkaja-splitbill-1.0.0.apk.sha256` di halaman rilis.

## Kompatibilitas

| | |
|---|---|
| Paket | `com.apkaja.splitbill` |
| Versi | 1.0.0 (versionCode 1) |
| Android minimal | 7.0 (API 24) |
| Target SDK | 35 (Android 15) |
| Lisensi | MIT |
| Izin | tidak ada |
| Ukuran APK | lihat aset rilis |

## Privasi

Semua isian disimpan lokal memakai `SharedPreferences`. Aplikasi tidak punya izin apa pun (termasuk internet) dan tidak mengirim data ke mana pun.

## Struktur proyek

```
AndroidManifest.xml          manifest
app.json                     metadata build (versionCode/versionName/minSdk/targetSdk)
res/values/strings.xml       nama aplikasi
res/mipmap-*/ic_launcher.png ikon peluncur
src/com/apkaja/splitbill/MainActivity.java
```

Aplikasi ini ditulis dengan **Java 8 murni + Android framework** (tanpa AndroidX, tanpa Gradle) agar mudah diaudit dan APK-nya kecil. UI disusun programatik di `MainActivity.java`.

## Cara build

Prasyarat: JDK 17, Android SDK build-tools 35.0.0 + platform `android-35`. Skrip yang dipakai APK Aja ada di `tools/build_apk.py` (aapt2 → javac → d8 → zipalign → apksigner):

```bash
python build_apk.py path/ke/proyek-ini
# hasil: dist/splitbill-1.0.0.apk + dist/splitbill-1.0.0.apk.sha256
```

APK publik ditandatangani dengan kunci rilis APK Aja (bukan kunci debug). Jika kamu build sendiri, tanda tangan akan berbeda sehingga harus uninstall dulu sebelum memasang build lain.

## English

**Split Bill & Bill Splitting** — offline Android app that splits a bill among people with discount, tax/service percentages, round-up and a step-by-step breakdown. No ads, no permissions, no internet. MIT.

## Lisensi

[MIT](LICENSE) © 2026 APK Aja (apkaja.com)
