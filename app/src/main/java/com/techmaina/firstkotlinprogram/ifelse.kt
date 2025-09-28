package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    var num:Int=readLine()!!.toInt()
    if(num % 2 == 0){
        println("even")
    }else{
        println("odd")
    }
}