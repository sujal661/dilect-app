package com.example.dialectuk

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun home(navController: NavController,paddingValues: PaddingValues) {



        Column(
            modifier = Modifier

                .fillMaxSize()
                .background(Color.Cyan)

                .padding(paddingValues), horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center


        ) {

            Box {


                Image(
                    painter = painterResource(R.drawable.pahad), null, modifier = Modifier
                        .fillMaxSize()
                        .clickable {
                            navController.navigate(Allsc.learnP.route)
                        }, contentScale = ContentScale.Crop
                )

                Box(modifier = Modifier.fillMaxSize(), ) {

                    Column(modifier = Modifier.fillMaxSize(), ) {

                        Column(modifier = Modifier.fillMaxWidth(1f) .fillMaxSize(0.5f), horizontalAlignment = Alignment.CenterHorizontally,) {

                            Spacer(Modifier.height(50.dp))

                            var brush =Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xfffaa307),
                                    Color(0xff008000),
                                    Color(0xffe0e1dd))
                            )


                            Text(text = "Welcome to Uttarakhand", fontFamily = FontFamily(Font(R.font.adlam_display)), fontWeight = FontWeight.Bold, fontSize = 32.sp, style = TextStyle(brush = brush) )
                        }

                        Column(modifier = Modifier.fillMaxWidth(1f) .fillMaxSize(1f), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                            Button(onClick = {
                                navController.navigate(Allsc.learnP.route)
                            }, colors = ButtonDefaults.buttonColors(Color(0xff008000))) {   Text(text = "Start Learning", fontFamily =  FontFamily(Font(R.font.adlam_display)), fontWeight = FontWeight.Bold, fontSize = 20.sp)

                            }

                        }





                    }




                }
            }

        }


        }







