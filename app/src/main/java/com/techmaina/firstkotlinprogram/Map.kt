package com.techmaina.firstkotlinprogram

fun main() {
    println("-----------immutable map of ------------")
    var age = mapOf<String, Int>("david" to 25, "sachoin" to 16)
    println(age["david"])
    println(age.get("sachoin"))

    println("-----------mutuable mp of----------")
    var mutableAge = mutableMapOf<String, Int>("david"  to 25,"sachin" to 14)
    mutableAge.put("buffon",30)
    println("------------mutuabnle map of-----------")
    println(age["david"])
    println(age["david"])
    println(mutableAge["buffon"])

}