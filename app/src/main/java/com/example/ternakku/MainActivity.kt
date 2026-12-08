package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ternakku.app.navigation.TernakKuNavHost
import com.example.ternakku.ui.theme.TernakkuTheme

class MainActivity : ComponentActivity() {
    /** Menjalankan fungsi onCreate untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TernakkuTheme {
                TernakKuNavHost()
            }
        }
    }
}

