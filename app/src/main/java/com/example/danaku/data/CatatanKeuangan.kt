package com.example.danaku.data

/**
 * Data class yang merepresentasikan entitas catatan keuangan dengan 4 kolom utama.
 * 
 * @property id Nomor identifikasi unik.
 * @property tanggal Tanggal transaksi (Kolom 1).
 * @property kategori Kategori transaksi misal Pemasukan/Pengeluaran (Kolom 2).
 * @property judul Keterangan atau judul transaksi (Kolom 3).
 * @property nominal Jumlah uang / nominal transaksi (Kolom 4).
 */
data class CatatanKeuangan(
    val id: Int,
    val tanggal: String,
    val kategori: String,
    val judul: String,
    val nominal: String
)
