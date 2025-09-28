package com.techmaina.firstkotlinprogram

class MySecondaryConstructor {
    var name:String?= null
    var model:Int? = null
        private set
                get
    constructor(name: String?,model:Int?){
        this.name =  name
        this.model =  model
    }
}