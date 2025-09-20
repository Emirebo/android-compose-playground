package com.example.compose_deneme

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            /*Row (modifier = Modifier
                .background(Color.Red)
                .fillMaxWidth()
                .fillMaxHeight(),

                horizontalArrangement = Arrangement.SpaceBetween, // Row içerisindeki Text objelerinin yerlerini ayarlıyor
                verticalAlignment = Alignment.CenterVertically,// Row 'un nerede olacağını söylüyor

                // Arrangement içerisindeki objeler için
                // Alignment Row ya da Column gibi yapıların nerede konumlanacaklarını belirtmek için
                // parameterelerin sonuna ',' koymayı unutma

            ){
                Text(text = "Hello")
                Text(text = "World")
                Text(text = "Deneme")
            }*/
            /* Image card
            val painter = painterResource(id = R.drawable.resim)
            val description = "This is note of my lesson"
            val title = "Homework page 2 "
            Box(modifier = Modifier
                .fillMaxWidth(0.5f)
                .padding(16.dp)){
                ImageCard(painter = painter, contentDescription = description, title =title )
            }
            */

            val fontFamily = FontFamily(
                Font(R.font.playwrite_thin, FontWeight.Thin),
                Font(R.font.playwrite_light, FontWeight.Light),
                Font(R.font.playwrite_regular, FontWeight.Normal),
                Font(R.font.playwrite_extralight, FontWeight.ExtraLight),
            )

            Box(modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFF101010)
                )
            ){
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = SpanStyle(
                                color = Color.Green,
                                fontSize = 40.sp
                            )
                        ){
                            append("J")
                        }
                        append("epack")
                        withStyle(
                            style = SpanStyle(
                                color = Color.Green,
                                fontSize = 40.sp
                            )
                        ){
                            append("C")
                        }
                        append("ompose")
                    } ,//"Jetpack Compose" ,
                    fontSize = 16.sp,
                    color = Color.White,
                    fontFamily = fontFamily,
                    fontWeight = FontWeight.Light,
                    fontStyle = FontStyle.Italic,
                    textAlign = TextAlign.Center,
                    textDecoration = TextDecoration.Underline,


                )
            }

        }
    }
}


/*
// Image card
@Composable
fun ImageCard(
    painter: Painter,
    contentDescription: String ,
    title : String,
    modifier : Modifier = Modifier
) {
  Card (
      modifier = modifier.fillMaxWidth(),
      shape = RoundedCornerShape(15.dp),
      elevation = CardDefaults.cardElevation(5.dp)
  ) {
      Box (modifier = Modifier.height(200.dp)) { // BOX objeleri birbiri üstüne koyabildiğimiz bir yapı Stack gibi . İlk giren altta kalır FIFO
          Image(painter = painter,
              contentDescription =contentDescription,
              contentScale = ContentScale.Crop
              )
          Box(modifier = Modifier
              .fillMaxSize()
              .background(
                  Brush.verticalGradient(  // Transparan olma durumunu burada yapıyoruz
                      colors = listOf(
                          Color.Transparent,
                          Color.Black,
                      ),
                      startY = 300f // Nereden başlayacağını belirtiyor
                  )
              ))
          Box(modifier = Modifier
              .fillMaxSize()
              .padding(12.dp),
              contentAlignment = Alignment.BottomStart){
              Text(title, style = TextStyle(color = Color.White, fontSize = 16.sp) )
              }
          }

      }
  }

*/