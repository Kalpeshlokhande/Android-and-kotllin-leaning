package com.techmaina.firstkotlinprogram.override

class Car: Vehicle() {
    fun superStart(){
        super.start()
    }
    fun superAccelerate(){
        super.accelerate(80)
    }
    fun superStop(){
        super.stop()
    }
    override fun start(){
        println("vhs")
    }

    override fun accelerate(speed: Int) {
        println("$speed")
    }

    override fun stop() {
        println("stop")
    }
}