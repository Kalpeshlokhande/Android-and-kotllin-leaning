package com.techmaina.firstkotlinprogram.abstractc

abstract class Vehicle {
//    absatract fucntion
    abstract  fun vehicleName(name: String):String

//    non-abstartct fucntions
    fun vehicleType(type:String): String{
        return  type
    }

//    abstratct property
    abstract  var model: Int

//    non-abstartc
    var speed:Int? = null
}