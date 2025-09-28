package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    print("what is your name")
    var name:String? = readLine()
    print("HOw olde are u")
    var age:Int=readLine()!!.toInt()
    println("$name,$age")
}