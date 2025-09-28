package com.techmaina.firstkotlinprogram

fun main(args: Array<String>) {
    var car= Cars()
    car.type="Car"
    car.model="Ferrari"
    car.maxSpeed = 320

    car.show()

    var motor = Motorcycle()
    motor.type="Motorcycle"
    motor.model = "Yamaha"
    motor.maxSpeed=100
    motor.show()
}