package pau.campalans.jetpackcompose1

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import pau.campalans.jetpackcompose1.ui.theme.JetpackCompose1Theme
import com.notkamui.keval.Keval



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Greeting(
            )
        }
    }
}

@Composable
fun Greeting() {
    var suma by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(top = 25.dp)) {
        Text(
            text = suma,
            modifier = Modifier.padding(bottom = 25.dp)
        )
        Column {
            Row {
                Button(onClick = { suma = calcularNouEstat("1", suma) }) { Text("1") }
                Button(onClick = { suma = calcularNouEstat("2", suma) }) { Text("2") }
                Button(onClick = { suma = calcularNouEstat("3", suma) }) { Text("3") }
                Button(onClick = { suma = calcularNouEstat("/", suma) }) { Text("/") }
            }
            Row {
                Button(onClick = { suma = calcularNouEstat("4", suma) }) { Text("4") }
                Button(onClick = { suma = calcularNouEstat("5", suma) }) { Text("5") }
                Button(onClick = { suma = calcularNouEstat("6", suma) }) { Text("6") }
                Button(onClick = { suma = calcularNouEstat("X", suma) }) { Text("X") }
            }
            Row {
                Button(onClick = { suma = calcularNouEstat("7", suma) }) { Text("7") }
                Button(onClick = { suma = calcularNouEstat("8", suma) }) { Text("8") }
                Button(onClick = { suma = calcularNouEstat("9", suma) }) { Text("9") }
                Button(onClick = { suma = calcularNouEstat("-", suma) }) { Text("-") }
            }
            Row {
                Button(onClick = { suma = calcularNouEstat(",", suma) }) { Text(",") }
                Button(onClick = { suma = calcularNouEstat("0", suma) }) { Text("0") }
                Button(onClick = { suma = calcularNouEstat("=", suma) }) { Text("=") }
                Button(onClick = { suma = calcularNouEstat("+", suma) }) { Text("+") }
            }
            Button(
                onClick = { suma = calcularNouEstat("C", suma) },
                modifier = Modifier.width(235.dp)
            ) {
                Text("C")
            }
        }
    }
}

fun calcularNouEstat(boto: String, textActual: String): String {
    if (boto == "C") {
        return ""
    } else if (boto == "=") {
        try {
            val expressio = textActual.replace("X", "*").replace(",", ".")
            return Keval.eval(expressio).toString()
        } catch (e: Exception) {
            return "Error"
        }
    } else {
        return textActual + boto
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Greeting()
}