package com.example.planify

fun main(){
    getmonth(6)
    getsemestre(13)
    result(value = false)

}

fun getmonth(month:Int){
    when(month){
        1 -> println("enero")
        2 -> println("febrero")
        3 -> println("marzo")
        4 -> println("abril")
        5 -> println("mayo")
        6 -> println("junio")
        7 -> println("julio")
        8 -> println("agosto")
        9 -> println("septiembre")
        10 -> println("octubre")
        11 -> println("noviembre")
        12 -> println("diciembre")
        else -> println("no es un mes")
    }
}
fun gettrimestre(tri:Int){
    when(tri) {
        1, 2, 3 -> println("primer trimestre")
        4, 5, 6 -> println("segundo trimestre")
        7, 8, 9 -> println("tercer trimestre")
        10, 11, 12 -> println("cuarto trimestre")
        else -> println("no es un trimestre")
    }
    }

fun getsemestre(se:Int) {
    when (se) {
        in 1..6 -> println("primer semestre")
        in 7..12 -> println("segundo semestre")
        !in 1..12 -> println("no es un semestre")
    }
}
fun result(value: Any){
    when(value){
        is Int -> value + value
        is String -> println(value)
        is Boolean -> if(value) println("verdadero")


    }
}