package com.example.danaku.ui

import com.example.danaku.data.CatatanKeuangan

enum class CatatanScreenRoute {
    HOME, TAMBAH
}

/**
 * Data class yang menyimpan seluruh keadaan (State) UI untuk layar Danaku dengan 4 kolom input.
 */
data class CatatanKeuanganUiState(
    val daftar: List<CatatanKeuangan> = emptyList(),
    val tanggalInput: String = "",
    val kategoriInput: String = "",
    val judulInput: String = "",
    val nominalInput: String = "",
    val sedangMemuat: Boolean = true,
    val pesan: String? = null,
    val currentScreen: CatatanScreenRoute = CatatanScreenRoute.HOME
)
