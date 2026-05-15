package com.RizaFahmiMuharram0093.mobpro1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AboutMeFriend()
        }
    }
}

@Composable
fun AboutMeFriend() {
    Text(
        text = "Nama  : Riza Fahmi Muharram\n" +
                "NIM   : 607062400093\n" +
                "Kelas : D3 IF 48-01\n\n" +
                "Mahasiswa D3 Rekayasa Perangkat Lunak\n" +
                "Telkom University"
    )
}

@Preview(showBackground = true)
@Composable
fun PreviewAboutMe() {
    AboutMeFriend()
}