fun main() {
    //Задание 1
    println("Задание 1")
    val anime: String = "D.Gray-man"
    val digit: Int = 7
    val pi_1: Double = 3.14
    val alphabet: Char = 'G'
    println(anime)
    println(digit)
    println(pi_1)
    println(alphabet)

    //Задание 3
    println()
    println("Задание 3")
    val pi_3 = 3.14
    val radius = 5
    println(pi_3 * radius * radius)

    //Задание 4
    println()
    println("Задание 4")
    print("Введите имя: ")
    val name_4: String = readln()
    print("Введите год рождения: ")
    val year_4: Int = readln().toInt()
    println("${name_4}, вам ${2025 - year_4} лет.")

    //Задание 5
    println()
    println("Задание 5")
    print("Введите число 1: ")
    val num1_5: Int = readln().toInt()
    print("Введите число 2: ")
    val num2_5: Int = readln().toInt()
    println("Сумма: ${num1_5 + num2_5}")
    println("Разность: ${num1_5 - num2_5}")
    println("Произведение: ${num1_5 * num2_5}")

    //Задание 6
    println()
    println("Задание 6")
    print("Введите трёхзначное число: ")
    val num_6: Int = readln().toInt()
    println(num_6 % 10 + num_6 / 10 % 10 + num_6 / 100)

    //Задание 7
    println()
    println("Задание 7")
    print("Введите разделитель: ")
    val raz = readln()
    print("Введите число 1: ")
    val num1_7 = readln()
    print("Введите число 2: ")
    val num2_7 = readln()
    print("Введите число 3: ")
    val num3_7 = readln()
    println(num1_7 + raz + num2_7 + raz + num3_7)

    //Задание 8
    println()
    println("Задание 8")
    print("Введите число: ")
    val num_8: Int = readln().toInt()
    println(num_8)
    println(num_8 + 1)
    println(num_8 + 2)

    //Задание 9
    println()
    println("Задание 9")
    print("Введите трёхзначное число: ")
    val num_9: Int = readln().toInt()
    println(num_9 % 10 * 100 + num_9 / 10 % 10 * 10 + num_9 / 100)
}