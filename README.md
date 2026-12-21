# NusantaraStream — Cloudstream source starter

Ini adalah **starter source project**, bukan file instalasi `.cs3`.
Proyek ini disiapkan untuk dipindahkan ke repository hasil Fork dari
`https://github.com/recloudstream/TestPlugins`.

## Isi paket
- `NusantaraStream/build.gradle.kts` — metadata modul Cloudstream.
- `NusantaraStream/src/main/AndroidManifest.xml` — manifest Android.
- `NusantaraStream/src/main/kotlin/com/nusantarastream/NusantaraStreamPlugin.kt`
  — entry point plugin.
- `NusantaraStream/src/main/kotlin/com/nusantarastream/NusantaraStreamProvider.kt`
  — kerangka provider Kotlin.
- `GITHUB_SETUP.md` — cara memasang file ke repository lewat browser Android.

## Status
- Struktur modul: disiapkan.
- Provider: kerangka awal.
- Parser katalog Otakudesu: belum diaktifkan / belum diverifikasi terhadap HTML situs.
- Pengambilan video: tidak disertakan.
- Build `.cs3`: belum dijalankan; perlu GitHub Actions pada repository hasil Fork.

Jangan menganggap paket ini sudah menjadi ekstensi siap pakai. Sesudah file ditempatkan di
template resmi dan workflow berhasil, barulah hasil build bisa diuji di Cloudstream.

## Catatan penggunaan
Gunakan provider hanya untuk katalog dan media yang penggunaannya diizinkan.
Jangan menghapus atribusi, batas akses, atau proteksi yang diterapkan pemilik sumber.
