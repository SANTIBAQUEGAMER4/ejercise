package com.example.planify

fun main(){
    showname(name = "santiago")
    showage(age= 30  )
    s(20, 40)
    val mysubstrack = subtrack(10, 5)
    println(mysubstrack)
}

fun showname(name: String){
    println("me llamo $name")
}

fun showage(age: Int= 0){
    println("tengo $age años")
}

fun s(n1: Int, n2: Int){
    println(n1*n2)
}
fun subtrack(n3: Int, n4: Int): Int =  n3 * n4
