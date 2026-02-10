fun main() {
    try {
        //вариант 3
        println("Введите x:")
        var xStr = readLine()
        if (xStr == null || xStr == "") {
            println("Ошибка: x не введено")
            return
        }
        var x = xStr.toDouble()

        println("Введите alpha:")
        var alphaStr = readLine()
        if (alphaStr == null || alphaStr == "") {
            println("Ошибка: alpha не введено")
            return
        }
        var alpha = alphaStr.toDouble()

        var result = Math.exp(-0.5) * (x - alpha)

        println("Результат: $result")

    } catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}