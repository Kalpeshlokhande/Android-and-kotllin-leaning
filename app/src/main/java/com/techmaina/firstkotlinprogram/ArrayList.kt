package com.techmaina.firstkotlinprogram

fun main() {
    var age = ArrayList<Int>()
    age.add(10)
    age.add(1,15)
    age.add(20)
    println(age[0])
    println(age.get(1))
    println(age[2])
    age.remove(15)
    println(age.size)
    println(age[0])
    println(age.get(1))
    var cars = arrayListOf<String>("opel","BMW")
    cars.add("Ford")
    println(age[0])
    println(age.get(1))
//    println(age[2])

    var myMixArrayList= ArrayList<Any>()
    myMixArrayList.add("ford")
    myMixArrayList.add(5)
    myMixArrayList.add(2.5)
    myMixArrayList.add(false)
    myMixArrayList.add('k')

    println(myMixArrayList[0])
    println(myMixArrayList[1])
    println(myMixArrayList[2])
    println(myMixArrayList[3])
    println(myMixArrayList[4])
}