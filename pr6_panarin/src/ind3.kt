import java.lang.NumberFormatException

//Вариант 5
fun main(){
    try{
        var a: Double
        var b: Double
        var x: Double
        var y: Double
        var z: Double
        println("Введите сторону отверстия а:")
        a = readln()!!.toDouble()
        if (a <= 0){
            println("Введите положительное число/Больше нуля")
            return
        }
        println("Введите сторону отверстия b:")
        b = readln()!!.toDouble()
        if (b <= 0){
            println("Введите положительное число/Больше нуля")
            return
        }
        println("Введите ребро кирпича x: ")
        x = readln()!!.toDouble()
        if (x <= 0){
            println("Введите положительное число/Больше нуля")
            return
        }
        println("Введите ребро кирпича y: ")
        y = readln()!!.toDouble()
        if (y <= 0){
            println("Введите положительное число/Больше нуля")
            return
        }
        println("Введите ребро кирпича z: ")
        z = readln()!!.toDouble()
        if (z <= 0){
            println("Введите положительное число/Больше нуля")
            return
        }

        var result = when{
            (x <= a && y <= b) || (y <= a && x <= b) -> true
            (x <= a && z <= b) || (z <= a && x <= b) -> true
            else -> false
        }
        if (result) {
            println("Да, кирпич пройдет в отверстие")
        }
        else{
            println("Нет, кирпич не пройдет в отверстие")
        }



    }catch(e: NumberFormatException){
        println("Вы ввели не число")
    }
}