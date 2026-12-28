package org.example

fun main() {
    val revenue = 14250
    val orders = 8
    val average = revenue.toDouble() / orders
    val rough = revenue / orders
    println("Выручка: $revenue руб.")
    println("Заказов: $orders")
    println("Средний чек: $average руб.")
    println("Средний чек (грубо): $rough руб.")
}
