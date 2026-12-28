package org.example

fun main() {
    val shiftMinutes = 447
    val orders = 23
    val rate = 85
    val hours = shiftMinutes / 60
    val minutes = shiftMinutes % 60
    val earnings = orders * rate
    val averageTime = shiftMinutes / orders
    println("Смена: $hours ч $minutes мин")
    println("Заказов: $orders")
    println("Заработок: $earnings руб.")
    println("Средняя выручка с заказа: $rate руб.")
    println("В среднем минут на заказ: $averageTime")
}
