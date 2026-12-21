package com.nusantarastream

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*

/**
 * Kerangka provider NusantaraStream.
 *
 * Catatan:
 * - mainUrl saat ini menunjuk ke alamat yang diminta sebagai bahan pembelajaran.
 * - Selector HTML belum diisi karena struktur DOM perlu diperiksa dan diuji terlebih dahulu.
 * - Tidak ada ekstraksi stream/video dalam starter ini.
 */
class NusantaraStreamProvider : MainAPI() {
    override var mainUrl = "https://otakudesu.show"
    override var name = "NusantaraStream"
    override val lang = "id"
    override val hasMainPage = false
    override val hasQuickSearch = false
    override val supportedTypes = setOf(TvType.Anime)

    /**
     * TODO pembelajaran:
     * 1. Periksa form pencarian dan struktur hasil dari sumber yang boleh digunakan.
     * 2. Tentukan selector CSS untuk judul, tautan, dan poster.
     * 3. Ubah setiap elemen menjadi newAnimeSearchResponse(...).
     *
     * Saat ini sengaja mengembalikan daftar kosong agar tidak mengarang selector.
     */
    override suspend fun search(query: String): List<SearchResponse> {
        return emptyList()
    }

    /**
     * Detail anime belum diimplementasikan.
     * Tambahkan parsing sinopsis, metadata, dan episode setelah selector diverifikasi.
     */
    override suspend fun load(url: String): LoadResponse {
        throw ErrorLoadingException(
            "Provider NusantaraStream masih berupa starter. Parser detail belum diaktifkan."
        )
    }

    /**
     * Pemutar tidak disertakan dalam starter ini.
     */
    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean {
        return false
    }
}
