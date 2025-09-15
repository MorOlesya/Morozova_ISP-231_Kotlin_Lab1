fun main() {
    val name_1 = "Olesya"
    val year = 2007
    var age_1 = 18
    age_1 += 10
    println("Имя: $name_1")
    println("Год рождения: $year")
    println("Возраст (плюс 10): $age_1")

    println()

    val _int: Int = 1
    val _long: Long = 5000
    val _double: Double = 3.14
    val _float: Float = 3.1415926535f
    val _boolean: Boolean = true
    val _char: Char = 'g'
    val _string: String = "G"
    val _any: Any = 'f'
    println(_int)
    println(_long)
    println(_double)
    println(_float)
    println(_boolean)
    println(_char)
    println(_string)
    println(_any)

    println()

    val name = "Denis" //объявление переменной с именем 'name' и присвоить ей значение "Denis"
    val age = 18 //объявление переменной с именем 'age' и присвоить ей значение 18
    println("Hello") //вывод строки "Hello"
    println("My name is $name") // вывод строки с перменной 'name' и значением "Denis"
    println("My age is $age") // вывод строки с перменной 'age' и значением 18
    val a = 10 //объявление неизменяемой переменной 'a' и значением 10
    val b = 15 //объявление неизменяемой переменной 'b' и значением 15
    val c = a + b + 8 //объявление неизменяемой переменной 'c' и значением сложения переменнх a, b и числом 8
    val str = c.toString() //объявление неизменяемой перемнной 'str' и значение переменной 'c' конвертированного в строку
    println(str) //вывод значения перемнной 'str'
    val numList = arrayOf(1, 2, 3) //объявление списка в переменной 'numList' и элементами 1, 2, 3
    var x = 0 //объявление неизменяемой переменной 'x' со значением равным нулю
    while (x < 3) { //начало цикла с условием переменная 'x' меньше трёх, цикл будет повторять пока условие выполняется
        println("Item $x is ${numList[x]}") //вывод строки со значением переменной 'x' и подкставленим его в индекс списка для получения элемента
        x = x + 1 //перезапись значения 'x' путём прибавления единицы
    }

    println()

    val aa: Int = 7
    val bb: Double = 3.5
    println("Сложение: ${aa + bb.toInt()}")
    println("Делене: ${aa / bb.toInt()}")

    println()

    print("Введите имя: ")
    val name3: String = readln()
    print("Введите возраст: ")
    val age3: Int = readln().toInt()
    println("Через 5 лет вам будет ${age3 + 5} лет.")

    println()

    print("Введите число 1: ")
    val num1: Int = readln().toInt()
    print("Введите число 2: ")
    val num2: Int = readln().toInt()
    println("Сумма: ${num1 + num2}")
    println("Разность: ${num1 - num2}")
    println("Произведение: ${num1 * num2}")
    println("Частность: ${num1 / num2}")
    println("Остаток: ${num1 % num2}")
}

