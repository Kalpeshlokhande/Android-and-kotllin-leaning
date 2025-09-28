package com.techmaina.firstkotlinprogram.override

fun main(args: Array<String>) {
    var vehicle = Vehicle()
    vehicle.start()
    vehicle.accelerate(80)
    vehicle.start()

    var car = Car()
    car.superStart()
    car.superAccelerate()
    car.superStop()

    car.start()
    car.accelerate(100)
    car.stop()
}