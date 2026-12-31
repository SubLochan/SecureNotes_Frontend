package com.lochan.securenotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.lochan.securenotes.masking.MaskTransformation
import com.lochan.securenotes.parser.parse

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    var text by remember { mutableStateOf("") }
                    var hidden by remember { mutableStateOf(true) }

                    Column(Modifier.safeDrawingPadding().padding(16.dp)) {
                        TextField(
                            value = text,
                            onValueChange = { text = it },
                            visualTransformation =
                                if (hidden) MaskTransformation()
                                else VisualTransformation.None
                        )
                        Button(onClick = { hidden = !hidden }) {
                            Text(if (hidden) "Show" else "Hide")
                        }
                    }
                }
            }

        }
    }
}

