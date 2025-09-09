package com.example.dialectuk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.dialectuk.ui.theme.DialectUkTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DialectUkTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                   first(Modifier,innerPadding)

                    val navController = rememberNavController()

                    NavHost(navController, startDestination = Allsc.home.route){

                      composable(route = Allsc.learnP.route){

                          learnp(navController, paddingValues = innerPadding)

                      }

                        composable(route = Allsc.home.route){

                           home(navController,innerPadding)

                        }

                        composable(route = Allsc.intialBig.route){

                            initialbig(navController,innerPadding)
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun first (modifier: Modifier = Modifier, paddingValues: PaddingValues) {

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {


    }


}