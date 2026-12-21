package com.example.danaku.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.danaku.data.CatatanKeuangan
import com.example.danaku.ui.theme.DanakuTheme

@Composable
fun CatatanKeuanganScreen(viewModel: CatatanKeuanganViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    CatatanKeuanganContent(state = state, onEvent = viewModel::onEvent)
}

@Composable
fun CatatanKeuanganContent(
    state: CatatanKeuanganUiState,
    onEvent: (CatatanKeuanganEvent) -> Unit
) {
    when (state.currentScreen) {
        CatatanScreenRoute.HOME -> HomeScreen(state = state, onEvent = onEvent)
        CatatanScreenRoute.TAMBAH -> TambahScreen(state = state, onEvent = onEvent)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    state: CatatanKeuanganUiState,
    onEvent: (CatatanKeuanganEvent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Danaku - Catatan Keuangan") }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onEvent(CatatanKeuanganEvent.PindahScreen(CatatanScreenRoute.TAMBAH)) }
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Transaksi")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Daftar Transaksi (4 Kolom Data)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            
            state.pesan?.let { pesan ->
                Text(
                    text = pesan,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium
                )
            }
            
            DaftarCatatanKeuangan(state = state, onEvent = onEvent)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TambahScreen(
    state: CatatanKeuanganUiState,
    onEvent: (CatatanKeuanganEvent) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Transaksi Baru") },
                navigationIcon = {
                    IconButton(
                        onClick = { onEvent(CatatanKeuanganEvent.PindahScreen(CatatanScreenRoute.HOME)) }
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Kolom 1: Tanggal
            OutlinedTextField(
                value = state.tanggalInput,
                onValueChange = { onEvent(CatatanKeuanganEvent.TanggalBerubah(it)) },
                label = { Text("Tanggal (e.g. 10 Jun 2025)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Kolom 2: Kategori
            OutlinedTextField(
                value = state.kategoriInput,
                onValueChange = { onEvent(CatatanKeuanganEvent.KategoriBerubah(it)) },
                label = { Text("Kategori (e.g. Pemasukan / Pengeluaran)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Kolom 3: Judul / Keterangan
            OutlinedTextField(
                value = state.judulInput,
                onValueChange = { onEvent(CatatanKeuanganEvent.JudulBerubah(it)) },
                label = { Text("Keterangan / Judul") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            // Kolom 4: Nominal
            OutlinedTextField(
                value = state.nominalInput,
                onValueChange = { onEvent(CatatanKeuanganEvent.NominalBerubah(it)) },
                label = { Text("Nominal (e.g. Rp 150.000)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            
            Button(
                onClick = { onEvent(CatatanKeuanganEvent.Simpan) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Simpan Transaksi")
            }
            
            state.pesan?.let { pesan ->
                val gagal = pesan.contains("tidak boleh", ignoreCase = true)
                if (gagal) {
                    Text(
                        text = pesan,
                        color = MaterialTheme.colorScheme.error,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun DaftarCatatanKeuangan(
    state: CatatanKeuanganUiState,
    onEvent: (CatatanKeuanganEvent) -> Unit
) {
    when {
        state.sedangMemuat -> CircularProgressIndicator()
        state.daftar.isEmpty() -> Text("Belum ada catatan keuangan.")
        else -> state.daftar.forEach { item ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .padding(12.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(item.tanggal, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                            Text(item.kategori, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                        }
                        Text(item.judul, fontWeight = FontWeight.SemiBold, style = MaterialTheme.typography.titleMedium)
                        Text(item.nominal, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    TextButton(onClick = { onEvent(CatatanKeuanganEvent.Hapus(item.id)) }) {
                        Text("Hapus")
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Home Screen Preview")
@Composable
private fun HomeScreenPreview() {
    DanakuTheme {
        HomeScreen(
            state = CatatanKeuanganUiState(
                sedangMemuat = false,
                daftar = listOf(
                    CatatanKeuangan(id = 1, tanggal = "01 Jun 2025", kategori = "Pemasukan", judul = "Gaji Bulanan", nominal = "Rp 5.000.000"),
                    CatatanKeuangan(id = 2, tanggal = "03 Jun 2025", kategori = "Pengeluaran", judul = "Belanja", nominal = "Rp 1.200.000")
                )
            ),
            onEvent = {}
        )
    }
}

@Preview(showBackground = true, name = "Tambah Screen Preview")
@Composable
private fun TambahScreenPreview() {
    DanakuTheme {
        TambahScreen(
            state = CatatanKeuanganUiState(
                sedangMemuat = false,
                currentScreen = CatatanScreenRoute.TAMBAH
            ),
            onEvent = {}
        )
    }
}
