class Triangle(
    val a: Double = 1.0,
    val b: Double = 1.0,
    val c: Double = 1.0
) {
    init {
        if (!isValidTriangle()) {
            throw IllegalArgumentException("❗Ошибка❗ Треугольник с такими сторонами не существует")
        }
    }
    private fun isValidTriangle(): Boolean {
        return (a + b > c) && (a + c > b) && (b + c > a)
    }
    private fun angleA(): Double {
        return Math.toDegrees(Math.acos((b * b + c * c - a * a) / (2 * b * c)))
    }
    private fun angleB(): Double {
        return Math.toDegrees(Math.acos((a * a + c * c - b * b) / (2 * a * c)))
    }
    private fun angleC(): Double {
        return Math.toDegrees(Math.acos((a * a + b * b - c * c) / (2 * a * b)))
    }
    fun calculateAngleA(): Double {
        return angleA()
    }
    fun calculateAngleB(): Double {
        return angleB()
    }
    fun calculateAngleC(): Double {
        return angleC()
    }
    fun sinA(): Double {
        return sin(angleA())
    }
    fun sinB(): Double {
        return sin(angleB())
    }
    fun sinC(): Double {
        return sin(angleC())
    }
    fun cosA(): Double {
        return cos(angleA())
    }
    fun cosB(): Double {
        return cos(angleB())
    }
    fun cosC(): Double {
        return cos(angleC())
    }
    fun tanA(): Double {
        return tan(angleA())
    }
    fun tanB(): Double {
        return tan(angleB())
    }
    fun tanC(): Double {
        return tan(angleC())
    }
    fun calculateArea(): Double {
        val p = (a + b + c) / 2
        return Math.sqrt(p * (p - a) * (p - b) * (p - c))
    }
}
fun sin(angle: Double): Double {
    return Math.sin(Math.toRadians(angle))
}
fun cos(angle: Double): Double {
    return Math.cos(Math.toRadians(angle))
}
fun tan(angle: Double): Double {
    return Math.tan(Math.toRadians(angle))
}
fun asin(value: Double): Double {
    return Math.toDegrees(Math.asin(value))
}
fun acos(value: Double): Double {
    return Math.toDegrees(Math.acos(value))
}
fun atan(value: Double): Double {
    return Math.toDegrees(Math.atan(value))
}

