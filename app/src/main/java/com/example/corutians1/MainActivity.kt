package com.example.corutians1


import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MiAplicacion()
        }
    }
}

@Composable
fun MiAplicacion() {

    var resultado by remember { mutableStateOf("Pulsa Kargatu para empezar") }
    var cargando by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Button(
            onClick = {

                scope.launch {

                    cargando = true
                    resultado = "Cargando datos..."

                    try {

                        var tiempo = 0L
                        lateinit var resultados: List<String>

                        tiempo = measureTimeMillis {

                            resultados = coroutineScope {

                                val tarea1 = async(Dispatchers.IO) {
                                    delay(2000)
                                    "Dato 1 cargado correctamente"
                                }

                                val tarea2 = async(Dispatchers.IO) {
                                    delay(3000)
                                    "Dato 2 cargado correctamente"
                                }

                                val tarea3 = async(Dispatchers.IO) {
                                    delay(1500)
                                    "Dato 3 cargado correctamente"
                                }

                                listOf(
                                    tarea1.await(),
                                    tarea2.await(),
                                    tarea3.await()
                                )
                            }
                        }

                        withContext(Dispatchers.Main) {
                            resultado = resultados.joinToString("\n") +
                                    "\n\nTiempo total: $tiempo ms"
                        }

                    } catch (e: Exception) {

                        withContext(Dispatchers.Main) {
                            resultado = "Error: ${e.message}"
                        }

                    } finally {

                        withContext(Dispatchers.Main) {
                            cargando = false
                        }
                    }
                }
            },
            enabled = !cargando
        ) {
            Text("Kargatu")
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = resultado,
            fontSize = 18.sp
        )

        if (cargando) {
            Spacer(modifier = Modifier.height(15.dp))
            CircularProgressIndicator()
        }
    }
}
