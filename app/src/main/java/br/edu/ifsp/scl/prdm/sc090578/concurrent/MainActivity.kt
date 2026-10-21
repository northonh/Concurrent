package br.edu.ifsp.scl.prdm.sc090578.concurrent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.tooling.preview.Preview
import br.edu.ifsp.scl.prdm.sc090578.concurrent.ui.theme.ConcurrentTheme
import java.lang.Thread.sleep

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ConcurrentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SlowScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun SlowScreen(modifier: Modifier = Modifier) {
    var status by remember { mutableStateOf("Ready") }
    val view = LocalView.current   // a View Android (AndroidComposeView) que hospeda esta tela

    Column(modifier = modifier) {
        Text(status)
        Button(
            onClick = {
                status = "Downloading..."
                Thread {
                    sleep(6_000)
                    view.requestLayout()          // toca numa View fora da UI thread exceção
                    status = "Finished"           // (sozinho, isto NÃO causaria erro)
                }.start()
            }
        ) {
            Text("Download")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SlowScreenPreview() {
    ConcurrentTheme {
        SlowScreen()
    }
}