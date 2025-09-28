package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    for (num in 0..10){
        println(num)
    }
    var sum: Int=0
    for (num in 0..10){
        if (num %2 ==0){
            println(num)
        }
        sum=sum+num
    }
    print(sum
    )
    var myarray= arrayListOf<Int>(1,2,3,4,5,6,7,8,9,10)
    myarray.forEach { println(it) }
    for (x in 0..(myarray.size)-1){
        print(myarray[x])
    }
}