package com.example.interfaz_usuario_certificado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
//import androidx.annotation.Nullable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.example.interfaz_usuario_certificado.ui.theme.Interfaz_usuario_certificadoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Interfaz_usuario_certificadoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Easy Programming",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(
    name: String,
    modifier: Modifier = Modifier)
{
    val number = 4
    val course = "Python"

    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceAround
    ){
        Image(
            painter =
                painterResource(
                    id = R.drawable.compu,
                ),
            modifier = modifier.size(50.dp,50.dp),
            contentDescription = null
        )
        Column(
            horizontalAlignment = Alignment.CenterHorizontally

        ){
            Text(
                text = name,
                fontSize = 14.sp,
                modifier = modifier,
                textAlign = TextAlign.Center
            )
            Spacer(
                modifier = modifier.height(20.dp))
            Text(
                text = "This certificate is presented to:",
                fontSize = 14.sp,
                modifier = modifier,
                textAlign = TextAlign.Center
            )
            Box(
                contentAlignment = Alignment.Center
            ){
                Image(
                    painter = painterResource(
                        id = R.drawable.fondo_python
                    ),
                    contentDescription = null,
                    modifier = modifier.size(100.dp,100.dp),
                    alpha = 0.1F
                )
                Text(
                text = "Jorge Martín Ramírez Flores",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = modifier,
                textAlign = TextAlign.Center
            )

            }
            Text(
                text = "Has completed a $number hours course on",
                fontSize = 16.sp,
                //modifier = modifier,
                textAlign = TextAlign.Center
            )
            Spacer(
                modifier = modifier.height(5.dp))
            Text(
                text = course,
                fontSize = 18.sp,
                //modifier = modifier,
                textAlign = TextAlign.Center
            )
            /*Text(
                text = "Jorge Martín Ramírez Flores",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                modifier = modifier,
                textAlign = TextAlign.Center
            )*/
            Spacer(
                modifier = modifier.height(70.dp))
            Row(
                modifier = modifier
            )
            {
                Box(
                    contentAlignment = Alignment.Center,
                )
                {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    )
                    {
                        Text(
                        text = "Mike Shinoda",
                        fontSize = 14.sp,
                        textAlign = TextAlign.Left
                        )
                        Image(
                            painter = painterResource(
                                id = R.drawable.mike_shinodas_signature
                            ),
                            modifier = modifier.size(50.dp,50.dp),
                            contentDescription = null
                        )
                    }
                }

                Spacer(
                    modifier = modifier.width(40.dp)
                )
                Box(
                    contentAlignment = Alignment.Center,
                    //modifier = modifier.height(70.dp)
                )
                {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    )
                    {
                        Text(
                            text = "Chester Bennington",
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center
                        )
                        Image(
                            painter = painterResource(
                                id = R.drawable.chester_signature
                            ),
                            modifier = modifier
                                .size(50.dp,50.dp)
                                .fillMaxWidth(),
                            contentDescription = null
                        )
                    }
                }


            }

        }
        Image(
            painter =
                painterResource(
                    id = R.drawable.lenguajes_imagen,
                ),
            modifier = modifier.size(50.dp,50.dp),
            contentDescription = null
        )


    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Interfaz_usuario_certificadoTheme {
        Greeting("Easy Programming")
    }
}