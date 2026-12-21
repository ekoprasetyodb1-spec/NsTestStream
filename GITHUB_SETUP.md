# Cara memasang starter lewat Android

1. Login ke GitHub melalui Chrome.
2. Fork `https://github.com/recloudstream/TestPlugins`.
3. Centang **Include all branches** bila opsi itu muncul.
4. Beri nama repository `NusantaraStream`.
5. Buka repository milikmu, pilih **Add file → Upload files**.
6. Unggah folder `NusantaraStream` dari ZIP ini (ekstrak ZIP terlebih dahulu).
7. Buka **Settings → Actions → General**.
8. Aktifkan **Allow all actions and reusable workflows**.
9. Pada **Workflow permissions**, pilih **Read and write permissions**, lalu Save.
10. Buka tab **Actions**, jalankan workflow bila perlu, dan periksa apakah build sukses.

Dokumentasi template: https://recloudstream.github.io/csdocs/devs/using-plugin-template/

## Penting
Folder `NusantaraStream` harus berada di root repository, sejajar dengan `ExampleProvider`.
Jangan menghapus folder dan file bawaan template.
