package org.example

fun main() {
    val price = 1350
    val paid = 2000
    val change = paid - price
    val large = change / 500
    val afterLarge = change % 500
    val hundreds = afterLarge / 100
    val afterHundreds = afterLarge % 100
    val fifties = afterHundreds / 50
    val tens = afterHundreds % 50 / 10
    val count = large + hundreds + fifties + tens
    val correct = large * 500 + hundreds * 100 + fifties * 50 + tens * 10 == change
    println("К оплате: $price руб.")
    println("Получено: $paid руб.")
    println("Сдача: $change руб.")
    println("  по 500: $large")
    println("  по 100: $hundreds")
    println("  по 50: $fifties")
    println("  по 10: $tens")
    println("Купюр всего: $count")
    println("Проверка: $correct")
}
