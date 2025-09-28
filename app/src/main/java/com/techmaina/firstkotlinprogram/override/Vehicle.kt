package com.techmaina.firstkotlinprogram.override

open class Vehicle {
    open fun start(){
        println("Vrhicle has started");
    }
    open fun accelerate(speed:Int){
        println("Vechilce accerlate at $speed")
    }
    open fun stop(){
       println("Vechicle has stopped")
    }
}