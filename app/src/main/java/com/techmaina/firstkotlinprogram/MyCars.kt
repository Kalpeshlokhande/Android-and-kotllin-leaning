package com.techmaina.firstkotlinprogram

class MyCars constructor(var name:String,var model:Int) {
    init {
        println("${name},${model}")
    }
}