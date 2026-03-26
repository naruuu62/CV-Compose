package com.example.cv_compose.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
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
fun SkillsSection(){
    Column(modifier = Modifier.padding(16.dp)) {

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painter = painterResource(R.drawable.skill), contentDescription = null, modifier = Modifier.size(55.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text("Skills Section", fontSize = 27.sp, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painter = painterResource(R.drawable.program), contentDescription = null, modifier = Modifier.size(110.dp) )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Programming", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.width(30.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painter = painterResource(R.drawable.idea), contentDescription = null, modifier = Modifier.size(110.dp) )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Innovation", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painter = painterResource(R.drawable.statistic), contentDescription = null, modifier = Modifier.size(110.dp) )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Statistics", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.width(30.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(painter = painterResource(R.drawable.communication), contentDescription = null, modifier = Modifier.size(110.dp) )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Communication", fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
            }
        }

    }
}