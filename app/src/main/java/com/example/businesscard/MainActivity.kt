package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    ShowBusinessCard(
                        name = "Jennifer Doe",
                        department = "Android Developer Extraordinaire",
                        phoneNumber = "+11 (123) 444 555 666",
                        emailAddress = "jen.doe@android.com",
                        shareLink = "@AndroidDev",
                        modifier = Modifier
                    )
                }
            }
        }
    }
}

@Composable
fun ShowBusinessCard(name: String, department: String, phoneNumber: String, emailAddress: String, shareLink: String, modifier: Modifier) {
    val image = painterResource(R.drawable.android_logo)
    Column(
        verticalArrangement = Arrangement.Center
    ) {
        Image(
            painter = image,
            contentDescription = "Android logo",
            modifier = Modifier
                .height(200.dp)
                .align(alignment = Alignment.CenterHorizontally)
                .background(Color(0xFF3F51B5))
        )
        Text(
            text = name,
            fontSize = 50.sp,
            modifier = modifier.align(alignment = Alignment.CenterHorizontally)
        )
        Text(
            text = department,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF3ddc84),
            modifier = modifier.align(alignment = Alignment.CenterHorizontally)
        )
        Spacer(Modifier.width(200.dp))
        Column(
            verticalArrangement = Arrangement.Bottom,
            modifier = modifier.align(alignment = Alignment.CenterHorizontally)
        ) {
            Column {
                Row {
                    Icon(
                        imageVector = Icons.Filled.Phone,
                        modifier = Modifier.size(16.dp),
                        contentDescription = null
                    )
                    Text(
                        text = phoneNumber,
                        fontSize = 15.sp,
                    )
                }
                Row {
                    Icon(
                        imageVector = Icons.Filled.Email,
                        modifier = Modifier.size(16.dp),
                        contentDescription = null
                    )
                    Text(
                        text = emailAddress,
                        fontSize = 15.sp,
                    )
                }
                Row {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        modifier = Modifier.size(16.dp),
                        contentDescription = null
                    )
                    Text(
                        text = shareLink,
                        fontSize = 15.sp,
                    )
                }
            }
        }
    }
}

@Preview
@Composable
fun ShowBusinessCardPreview() {
    ShowBusinessCard(
        name = "Jennifer Doe",
        department = "Android Developer Extraordinaire",
        phoneNumber = "+11 (123) 444 555 666",
        emailAddress = "jen.doe@android.com",
        shareLink = "@AndroidDev",
        modifier = Modifier
    )
}