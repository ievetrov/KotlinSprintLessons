package org.example

fun main() {
    val price = 990
    val discountPercent = 20
    val discountRub = price * discountPercent / 100
    val finalPrice = price - discountRub
    println("Со скидкой: $finalPrice руб.")
}
