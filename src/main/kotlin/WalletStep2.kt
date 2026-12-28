package org.example

fun main() {
    var balance = 5200
    val salary = 34000
    val rent = 15000
    val food = 8500
    val transport = 2100
    val books = 1590
    println("Старт месяца: $balance руб.")
    balance += salary
    println("Стипендия: $balance руб.")
    balance -= rent
    println("Аренда: $balance руб.")
    balance -= food
    println("Еда: $balance руб.")
    balance -= transport
    println("Транспорт: $balance руб.")
    balance -= books
    println("Книги: $balance руб.")
    println("Конец месяца: $balance руб.")

    val monthlyExpenses = rent + food + transport + books
    val expensePercent = monthlyExpenses * 100 / salary
    val monthlySavings = salary - monthlyExpenses

    println("--- Аналитика месяца ---")
    println("Потрачено всего: $monthlyExpenses руб.")
    println("Доля трат от дохода: $expensePercent%")
    println("Отложено за месяц: $monthlySavings руб.")
}
