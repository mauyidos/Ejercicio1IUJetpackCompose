package com.mauyidos.ejercicio1iujetpackcompose

import android.graphics.Paint
import android.os.Bundle
import android.transition.Slide
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mauyidos.ejercicio1iujetpackcompose.ui.theme.Ejercicio1IUJetpackComposeTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio1IUJetpackComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Certificado(
                        name = "Gonzalo Emir García Cancino",
                        number = 3,
                        course = "Android course",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Certificado(name: String, number:Int, course:String, modifier: Modifier = Modifier) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        //Escudos y departamento
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.marca_color
                ),
                contentDescription = null,
                modifier = modifier
                    .size(50.dp)
            )
            Text(
                text = "Department of Education",
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp
            )
            Image(
                painter = painterResource(
                    id = R.drawable.gato_estudiando
                ),
                contentDescription = null,
                modifier = modifier
                    .size(50.dp)
            )
        }
        Text(
            text = "This certificate is presented to:",
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )
        //Nombre e imagen de fondo
        Box(
            contentAlignment = Alignment.Center,
            modifier = modifier
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(
                    id = R.drawable.robot_android
                ),
                contentDescription = null,
                alpha = 0.5F,
                modifier = modifier
                    .fillMaxWidth()
            )
            Text(
                text = name,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold,
                fontSize = 30.sp,
                modifier = modifier.fillMaxWidth()
            )
        }
        Text(
            text = "has completed a ${number} hours course on",
            textAlign = TextAlign.Center,
            fontSize = 20.sp
        )
        Text(
            text = course,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp
        )
        //Firmas
        Row(
            horizontalArrangement = Arrangement.SpaceAround,
            modifier = modifier
                .fillMaxWidth()
                .padding(10.dp)
        ) {
            //Firma 1
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .weight(1f)
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.firma_mauyidos
                    ),
                    contentDescription = null,
                    modifier = modifier
                        .size(50.dp)
                )
                Text(
                    text = "Emir Gonzalo Cancino García",
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp
                )
            }
            //Firma 2
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = modifier
                    .weight(1f)
            ) {
                Image(
                    painter = painterResource(
                        id = R.drawable.firma_bonzo
                    ),
                    contentDescription = null,
                    modifier = modifier
                        .size(50.dp)
                )
                Text(
                    text = "Bonzo Vagález",
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Ejercicio1IUJetpackComposeTheme {
        Certificado("Gonzalo Emir García Cancino", 3, "Android course")
    }
}