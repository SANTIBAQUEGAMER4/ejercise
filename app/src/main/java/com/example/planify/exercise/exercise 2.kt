package com.example.planify.exercise

fun main(){
    val child = 5
    val adult = 28
    val senior = 87

    val ismonday = false

    println("el precio de la entrada para una persona de $child años es de \$${precio(child, ismonday)}. ")
    println("el precio de la entrada para una persona de $adult años es de \$${precio(adult, ismonday)}.")
    println("el precio de la entrada para una persona de $senior años es de \$${precio(child, ismonday)}.")
}

fun precio(age: Int, ismonday: Boolean): Int {
    return when (age) {
        in 0..12 -> 15
        in 13..60 -> if(ismonday) 20 else 30
        in 61..100 -> 20
        else -> -1
    }
}
