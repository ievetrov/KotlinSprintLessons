package org.example

fun main() {
    var balance = 5200
    val salary = 34000
    val rent = 15000
    val food = 8500
    val transport = 2100
    val books = 1590
    balance += salary
    balance -= rent
    balance -= food
    balance -= transport
    balance -= books

    val monthlyExpenses = rent + food + transport + books
    val expensePercent = monthlyExpenses * 100 / salary
    val monthlySavings = salary - monthlyExpenses
    val laptopPrice = 89990
    val remaining = laptopPrice - balance
    val months = (remaining + monthlySavings - 1) / monthlySavings

    println("=== Итог месяца ===")
    println("Доход: $salary руб.")
    println("Расходы: $monthlyExpenses руб. ($expensePercent% дохода)")
    println("Отложено: $monthlySavings руб.")
    println("На счёте: $balance руб.")
    println()
    println("=== Цель: ноутбук за $laptopPrice руб. ===")
    println("Уже есть: $balance руб.")
    println("Осталось накопить: $remaining руб.")
    println("Откладывая по $monthlySavings руб. в месяц — цель через $months мес.")
}
