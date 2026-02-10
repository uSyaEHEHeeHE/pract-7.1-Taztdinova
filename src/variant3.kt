fun main() {
    try {
        println("Введите первый член:")
        var a = readLine()!!.toDouble()

        println("Введите знаменатель:")
        var b = readLine()!!.toDouble()
        if (b == 0.0){
            println("Ошибка: знаменатель не может быть нулю")
        }

        println("Введите начало (K):")
        var k = readLine()!!.toInt()

        println("Введите начало (P):")
        var p = readLine()!!.toInt()

        if (k >= p) {
            println("Ошибка: K должно быть меньше P")
            return
        }

        var bk = a * Math.pow(b, (k - 1).toDouble())

        var n = p - k + 1

        var sum = if (b == 1.0){
            bk * n
        } else {
            bk * (1 - Math.pow(b, n.toDouble())) / (1-b)
        }

        println("Сумма членов от $k до $p = $sum")
    } catch (e: NumberFormatException) {
        println("Ошибка ввода: введите корректные числа!")
    } catch (e: Exception) {
        println("Ошибка")
    }
}