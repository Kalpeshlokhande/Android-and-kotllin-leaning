package com.techmaina.firstkotlinprogram.abstractc

fun main(args: Array<String>) {

//    var vehicle = Vehicle()
    var car = Car(2021)
    car.speed = 300
    println("Name : ${car.vehicleName("Ferrari")} \n" +
            "Type : ${car.vehicleType("car")} \n "+
            "Model: ${car.model} \n" +
            "speed: ${car.speed}"
    )
            
}