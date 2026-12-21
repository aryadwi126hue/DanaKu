package com.example.danaku.ui

/**
 * Sealed interface untuk interaksi UI dengan 4 kolom input.
 */
sealed interface CatatanKeuanganEvent {
    data class TanggalBerubah(val nilai: String) : CatatanKeuanganEvent
    data class KategoriBerubah(val nilai: String) : CatatanKeuanganEvent
    data class JudulBerubah(val nilai: String) : CatatanKeuanganEvent
    data class NominalBerubah(val nilai: String) : CatatanKeuanganEvent
    data object Simpan : CatatanKeuanganEvent
    data class Hapus(val id: Int) : CatatanKeuanganEvent
    data class PindahScreen(val screen: CatatanScreenRoute) : CatatanKeuanganEvent
}
