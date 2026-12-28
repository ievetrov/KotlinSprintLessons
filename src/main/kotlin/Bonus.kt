package org.example

fun main() {
    var balance = 120
    val percent = 5
    balance += 1800 * percent / 100
    println("После первой покупки: $balance")
    balance += 640 * percent / 100
    println("После второй покупки: $balance")
    balance -= 100
    println("После списания: $balance")
    balance += 2200 * percent / 100
    println("После третьей покупки: $balance")
    println("Итог: $balance")
}
