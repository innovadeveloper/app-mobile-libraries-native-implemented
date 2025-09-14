package com.innova.app_mobile_libraries_2025

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.innova.app_mobile_libraries_2025.ui.theme.Appmobilelibraries2025Theme
import com.innova.simple_native_library.NativeLibraryExecutor

class MainActivity : ComponentActivity() {

    lateinit var nativeLibraryExecutor : NativeLibraryExecutor

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            nativeLibraryExecutor = remember { NativeLibraryExecutor() }

            Appmobilelibraries2025Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ButtonGrid(
                        modifier = Modifier.padding(innerPadding)
                    ){
                        val message = nativeLibraryExecutor.getStringValue()
                        val debitCode = nativeLibraryExecutor.getDebitCode()
                        println("[TAG-NATIVE-INVOKE] message $message , debitCode $debitCode")
                    }
                }
            }
        }
    }
}

@Composable
fun ButtonGrid(modifier: Modifier = Modifier, closure : () -> Unit) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(10) { index ->
                Button(
                    onClick = {
                        closure.invoke()
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black
                    ),
                    shape = RoundedCornerShape(3.dp),   // 👈 Esquinas cuadradas
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(text = "Button ${index + 1}")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ButtonGridPreview() {
    Appmobilelibraries2025Theme {
        ButtonGrid(){}
    }
}