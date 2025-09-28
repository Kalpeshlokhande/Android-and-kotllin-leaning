package com.techmaina.firstkotlinprogram

open class Vechicle {
    var type: String? = null
    var model : String? = null
    var maxSpeed:Int? =null
    fun show()
    {
        println("Type: $type")
        println("model: $model")
        println("maxspeed: $maxSpeed")
    }
}