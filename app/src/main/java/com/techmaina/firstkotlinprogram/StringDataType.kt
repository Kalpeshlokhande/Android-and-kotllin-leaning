package com.techmaina.firstkotlinprogram

fun main() {
    var a:String = "Hello Kotlin"
    var b:String = "Language"
    var age:Int = 25
    print(a + " " +b)
    print("Your age is " + 25)

    var x:String= "Kotlin"
    var i :Int= x.length
    println("Length of kotlin = "+ i)
    var z: Boolean =x.equals("Java")
    println(z)
    println(x.isEmpty())
    println(x.plus("Language"))
    println(x.lowercase())
    println("*********************")
    println(x.uppercase())

    var t = "   Anfroid  "
    println(x + t)
    println(x + t.trim())
}