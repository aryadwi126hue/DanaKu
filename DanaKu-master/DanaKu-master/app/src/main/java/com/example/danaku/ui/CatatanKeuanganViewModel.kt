package com.example.danaku.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.danaku.data.CatatanKeuanganRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CatatanKeuanganViewModel : ViewModel() {
    private val repository = CatatanKeuanganRepository()

    private val _uiState = MutableStateFlow(CatatanKeuanganUiState())
    val uiState: StateFlow<CatatanKeuanganUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.muatAwal()
            repository.catatan.collect { daftar ->
                _uiState.update {
                    it.copy(daftar = daftar, sedangMemuat = false)
                }
            }
        }
    }

    fun onEvent(event: CatatanKeuanganEvent) {
        when (event) {
            is CatatanKeuanganEvent.TanggalBerubah ->
                _uiState.update { it.copy(tanggalInput = event.nilai, pesan = null) }
            is CatatanKeuanganEvent.KategoriBerubah ->
                _uiState.update { it.copy(kategoriInput = event.nilai, pesan = null) }
            is CatatanKeuanganEvent.JudulBerubah ->
                _uiState.update { it.copy(judulInput = event.nilai, pesan = null) }
            is CatatanKeuanganEvent.NominalBerubah ->
                _uiState.update { it.copy(nominalInput = event.nilai, pesan = null) }
            CatatanKeuanganEvent.Simpan -> simpan()
            is CatatanKeuanganEvent.Hapus -> hapus(event.id)
            is CatatanKeuanganEvent.PindahScreen ->
                _uiState.update { it.copy(currentScreen = event.screen, pesan = null) }
        }
    }

    private fun simpan() {
        val sekarang = _uiState.value
        if (sekarang.judulInput.isBlank() || sekarang.nominalInput.isBlank()) {
            _uiState.update { it.copy(pesan = "Keterangan dan Nominal tidak boleh kosong") }
            return
        }
        val tanggal = sekarang.tanggalInput.ifBlank { "Hari ini" }
        val kategori = sekarang.kategoriInput.ifBlank { "Umum" }
        val judul = sekarang.judulInput.trim()
        val nominal = sekarang.nominalInput.trim()
        
        viewModelScope.launch {
            repository.tambah(tanggal, kategori, judul, nominal)
            _uiState.update {
                it.copy(
                    tanggalInput = "",
                    kategoriInput = "",
                    judulInput = "",
                    nominalInput = "",
                    pesan = "Transaksi berhasil disimpan",
                    currentScreen = CatatanScreenRoute.HOME
                )
            }
        }
    }

    private fun hapus(id: Int) {
        viewModelScope.launch { 
            repository.hapus(id) 
        }
    }
}
