package com.limaa.laboratoriono6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.limaa.laboratoriono6.ui.theme.LaboratorioNo6Theme

data class Cambio(val valor: Int, val incremento: Boolean)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaboratorioNo6Theme {
                setContent {
                    MaterialTheme {
                        Surface {
                            VistaSumaEstadistica()
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun VistaSumaEstadistica() {
    var contador by rememberSaveable { mutableIntStateOf(0)}
    var incremento by rememberSaveable { mutableIntStateOf(0) }
    var decremento by rememberSaveable { mutableIntStateOf(0) }
    var valorMax by rememberSaveable { mutableIntStateOf(contador) }
    var valorMin by rememberSaveable { mutableIntStateOf(contador) }
    var totalCambios by rememberSaveable { mutableIntStateOf(0) }

    var historial by rememberSaveable(stateSaver = listSaver(
        save = { list -> list.flatMap { listOf(it.valor, if (it.incremento) 1 else 0) } },
        restore = { saved ->
            saved.chunked(2).map { Cambio(it[0] as Int, (it[1] as Int) == 1) }
        }
    )) {
        mutableStateOf(emptyList<Cambio>())
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(Color.LightGray)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Arturo Lima",
                fontWeight = FontWeight.Bold,
                fontSize = 50.sp,
                modifier = Modifier.padding(top = 16.dp, bottom = 32.dp)
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                IconButton(
                    onClick = {
                        contador--
                        decremento++
                        totalCambios++
                        if (contador < valorMin) valorMin = contador
                        historial = historial + Cambio(contador, false)
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.Blue, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Restar",
                        tint = Color.White
                    )
                }

                Text(
                    text = "$contador",
                    fontWeight = FontWeight.Bold,
                    fontSize = 24.sp,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )

                IconButton(
                    onClick = {
                        contador++
                        incremento++
                        totalCambios++
                        if (contador > valorMax) valorMax = contador
                        historial = historial + Cambio(contador, true)
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.Blue, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = "Sumar",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(35.dp))

            Column(
                horizontalAlignment = Alignment.Start,
                modifier = Modifier.fillMaxWidth()

            ) {
                Text("Total incrementos: $incremento", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Total decrementos: $decremento", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Valor máximo: $valorMax", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Valor mínimo: $valorMin", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Text("Total cambios: $totalCambios", fontSize = 22.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(20.dp))
                Text("Historial:", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                itemsIndexed(historial.chunked(5)) { rowIndex, fila ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        fila.forEach { cambio ->
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(50.dp)
                                    .padding(4.dp)
                                    .background(
                                        if (cambio.incremento) Color.Green else Color.Red,
                                        shape = RectangleShape
                                    )
                            ) {
                                Text(
                                    text = cambio.valor.toString(),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    contador = 0
                    incremento = 0
                    decremento = 0
                    valorMax = 0
                    valorMin = 0
                    totalCambios = 0
                    historial = emptyList()
                },
                shape = CircleShape,
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .height(48.dp)


            ) {
                Text("Reiniciar")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    LaboratorioNo6Theme {
        VistaSumaEstadistica()
    }
}