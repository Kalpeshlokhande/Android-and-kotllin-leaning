package com.techmaina.firstkotlinprogram.interfaces

class Vechilces: CanGo, CanStop {
    override val name: String
        get() = "Ferrari"

    override fun stop() {
        println("vechclies can stop")
    }
}