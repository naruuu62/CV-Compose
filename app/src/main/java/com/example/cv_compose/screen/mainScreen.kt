package com.example.cv_compose.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposableTarget
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.cv_compose.R
import com.example.cv_compose.ui.theme.orange
import com.example.cv_compose.ui.theme.spartanFont
import com.example.cv_compose.ui.theme.textColor
import com.example.cv_compose.viewmodel.MainViewModel

@Composable
fun MainScreen(){

    var selectedIndex by remember { mutableStateOf("education") }

    Column(
        modifier = Modifier
            .background(brush = Brush.linearGradient(
                colors = listOf(Color.White, orange),
                start = Offset.Zero,
                end = Offset.Infinite
            ))
            .fillMaxSize()
            .padding(start = 20.dp)

    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
        )

        {
            Column(
                verticalArrangement = Arrangement.Center,
                //modifier = Modifier.padding(start = 10.dp)
            ) {
                Spacer(modifier = Modifier.height(55.dp))

                Text(
                    "Hello, I am",
                    style = TextStyle(
                        fontSize = 18.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                )

                Spacer(modifier = Modifier.height(15.dp))

                Text(
                    "Septian",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontFamily = spartanFont,
                        fontWeight = FontWeight.Bold,
                        color = orange
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "Nuril Arifin",
                    style = TextStyle(
                        fontSize = 28.sp,
                        fontFamily = spartanFont,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                )

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    "245150700111011",
                    style = TextStyle(
                        fontSize = 14.sp,
                        fontFamily = FontFamily.SansSerif,
                        fontWeight = FontWeight.Bold,
                        color = textColor
                    )
                )
            }


            Spacer(modifier = Modifier.width(65.dp))

            Box(
                modifier = Modifier.clip(
                    shape = RoundedCornerShape(topStart = 70.dp, topEnd = 7.dp)
                )
                    .height(220.dp)
                    .width(240.dp)
                    .background(color = orange)
                    .padding(start = 15.dp, top = 10.dp, end = 10.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                Image(
                    painter = painterResource(R.drawable.ktm),
                    contentDescription = null,
                    modifier = Modifier
                        .height(200.dp)
                        .width(135.dp)
                        .clip(
                            RoundedCornerShape(
                                topStart = 80.dp,
                                topEnd = 80.dp,
                            )
                        )
                )


            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            "Profile",
            style = TextStyle(
                fontSize = 25.sp,
                fontFamily = spartanFont,
                fontWeight = FontWeight.Bold,
                color = textColor
            )
        )

        Spacer(modifier = Modifier.height(15.dp))

        Text(
            "Dynamic and detail-oriented aspiring Information \nTechnology with a strong passion for mobile app \ndevelopment. Equipped with proficiency in programming \nlanguages such as Kotlin and Dart, alongside expertise in \nmodern frameworks like Flutter. Demonstrated ability to \ndesign user-friendly applications while ensuring \nseamless performance.",
            style = TextStyle(
                fontSize = 14.sp,
                fontFamily = FontFamily.SansSerif,
                fontWeight = FontWeight.Normal,
                color = textColor
            )
        )

        Spacer(modifier = Modifier.height(30.dp))


        Box(
            modifier = Modifier
                .height(50.dp)
                .clip(shape = RoundedCornerShape(20.dp))
                .background(color = textColor)
                .padding(5.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
            ) {


                TabButton(
                    text = "Education",
                    isSelected = selectedIndex == "education"
                ) { selectedIndex = "education" }

                TabButton(
                    text = "TechStack",
                    isSelected = selectedIndex == "tech"
                ) { selectedIndex = "tech" }

                TabButton(
                    text = "Skills",
                    isSelected = selectedIndex == "skills"
                ) { selectedIndex = "skills" }
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        when(selectedIndex){
            "education" -> EducationSection()
            "tech" -> TechStackSection()
            "skills" -> SkillsSection()
        }
    }
}

@Composable
fun TabButton(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .width(120.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(if (isSelected) orange else Color.Transparent)
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        contentAlignment = Alignment.Center
    ){
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.LightGray,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp
        )
    }
}
