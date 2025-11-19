package com.example.num4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.num4.ui.theme.Num4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            but("Нажми на меня")
        }
    }
}


@Composable
fun but(str: String){
    Button({},
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(2.dp, Color.Gray),
        colors = ButtonColors(
            containerColor = Color.LightGray, contentColor = Color.LightGray,
            disabledContainerColor = Color.LightGray,
            disabledContentColor = Color.LightGray
        ),
        modifier =
            Modifier
                .fillMaxWidth()
                .padding(top= 40.dp))

    {
        Text("$str", color = Color.Black)
        Modifier
            .padding(start = 100.dp)
            .fillMaxHeight()
            .shadow(4.dp)
    }
}


