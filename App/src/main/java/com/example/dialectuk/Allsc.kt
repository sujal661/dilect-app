package com.example.dialectuk

 sealed  class Allsc(val route:String) {

    object home:Allsc("home")
    object learnP:Allsc("learnp")
    object intialBig:Allsc("initialBig")
    object CardBig:Allsc("CardBig")
    object lyricsBig:Allsc("LyricsBig")

}