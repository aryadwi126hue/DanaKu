package com.example.danaku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.danaku.ui.CatatanKeuanganScreen
import com.example.danaku.ui.theme.DanakuTheme

/**
 * MainActivity adalah titik masuk (entry point) utama aplikasi Danaku.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DanakuTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    CatatanKeuanganScreen()
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun MainActivityPreview() {
    DanakuTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            CatatanKeuanganScreen()
        }
    }
}
