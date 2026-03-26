package com.example.cv_compose.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cv_compose.R

@Composable
fun TechStackSection(){
    Column(modifier = Modifier.padding(16.dp)) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painter = painterResource(R.drawable.experience), contentDescription = null, modifier = Modifier.size(55.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text("Experience Section", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(

        ) {
            Spacer(modifier = Modifier.width(10.dp))
            Image(painterResource(R.drawable.java), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.javascript), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.html), null, modifier = Modifier.size(90.dp))
        }

        Spacer(modifier = Modifier.height(12.dp))

        Row(

        ) {
            Spacer(modifier = Modifier.width(10.dp))
            Image(painterResource(R.drawable.css), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.php), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.laravel), null, modifier = Modifier.size(90.dp))
        }


        Spacer(modifier = Modifier.height(12.dp))

        Row(

        ) {
            Spacer(modifier = Modifier.width(10.dp))
            Image(painterResource(R.drawable.kotlin), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.dart_logo_icon), null, modifier = Modifier.size(90.dp))
            Spacer(modifier = Modifier.width(15.dp))
            Image(painterResource(R.drawable.flutter), null, modifier = Modifier.size(90.dp))
        }
    }
}