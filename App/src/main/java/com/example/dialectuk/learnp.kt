package com.example.dialectuk

import android.graphics.drawable.shapes.Shape
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun learnp(navController: NavController,paddingValues: PaddingValues) {

    Column(Modifier.fillMaxSize().padding(paddingValues)) {

        var bBrush = Brush.verticalGradient(
            colors = listOf(
                Color(0xffffba08),
                Color(0xfffaa307),
                Color(0xfff48c06),


                )
        )





        Box(Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(R.drawable.nature),
                null,
                modifier = Modifier.size(1000.dp),
                contentScale = ContentScale.Crop

            )







            Box(
                Modifier.fillMaxWidth().fillMaxHeight(0.8f).background(Color.Blue),
                contentAlignment = Alignment.BottomCenter
            ) {







                Image(
                    painter = painterResource(R.drawable.nature),
                    null,
                    modifier = Modifier.size(1000.dp),
                    contentScale = ContentScale.Crop

                )


                Image(
                    painter = painterResource(R.drawable.girl),
                    null,
                    modifier = Modifier.size(400.dp),
                    contentScale = ContentScale.Crop
                )

                Spacer(Modifier.height(300.dp))



            }


            Box(Modifier.fillMaxSize().background(Color.Transparent), contentAlignment = Alignment.BottomCenter){

                Column(modifier = Modifier.fillMaxSize().background(Color.Transparent)) {

                    Column(modifier = Modifier.fillMaxHeight(0.68f)) { }


                    Box(Modifier.fillMaxSize()) {

                        Column(
                            modifier = Modifier.fillMaxWidth().background(Color.Transparent),
                            verticalArrangement = Arrangement.Bottom
                        ) {


                            Image(
                                painter = painterResource(R.drawable.bush),
                                null,
                                modifier = Modifier.size(1000.dp),
                                contentScale = ContentScale.FillWidth

                            )


                        }

                        Column(modifier = Modifier.fillMaxSize().background(Color.Transparent), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {

                            Row(modifier = Modifier.fillMaxWidth().background(Color.Transparent), horizontalArrangement = Arrangement.Center) { Button(onClick = {
                                navController.navigate(Allsc.intialBig.route)
                            },shape = RoundedCornerShape(30),border = BorderStroke(2.dp, brush = bBrush)) { Text("beginner", fontSize = 20.sp, fontFamily = FontFamily(Font(R.font.adlam_display))) } }
                            Spacer(modifier = Modifier.fillMaxSize(0.25f))
                            Row(modifier = Modifier.fillMaxWidth().background(Color.Transparent), horizontalArrangement = Arrangement.SpaceAround) {
                                Button(onClick = {}, shape = RoundedCornerShape(30), border = BorderStroke(2.dp, brush = bBrush)) { Text("intermediate", fontSize = 20.sp, fontFamily = FontFamily(Font(R.font.adlam_display))) }
                                Button(onClick = {},shape = RoundedCornerShape(30),border = BorderStroke(2.dp, brush = bBrush)) { Text("Native",
                                    fontFamily = FontFamily(Font(R.font.adlam_display)
                                ),fontSize = 20.sp) }

                            }

                        }
                    }
                }

            }

            Column (){

                Spacer(modifier = Modifier.fillMaxHeight(0.1f))



                Card(modifier = Modifier .fillMaxWidth().heightIn(min = 100.dp) .padding(8.dp)
                    , elevation = CardDefaults.cardElevation(12.dp)  ) {
                    Column(modifier = Modifier.background(brush = bBrush).fillMaxWidth().heightIn(min = 100.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text("How Much pahadi you know ?", fontSize = 25.sp, fontWeight = FontWeight.Bold, fontFamily = FontFamily(
                            Font(R.font.adlam_display),
                        ), )
                    }
                }

            }
        }
        }


    }
    
