package com.example.planify.exercise

fun main(){
    val morning = 51
    val evening = 135

    printNotificationSummary(morning)
    printNotificationSummary(evening)
}
fun printNotificationSummary(numbermessages: Int) {
    if (numbermessages >= 100) {
        println("your phone is blowing up! you have 99+ notifications")
    }

    if (numbermessages <= 99) {
        println("tienes $numbermessages notificaciones")
        }




}