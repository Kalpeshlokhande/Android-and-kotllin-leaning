package com.techmaina.firstkotlinprogram

fun main() {
    var mySetArray = arrayListOf<Any>("Kotlin", 2, 2.5, "k", true, "Kotlon")
    println(mySetArray.size)
    println(mySetArray.last())

    var mySetArray2 = setOf<Any>("Kotlin", 2, 2.5, 'k', true, "Kotlin")
    println(mySetArray2.size)
    println(mySetArray2.last())
}