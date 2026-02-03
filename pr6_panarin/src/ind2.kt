import java.lang.NumberFormatException

//Вариант 10
fun main(){
    try{
        var number: Int
        println("Введите число: ")
        number = readln()!!.toInt()
        var lastDigit = number % 10
        println("Последняя цифра числа: $lastDigit")
        if (lastDigit % 2 == 0){
            println("Да, последняя цифра $lastDigit")
        }
        else{
            println("Нет, последняя цифра $lastDigit является нечетной")
        }
    }catch(e: NumberFormatException){
        println("Вы ввели не число")
    }
}