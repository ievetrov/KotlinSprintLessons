package org.example

fun main() {
    val price = 1200
    val percent = 15
    val discount = price * percent / 100
    val salePrice = price - discount
    println("Цена: $price руб.")
    println("Со скидкой: $salePrice руб.")
    println("Экономия: $discount руб.")
}
