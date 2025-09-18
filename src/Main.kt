fun main() {
    // Создаем объект для ввода данных
    val scanner = Scanner(System.`in`)

    // Приветственное сообщение
    println("Конвертер десятичных чисел в двоичные")
    println("-------------------------------------")

    // Получаем ввод от пользователя
    print("Введите натуральное число: ")
    val number = scanner.nextInt()

    // Проверяем корректность ввода
    if (number < 0) {
        println("Ошибка: число должно быть натуральным (больше нуля)")
        return
    }

    // Конвертируем число
    val binary = convertToBinary(number)

    // Выводим результат
    println("Десятичное число $number в двоичной системе: $binary")
}

// Функция конвертации числа в двоичную систему
private fun convertToBinary(number: Int): String {
    // Базовый случай для нуля
    if (number == 0) return "0"

    var n = number
    var binary = ""

    // Преобразование числа
    while (n > 0) {
        val remainder = n % 2
        binary = remainder.toString() + binary
        n = n / 2
    }

    return binary
}