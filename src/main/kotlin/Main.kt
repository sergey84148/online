package ru.netology

fun main() {
    val secondsAgo = readLine()?.toIntOrNull()

    if (secondsAgo != null && secondsAgo >= 0) {
        println("Результат: ${agoToText(secondsAgo)}")
    } else {
        println("Ошибка ввода!")
    }
}

// Основная функция для преобразования количества прошедших секунд в читаемый вид
fun agoToText(secs: Int): String {
    return when {
        secs in 0..60 -> "был(а) только что"
        secs <= 60 * 60 -> "был(а) ${minutesAgoString(secs)} назад"
        secs <= 24 * 60 * 60 -> "был(а) ${hoursAgoString(secs)} назад"
        secs <= 2 * 24 * 60 * 60 -> "был(а) вчера"
        secs <= 3 * 24 * 60 * 60 -> "был(а) позавчера"
        else -> "был(а) давно"
    }
}

// Вспомогательная функция для перевода секунд в число минут
private fun minutesAgoString(secs: Int): String {
    val mins = secs / 60
    return "${mins} ${pluralForm(mins, "минута", "минуты", "минут")}"
}

// Вспомогательная функция для перевода секунд в часы
private fun hoursAgoString(secs: Int): String {
    val hours = secs / (60 * 60)
    return "${hours} ${pluralForm(hours, "час", "часа", "часов")}"
}

// Функция определения правильной формы множественного числа слова
private fun pluralForm(count: Int, one: String, twoFour: String, fiveAndMore: String): String {
    return when {
        count % 100 in 11..14 -> fiveAndMore // Если число оканчивается на 11–14
        count % 10 == 1 -> one               // Если число оканчивается на 1
        count % 10 in 2..4 -> twoFour         // Если число оканчивается на 2, 3 или 4
        else -> fiveAndMore                   // Во всех остальных случаях
    }
}