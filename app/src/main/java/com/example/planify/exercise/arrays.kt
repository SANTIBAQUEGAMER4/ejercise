package com.example.planify.exercise

fun main(){
    val weekdays= arrayOf("lunes", "martes", "miercoles", "jueves", "viernes" , "sabado ", "domingo")

    if (weekdays.size >= 7) {
        //println(weekdays[6])
    }else{
        //println("no hay mas valores")
    }
    //tamaños
   // println(weekdays.size)
    //modificar valores
    weekdays[0] = "hi"
    //println(weekdays[0])

    //bucles para arrays
    for(position in weekdays.indices){
        //println(weekdays[position])
    }
    for((position, value)in weekdays.withIndex()){
        println("la posicion es $position y el dato es $value")
    }

}