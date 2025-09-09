package com.example.dialectuk

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.google.firebase.Firebase
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.firestore

@Composable
fun initialbig(navController: NavController,paddingValues: PaddingValues) {

    var fb = FirebaseFirestore.getInstance()

    var statePahadi by remember {
        mutableStateOf("test");
    }

    var stateHE by remember {
        mutableStateOf("test");
    }

    var context = LocalContext.current

    var sum by remember { mutableStateOf(0) }
    var castSum = sum.toString()

    fb.collection("diWord").document(castSum).addSnapshotListener { value, error ->
        stateHE = value?.get("hindi").toString()
        statePahadi = value?.get("kumaoni").toString()
    }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xffe8eddf))) {


        Column(
            modifier = Modifier.padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.fillMaxSize(0.1f))

            Column(modifier = Modifier.fillMaxWidth()) {

                Card(
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(2.dp, Color.Black),
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 0.dp, bottom = 0.dp)
                ) {

                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "Hindi",
                            fontFamily = FontFamily(Font(R.font.adlam_display)),
                            fontSize = 20.sp
                        )
                    }


                }

                Card(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    border = BorderStroke(3.dp, Color.Black),
                    colors = CardDefaults.cardColors(
                        Color(0xffadb9e3)
                    )
                ) {
                    Column(
                        modifier = Modifier.heightIn(min = 100.dp).fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stateHE,
                            fontFamily = FontFamily(Font(R.font.adlam_display)),
                            fontSize = 20.sp
                        )
                    }


                }
            }


            Spacer(Modifier.height(20.dp))


            Column(modifier = Modifier.fillMaxWidth()) {


                Card(
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(2.dp, Color.Black),
                    modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 0.dp, bottom = 0.dp)
                ) {

                    Column(modifier = Modifier.padding(8.dp)) {
                        Text(
                            text = "Kumaoni",
                            fontFamily = FontFamily(Font(R.font.adlam_display)),
                            fontSize = 20.sp
                        )
                    }


                }


                Card(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    border = BorderStroke(3.dp, Color.Black),
                    colors = CardDefaults.cardColors(
                        Color(0xffd3f8e2)
                    )
                ) {
                    Column(
                        modifier = Modifier.heightIn(min = 100.dp).fillMaxWidth(),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = statePahadi,
                            fontFamily = FontFamily(Font(R.font.adlam_display)),
                            fontSize = 20.sp
                        )
                    }


                }
            }

            Spacer(modifier = Modifier.fillMaxHeight(0.1f))






            Card(shape = CircleShape, border = BorderStroke(2.dp, Color.Black)) {

                Column(modifier = Modifier.padding(10.dp)) {

                    Icon(
                        imageVector = Icons.Default.PlayArrow,
                        null,
                        modifier = Modifier.clickable {
                            if (sum <= 6) {

                                sum += 1
                            } else {
                                Toast.makeText(context, "Limit reached", Toast.LENGTH_LONG).show()
                            }
                        }  .size(45.dp)
                    )
                }

            }


        }

    }
}