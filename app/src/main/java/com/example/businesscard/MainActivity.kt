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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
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
                    modifier = Modifier.fillMaxSize().systemBarsPadding(),
                ) {
                    ShowBusinessCard(
                        name = stringResource(R.string.name),
                        department = stringResource(R.string.department_name),
                        phoneNumber = stringResource(R.string.phone_number),
                        shareLink = stringResource(R.string.share_link),
                        emailAddress = stringResource(R.string.email_address),
                    )
                }
            }
        }
    }
}

@Composable
fun ShowBusinessCard(
    name: String,
    department: String,
    phoneNumber: String,
    shareLink: String,
    emailAddress: String,
    modifier: Modifier = Modifier
) {
    val image = painterResource(R.drawable.android_logo)
    Column(modifier = modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = image,
                contentDescription = stringResource(R.string.android_logo_desc),
                modifier = Modifier
                    .size(128.dp)
                    .clip(CircleShape)
                    .background(colorResource(id = R.color.teal_700))
            )
            Text(text = name, fontSize = 32.sp)
            Text(
                text = department,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = colorResource(id = R.color.green)
            )
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            ContactRow(Icons.Filled.Phone, phoneNumber)
            ContactRow(Icons.Filled.Share, shareLink)
            ContactRow(Icons.Filled.Email, emailAddress)
        }
        Spacer(Modifier.height(16.dp))
    }
}



@Preview(showBackground = true)
@Composable
fun ShowBusinessCardPreview() {
    BusinessCardTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
        ) {
            ShowBusinessCard(
                name = stringResource(R.string.name),
                department = stringResource(R.string.department_name),
                phoneNumber = stringResource(R.string.phone_number),
                shareLink = stringResource(R.string.share_link),
                emailAddress = stringResource(R.string.email_address)
            )
        }
    }
}

@Composable
fun ContactRow(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 4.dp)) {
        Icon(
            imageVector = icon,
            modifier = Modifier.size(16.dp),
            tint = colorResource(R.color.teal_700),
            contentDescription = null
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            fontSize = 16.sp,
            lineHeight = 16.sp
        )
    }
}