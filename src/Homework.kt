//Задание 1
// fun main() {
//    println("Введите ваш уровень: ")
//    val level:Int = readln().toInt()
//    if (level < 10) {
//        println("Новичок! Вы получаете +10 НР")
//    } else if (level in 10 until 50){
//        println("Опытный! Вы получаете +30 НР")
//        } else {
//        println("Легенда! Вы получаете +100 НР")
//    }

//}


//Задание 2
// fun main() {
//    println("Введите возраст: ")
//    val age = readln().toInt()
//    if (age < 12) {
//        println("Вы ребенок")
//    }
//    else if (age in 12..17) {
//        println("Вы подросток")
//    }
//    else {
//        println("Вы взрослый")
//    }
//}


//Задание 3
// fun main() {
//    println("введите число от 1 до 100: ")
//    val num = readln().toInt()
//    if (num in 10..50) {
//        println("Число входит в диапазон от 10 до 50")
//    }
//    else {
//        println("Число не входит в диапазон от 10 до 50")
//    }
//}

//Задание 4
//fun main() {
//    println("Введите один символ: ")
//    val sym: Char = readln().first()
//    val answer = when(sym) {
//        in 'a'..'z' -> "Буква латинского алфавита"
//        in 'A'..'Z' -> "Буква латинского алфавита"
//        in '0'..'9' -> "Цифра"
//        ' ' -> "Пробел"
//        else -> "Спецсимвол"
//    }
//    println("$sym является $answer")
//}

//Задание 5
//fun main() {
//    repeat(times = 10) { index->
//        println("5 x ${index + 1} = ${5 * (index + 1)}")
//    }
//}

//Задание 6
//fun main() {
//    val movies = listOf("Брат", "Сумерки", "Титаник", "Субстанция", "Один дома")
//    for (movie in movies) {
//        println("$movie \t${movie.length}")
//    }
//}

//Задание 7
//fun main() {
//    println("Введите ваше имя: ")
//    val name = readln()
//    println("Введите ваш возраст: ")
//    val age = readln().toInt()
//    println("Введите ваш любимый цвет: ")
//    val color = readln()
//    println("Привет, $name! Твой возраст - $age лет, а твой любимый цвет - $color")
//}