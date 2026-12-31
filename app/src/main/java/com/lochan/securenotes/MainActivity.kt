package com.lochan.securenotes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lochan.securenotes.parser.parse

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(Modifier.fillMaxSize()) {
                    var text by remember { mutableStateOf("") }
                    Column(Modifier.safeDrawingPadding().padding(16.dp)) {
                        TextField(value = text, onValueChange = { text = it })
                        parse(text).forEach { Text("${it.type}: ${it.value}") }
                    }
                }
            }
        }
    }
}

