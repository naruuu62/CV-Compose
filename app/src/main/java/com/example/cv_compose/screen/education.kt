package com.example.cv_compose.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cv_compose.R
import com.example.cv_compose.ui.theme.orange

@Composable
fun EducationSection(){
    Column(modifier = Modifier.padding(16.dp)) {

        Row(
            //verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painter = painterResource(R.drawable.edu), contentDescription = null, modifier = Modifier.size(55.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Column() {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Education Section", fontSize = 27.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(25.dp))

                Row(

                ) {
                    Image(painter = painterResource(R.drawable.educheck), contentDescription = null, modifier = Modifier.size(25.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column() {
                        Text("Tenggarang 2 Middle School", fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                                    .background(orange)
                                    .padding(start = 8.dp, end = 8.dp, top = 6.dp, bottom = 6.dp )
                            ) {
                                Text("Student", color = Color.White, fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("2018 - 2021",  fontSize = 15.sp, fontWeight = FontWeight.Normal)
                        }
                    }
                    }

                Spacer(modifier = Modifier.height(15.dp))

                Row(

                ) {
                    Image(painter = painterResource(R.drawable.educheck), contentDescription = null, modifier = Modifier.size(25.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column() {
                        Text("Tenggarang 1 Senior High School", fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                                    .background(orange)
                                    .padding(start = 8.dp, end = 8.dp, top = 6.dp, bottom = 6.dp )
                            ) {
                                Text("Student", color = Color.White, fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("2021 - 2024",  fontSize = 15.sp, fontWeight = FontWeight.Normal)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(15.dp))

                Row(

                ) {
                    Image(painter = painterResource(R.drawable.educheck), contentDescription = null, modifier = Modifier.size(25.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Column() {
                        Text("Brawijaya University", fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                        Spacer(modifier = Modifier.height(5.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp, bottomStart = 20.dp, bottomEnd = 20.dp))
                                    .background(orange)
                                    .padding(start = 8.dp, end = 8.dp, top = 6.dp, bottom = 6.dp )
                            ) {
                                Text("Student", color = Color.White, fontFamily = FontFamily.SansSerif, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
                            }
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("2024 - Present",  fontSize = 15.sp, fontWeight = FontWeight.Normal)
                        }
                    }
                }

            }
            }

        }



}