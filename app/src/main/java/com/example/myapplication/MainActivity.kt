package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize())
                { innerPadding ->
                    GreetingText(
                        message = "Android",
                        form =  "Test",
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}



//Composable เป็นเหมือนฟังก์ชันที่เอาไว้แสดง UI
@Composable
fun GreetingText(message: String,form : String ,  modifier: Modifier = Modifier) {
    Column(verticalArrangement = Arrangement.Center,
        modifier = modifier)  //ในกรณีที่เราต้องการแก้ไข child element ควรจะมี modifeir paraemtor ใน parent โดยคือ Column
        {
        Text(
            text = message,
            fontSize = 100.sp, //เพิ่มขนาด font
            lineHeight = 116.sp, //เพิ่มความสูงของ บรรทัด
            textAlign = TextAlign.Center // จัด text ไว้ตรงกลาง
        )

        Text(
            text = form,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(16.dp)
                .align(alignment = Alignment.CenterHorizontally) //align : เป็นการปรับตำแหน่ง CenterHorizontally : เป็นการจัดวางองค์ประกอบให้อยุ่ในกึ่งกางในแนวนอน
        )
    }
}

@Composable
fun GreetingImage(message: String , from :String , modifier: Modifier = Modifier){
    val image = painterResource(R.drawable.androidparty)
    Box(modifier) {
        Image(
            painter = image, //painter ใช้แสดงรูปภาพ
            contentDescription = null, //เป็นคำอธิบายรูปภาพ ใช้ป้องกัน Image error
            contentScale = ContentScale.Crop, //ปรับขนาดรูปให้สม่ำเสมอ
            alpha = 0.5F
        )
        GreetingText(
            message = message ,
            form = from ,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp))
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyApplicationTheme {
        //GreetingText("Happy birthday sam!", "From Netty",Modifier.padding(8.dp))
        GreetingImage(stringResource(R.string.happy_birthday_text) , "From netty")
    }

}


/* Week4
*  Composable เป็นส่วนในการสร้าง UI
*  Modifier เป็นตัวที่ใช้ในการดัดแปลง หรือกำหนดคุณสมยัติของ UI
*
*  UI Hierarchy : ลำดับชั้น Column , Row , Box
*  Column : เป็นแถวแนวตั้ง
*  Row : เป็นแถวแนวนอน
*  Box : ใช้ในการจัด layout ให้ซ้อนกัน
* */