package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    var daynum:Int=readLine()!!.toInt()
    when(daynum){
        1 -> print('m')
        2 -> print('t')
        3 -> print('w')
        4 -> print('t')
        5 -> print('f')
        6 -> print('s')
        7 -> print('s')
        else -> print("inavldia")
    }
}