package org.example

fun main() {
    val mugCount = 2
    val shirtCount = 1
    val stickerCount = 3
    val mugPrice = 350
    val shirtPrice = 1200
    val stickerPrice = 150
    val mugs = mugPrice * mugCount
    val shirts = shirtPrice * shirtCount
    val stickers = stickerPrice * stickerCount
    val total = mugs + shirts + stickers
    println("Кружка, $mugCount шт. — $mugs руб.")
    println("Футболка, $shirtCount шт. — $shirts руб.")
    println("Стикерпак, $stickerCount шт. — $stickers руб.")
    println("Итого: $total руб.")
}
