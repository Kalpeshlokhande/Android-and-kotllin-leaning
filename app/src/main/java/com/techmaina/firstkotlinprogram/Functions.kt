package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    show(5,7)
    println(add(6,8))
    println(findMinimumNumber(9,8))
}
fun show(num1:Int,num2:Int){
    println("$num1,$num2")
}
fun add(num1:Int,num2: Int):Int{
    var sum:Int = 0
    sum = num1 + num2
    return  sum
}
fun findMinimumNumber(num1:Int,num2:Int):Int{
    var minimum: Int
    if(num1>num2){
        minimum =num2
    }
    else{
        minimum=num1
    }
    return minimum
}