import kotlin.random.Random
fun main(){
    //Задание 1
//    val target = Random.nextInt(1,50)
//    println("Угадай число от 1 до 50")
//    while(true){
//        print("Введи число: ")
//        val input = readln().toInt()
//        when{
//            input < target -> println("Загаданное число больше.")
//            input > target -> println("Загаданное число меньше.")
//            else ->{
//                println("Поздравляю! Ты угадал число: $target")
//                break
//            }
//        }
//    }

    //Задание 2
//    print("Введите предложение(слово): ")
//    val slovo = readln()
//    val words = listOf('а', 'е', 'ё', 'и', 'й', 'о', 'у', 'ы', 'э', 'ю', 'я')
//    var i = 0
//    for (char in slovo) {
//        if (char in words) {
//            i++
//        }
//    }
//    println("Кол-во глассных: ${i}")

    //Задание 3
//    print("Введите число: ")
//var number: Int = readln().toInt()
//
//    while (number>=1){
//        println(number)
//        number--
//    }

    //Задание 4 (Сделал через нейронку, потому что не понял как совместить и буквы и символы и цифры в одном пароле. До этого пытался через listOf сделать рандомно, но в итоге не получилось. :(  )
//    val length = (8..16).random()
//    val lowercase = "abcdefghijklmnopqrstuvwxyz"
//    val uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
//    val digits = "0123456789"
//    val special = "!@#$%^&*"
//    val allChars = lowercase + uppercase + digits + special
//
//    var password = "" +
//            lowercase[kotlin.random.Random.nextInt(lowercase.length)] +
//            uppercase[kotlin.random.Random.nextInt(uppercase.length)] +
//            digits[kotlin.random.Random.nextInt(digits.length)] +
//            special[kotlin.random.Random.nextInt(special.length)]
//
//    for (i in 1..(length - 4)) {
//        password += allChars[kotlin.random.Random.nextInt(allChars.length)]
//    }
//    println("Пароль: $password")



//Задание 5
//    val part1 = listOf("Ты крутой!","Хорошая работа!","Легенда!","Чувак это имба!","Хорош!")
//    val part2 = listOf("Братан нужно стараться...","Крипы умнее отвечают!","Стыдно не знать!","ммм... понятно...")
//    print("Введите свое имя: ")
//    val name: String = readln()
//    print("Сколько будет 5*8? ")
//    val task1 = readln().toInt()
//    if (task1 == 40) {
//        println("${name} ${part1.random()}")
//    }
//    else{
//        println(part2.random())
//    }
//    print("Луна это спутник или планета? ")
//    val task2: String = readln().lowercase()
//    if(task2 =="спутник"){
//        println("${name} ${part1.random()}")
//    }
//    else{
//        println(part2.random())
//    }
//    print("Как зовут преподователя по ИСРПО?(Фамилия и инициалы) ")
//    val task3 = readln()
//    if(task3 =="Леонтьев Д.А." || task3 =="Леонтьев Д А"){
//        println("${name} ${part1.random()}")
//    }
//    else{
//        println(part2.random())
//    }

    //Задание 6
//print("Введите число: ")
//    val number = readln().toInt()
//    var k = 0
//    for (i in 1..number){
//        k+=i
//    }
//println("Сумма: ${k}")

    //Задание 7
//    for(i in 1..10){
//        val roll = Random.nextInt(1,7)
//        println("Бросок: ${i}\n Число: ${roll}")
//    }

    //Задание 8
//    val roll1 = Random.nextInt(0,6)
//    val roll2 = Random.nextInt(0,6)
//    val roll3 = Random.nextInt(0,6)
//    if (roll1==roll2 && roll2 == roll3){
//        println("Джекпот!!!")
//}
//println("Выпали числа: ${roll1} ${roll2} ${roll3}")

    //Задание 9
//var money = Random.nextInt(100,1001)
//    print("Ваш баланс: ${money} руб.\n")
//    var day = 1
//while(money>0){
//    val pay = Random.nextInt(10,101)
//    money-=pay
//    println("День ${day}\n Снято: ${pay} руб.\n Остаток: ${money} руб.")
//    day++
//}
//println("Счет опустел!")

    //Задание 10
//    val days = listOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
//    println("Температура на неделе: ")
//    for (day in days){
//        val temp = Random.nextInt(-10,31)
//        println("${day}: ${temp}°C")
//        if (temp < 0) {
//            println("Дни когда температура ниже 0: \n${day}")
//        }
//    }

}