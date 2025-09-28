package com.techmaina.firstkotlinprogram

import kotlin.random.Random

fun main() {
//    var i = 5
//    while (i > 0){
//        print(i)
//        --i
//    }
//
//    var k =1
//    var fact = 1
//    while (k<6){
//        fact *= k
//        println("$k! = $fact")
//        k++
//
//    }

//    innfinite loop
    val number = Random.nextInt(0,100)
    println("please wnter a numbetr")
    while (true){
        val userGuess:Int = readLine()!!.toInt()
        if(userGuess == number)
        {
            println("congratulations")
            break
        }
        else if(userGuess < number){
            print("Increase your guess")
        }else{
            print("Decrease your guess")
        }
    }
}