package org.example

fun main() {
    val first = 1254350
    val second = 987425
    val third = 758225
    val orders = 40
    val total = first + second + third
    val average = total / orders
    val firstPercent = first * 100 / total
    val secondPercent = second * 100 / total
    val thirdPercent = third * 100 / total
    println("=== Отчёт за смену ===")
    println("Касса 1: ${first / 100} руб. ${first % 100} коп. ($firstPercent%)")
    println("Касса 2: ${second / 100} руб. ${second % 100} коп. ($secondPercent%)")
    println("Касса 3: ${third / 100} руб. ${third % 100} коп. ($thirdPercent%)")
    println("Итого: ${total / 100} руб. ${total % 100} коп.")
    println("Заказов: $orders")
    println("Средний чек: ${average / 100} руб. ${average % 100} коп.")
}
