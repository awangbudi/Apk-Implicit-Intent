package com.example.implicit

import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import com.example.implicit.ui.theme.ImplicitTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImplicitTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ImplicitIntentDemo()
                }
            }
        }
    }
}

@Composable
fun ImplicitIntentDemo() {
    val context = LocalContext.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Implicit Intent",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        val buttonModifier = Modifier.width(250.dp)

        // Tombol untuk membuka website
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, "https://www.google.com".toUri())
            context.startActivity(intent)
        }, modifier = buttonModifier) {
            Text("Buka Website")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol untuk melakukan panggilan telepon
        Button(onClick = {
            val intent = Intent(Intent.ACTION_DIAL, "tel:123456789".toUri())
            context.startActivity(intent)
        }, modifier = buttonModifier) {
            Text("Telepon")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol untuk membuka peta
        Button(onClick = {
            val intent = Intent(Intent.ACTION_VIEW, "geo:0,0?q=Universitas Gadjah Mada".toUri())
            context.startActivity(intent)
        }, modifier = buttonModifier) {
            Text("Buka Peta")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Tombol untuk membuka kamera
        Button(onClick = {
            val intent = Intent(MediaStore.INTENT_ACTION_STILL_IMAGE_CAMERA)
            context.startActivity(intent)
        }, modifier = buttonModifier) {
            Text("Buka Kamera")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ImplicitTheme {
        ImplicitIntentDemo()
    }
}
