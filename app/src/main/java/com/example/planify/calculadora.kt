package com.example.planify

fun main(){
    do {
        println("escoga la ecuacion que desea realizar ")
        print("suma = 1 / resta = 2")
        print(" / division = 3 / multiplicacion = 4")
        println(" /finalizar = 5")
        val ecuacion = readln()
        if (ecuacion == "1") {
            println("escribe un numero")
            val su: String = readln()
            val suE = su.toDouble()

            println("escribe otro numero")
            val su2: String = readln()
            val suE2 = su2.toDouble()

            val mysum = suma(suE, suE2)
            println("el resultado es:")
            println(mysum)
            println()


        }

        if (ecuacion == "2") {
            println("escribe un numero")
            val re: String = readln()
            val reE = re.toDouble()

            println("escribe otro numero")
            val re2: String = readln()
            val reE2 = re2.toDouble()

            val myrest = resta(reE, reE2)
            println("el resultado es:")
            println(myrest)
            println()
        }

        if (ecuacion == "3") {
            println("escribe un numero")
            val di: String = readln()
            val diE = di.toDouble()

            println("escribe otro numero")
            val di2: String = readln()
            val diE2 = di2.toDouble()

            val mydiv = division(diE, diE2)
            println("el resultado es:")
            println(mydiv)
            println()
        }

        if (ecuacion == "4") {
            println("escribe un numero")
            val mu: String = readln()
            val muE = mu.toDouble()

            println("escribe otro numero")
            val mu2: String = readln()
            val muE2 = mu2.toDouble()

            val mymul = multiplicacion(muE, muE2)
            println("el resultado es:")
            println(mymul)
            println()
        }

        else {
            println("opcion no valida")
            println( )
        }
    }
    while (ecuacion != "5")
    println("proceso finalizado")


}
fun suma(n3: Double, n4: Double): Double = n3 + n4
fun resta(n3: Double, n4: Double): Double = n3 - n4
fun division(n3: Double, n4:Double): Double = n3 / n4
fun multiplicacion(n3: Double, n4: Double): Double = n3 * n4


