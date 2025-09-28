package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    var num1:Int = readLine()!!.toInt()
    var num2:Int = readLine()!!.toInt()
    var num3:Int = readLine()!!.toInt()
    var largestNumber: Int
    if(num1 >= num2){
        if(num1 >= num3){
            largestNumber = num1
        }else{
            largestNumber = num3
        }
    }
    else{
        if(num2 >= num3){
            largestNumber=num2
        }else{
            largestNumber = num3
        }


    }
    println(largestNumber)

    var age:Int=readLine()!!.toInt()
    if (age < 13)
    {
        println("t")
    }else if(age < 19){
        println('c')
    }
    else{
        if(age < 65){
            println('a')
        }else{
            println('s')
        }
    }

}
