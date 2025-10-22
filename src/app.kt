fun main() {
    println("\uD83D\uDCAB Добрый день! Добро пожаловать в приложение для работы с геометрической фигурой 'треугольник' \uD83D\uDCAB" )
    println()
    println("Введите стороны треугольника:")
    print("Сторона a: ")
    val a = readLine()?.toDoubleOrNull() ?: run {
        println("Некорректный ввод")
        return
    }
    print("Сторона b: ")
    val b = readLine()?.toDoubleOrNull() ?: run {
        println("Некорректный ввод")
        return
    }
    print("Сторона c: ")
    val c = readLine()?.toDoubleOrNull() ?: run {
        println("Некорректный ввод")
        return
    }
    try {
        val triangle = Triangle(a, b, c)
        println()
        println("Результаты расчета:")
        println("Угол A = ${triangle.calculateAngleA()}°")
        println("Угол B = ${triangle.calculateAngleB()}°")
        println("Угол C = ${triangle.calculateAngleC()}°")
        println("Площадь = ${triangle.calculateArea()}")
        println()
        println("Тригонометрические функции:")
        println("sin(A) = ${triangle.sinA()}")
        println("sin(B) = ${triangle.sinB()}")
        println("sin(C) = ${triangle.sinC()}")
        println("cos(A) = ${triangle.cosA()}")
        println("cos(B) = ${triangle.cosB()}")
        println("cos(C) = ${triangle.cosC()}")
        println("tan(A) = ${triangle.tanA()}")
        println("tan(B) = ${triangle.tanB()}")
        println("tan(C) = ${triangle.tanC()}")
        println()
        println("Обратные тригонометрические функции:")
        println("arcsin(sin(A)) = ${asin(triangle.sinA())}°")
        println("arccos(cos(A)) = ${acos(triangle.cosA())}°")
        println("arctan(tan(A)) = ${atan(triangle.tanA())}°")
    } catch (e: IllegalArgumentException) {
        println(e.message)
    }
}