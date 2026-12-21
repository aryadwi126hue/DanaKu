package com.example.danaku.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * CatatanKeuanganRepository bertindak sebagai sumber data tunggal (Single Source of Truth) untuk fitur Danaku.
 */
class CatatanKeuanganRepository {
    private val data = mutableListOf<CatatanKeuangan>(
        CatatanKeuangan(id = 1, tanggal = "01 Jun 2025", kategori = "Pemasukan", judul = "Gaji Bulanan", nominal = "Rp 5.000.000"),
        CatatanKeuangan(id = 2, tanggal = "03 Jun 2025", kategori = "Pengeluaran", judul = "Belanja Bulanan", nominal = "Rp 1.200.000"),
        CatatanKeuangan(id = 3, tanggal = "05 Jun 2025", kategori = "Tagihan", judul = "Bayar Listrik & Air", nominal = "Rp 450.000"),
        CatatanKeuangan(id = 4, tanggal = "07 Jun 2025", kategori = "Investasi", judul = "Investasi Reksadana", nominal = "Rp 1.000.000")
    )
    
    private var idBerikutnya = 5

    private val _catatan = MutableStateFlow<List<CatatanKeuangan>>(emptyList())
    val catatan: StateFlow<List<CatatanKeuangan>> = _catatan.asStateFlow()

    suspend fun muatAwal() {
        delay(600)
        _catatan.value = data.toList()
    }

    suspend fun tambah(tanggal: String, kategori: String, judul: String, nominal: String) {
        delay(300)
        data.add(CatatanKeuangan(id = idBerikutnya++, tanggal = tanggal, kategori = kategori, judul = judul, nominal = nominal))
        _catatan.value = data.toList()
    }

    suspend fun hapus(id: Int) {
        delay(200)
        data.removeAll { it.id == id }
        _catatan.value = data.toList()
    }
}
