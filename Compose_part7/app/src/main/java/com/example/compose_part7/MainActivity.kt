package com.example.compose_part7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.compose_part7.ui.theme.Compose_part7Theme

import androidx.compose.foundation.lazy.*


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
             LazyColumn { // LazyColumn belirli olmayan bir sayıda nesne varsa yazdımada kullanılabilir. Ayrıca sadece ekran üzerinde görünen değerleri yükler
                items(2000){
                    Text(
                        text = "item is $it",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 16.dp)
                    )
                }
            }
        }
    }
}


/*
val scrollState = rememberScrollState()
            Column(modifier = Modifier.verticalScroll(scrollState)) { // App başladığı zaman bütün değerleri yükler
                for(i in 1..50 ){
                    Text(
                        text = "item is $i",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(vertical = 16.dp)
                    )
                }
            }
 */


/*
//https://www.youtube.com/watch?v=_yON9d9if6g&list=PLQkwcJG4YTCSpJ2NLhDTHhi6XBNfk9WiC&index=7
        val scaffoldState = rememberScaffoldState() // burada problem metarial 2 den kullanıyor bendeki 3 downversion da olmuyor
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                )
            { contentPadding ->
                Column() {
                    TextField(value = , onValueChange = )
                }
            }*/