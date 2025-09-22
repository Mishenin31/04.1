import kotlin.random.Random

fun main() {
    println("камень-ножницы-бумага")
    println("используйте")
    println("1 - камень, 2 - ножницы, 3 - бумага")

    var result = ""
    while (result.isEmpty()) {
        println("Выбор")
        val playChoice = readln().toIntOrNull()

        if (playChoice == null || playChoice !in 1..3) {
            println("Неверный ввод")
            println("Введите число от 1 до 3")
            continue // Пропускаем итерацию, если ввод неверный
        }

        val comChoice = Random.nextInt(from = 1, until = 4)
        println("Компьютер выбрал: ${getChoiceName(comChoice)}")
        println("Вы выбрали: ${getChoiceName(playChoice)}")

        result = mineWinner(playChoice, comChoice)
    }
    println(result)
}

private fun getChoiceName(choice: Int): String {
    return when (choice) {
        1 -> "Камень"
        2 -> "Ножницы"
        3 -> "Бумага"
        else -> "Ошибка"
    }
}

private fun mineWinner(player: Int, computer: Int): String {
    return when {
        player == computer -> "Ничья! Переиграем."
        (player == 1 && computer == 2) || // Камень против Ножниц
                (player == 2 && computer == 3) || // Ножницы против Бумаги
                (player == 3 && computer == 1) -> "Вы выиграли!" // Бумага против Камня
        else -> "Компьютер выиграл!"
    }
}
