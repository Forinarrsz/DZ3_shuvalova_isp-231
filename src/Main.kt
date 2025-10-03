import com.sun.tools.javac.Main
import kotlin.random.Random

fun main() {
    val chislo = Random.nextInt(1,50)

    while (true){
        println("enter number")
        var input = readln().toInt()

        when{input < chislo -> println("число больше")
            input > chislo -> println("число меньше")
        else -> {println("поздавляю! Загаданное число: $chislo")
        break}
        }
    }

    //2
    val input2 = readln()
    val glsn = "аоуыэияёюеaeiou"
    var cnt = 0
    for (i in input2) {
        if (i in glsn) {
            cnt++
        }
    }
    println(cnt)
//3
    val n = readln().toInt()
    for(i in n downTo 1){
        println(i)
    }
//4

        val minimum = 8
        val maximum = 16

        val uppercase = ('A'..'Z').toList()
        val lowercase = ('a'..'z').toList()
        val digits = ('0'..'9').toList()
        val specialChars = listOf('!', '@', '#', '$', '%', '^', '&', '*')

        val passwordLength = Random.nextInt(minimum, maximum + 1)

        var password = ""
        for (i in 0 until passwordLength) {
            val charType = Random.nextInt(4)
            when (charType) {
                0 -> password += uppercase.random()
                1 -> password += lowercase.random()
                2 -> password += digits.random()
                3 -> password += specialChars.random()
            }
        }

        println("Сгенерированный пароль: $password")
    //5
    val good = listOf("You're cool", "good job")
    println("ener name")
    val name = readln()
    println("how are u?")
    val q1 = readln()
    println("where are u from?")
    val q2 = readln()
    println("what's your favorite game?")
    val q3 = readln()
    val good5 = (Math.random()*good.size).toInt()
    val rslt5 = "${good[good5]}"
    println(name)
    println(q1)
    println(q2)
    println(q3)
    println(rslt5)
    //6
    var cnt5 = 0
    val n5 = readln().toInt()
    for (i in 1..n5){
        cnt5 += i
    }
println(cnt5)
//7
for (i in 1..10){
    val dice = Random.nextInt(1,7)
    println("номер кубика: ${i} результат ${dice}")
}
    //8
    for (i in 3..3){
        val n1 = Random.nextInt(0,5)
        val n2 = Random.nextInt(0,5)
        val n3 = Random.nextInt(0,5)

        if (n1 == n2 && n1 == n3 && n2 == n3){
            println("джекпот")

        }

        println(n1)
        println(n2)
        println(n3)
    }

//9

        var balance = Random.nextInt(100, 1001)
        println("Начальный баланс: $balance рублей")

        while (balance > 0) {
            val withdrawal = Random.nextInt(10, 101)
            val actualWithdrawal = if (withdrawal > balance) balance else withdrawal

            balance -= actualWithdrawal
            println("Снято: $actualWithdrawal рублей, Остаток на счету: $balance рублей")
        }

        println("Деньги на счету закончились.")
            //10
        val days = arrayOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
        val temps = Array(7) { 0 }

        for (i in days.indices) {
            val temp = Random.nextInt(-10, 31)
            temps[i] = temp
            println("${days[i]}: $temp°C")
        }

        println("\nДни с температурой ниже нуля:")
        for (i in days.indices) {
            if (temps[i] < 0) {
                println("${days[i]}: ${temps[i]}°C")
            }
        }




}