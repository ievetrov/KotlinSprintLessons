package org.example

fun main() {
    val mugs = 127
    val capacity = 12
    val fullBoxes = mugs / capacity
    val looseMugs = mugs % capacity
    val boxes = (mugs + capacity - 1) / capacity
    println("Полных коробок: $fullBoxes")
    println("Кружек без коробки: $looseMugs")
    println("Коробок нужно всего: $boxes")
}
