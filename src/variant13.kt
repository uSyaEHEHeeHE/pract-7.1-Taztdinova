fun main() {
    try {
        println("Введите сторону a:")
        var aStr = readLine()
        if (aStr == null || aStr == "") {
            println("Ошибка: сторона a не введена")
            return
        }
        var a = aStr.toDouble()

        println("Введите сторону b:")
        var bStr = readLine()
        if (bStr == null || bStr == "") {
            println("Ошибка: сторона b не введена")
            return
        }
        var b = bStr.toDouble()

        println("Введите сторону c:")
        var cStr = readLine()
        if (cStr == null || cStr == "") {
            println("Ошибка: сторона c не введена")
            return
        }
        var c = cStr.toDouble()

        if (a <= 0 || b <= 0 || c <= 0) {
            println("Ошибка: все стороны должны быть положительными")
            return
        }

        if (a + b <= c || a + c <= b || b + c <= a) {
            println("Ошибка: такого треугольника не существует")
            return
        }

        var p = (a + b + c) / 2

        var h_a = (2 / a) * Math.sqrt(p * (p - a) * (p - b) * (p - c))
        var m_a = 0.5 * Math.sqrt(2 * b * b * c * c - a * a)
        var beta_A = (2 * Math.sqrt(b * c * p * (p - a))) / (b + c)

        println("Полупериметр p = $p")
        println("Высота к стороне a:$h_a")
        println("Медиана к стороне a:$m_a")
        println("Биссектриса угла A:$beta_A")

    } catch (e: NumberFormatException) {
        println("Ошибка: введи нормальные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}