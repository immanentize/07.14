import java.io.File

fun main() {
    val file = File("task14.txt")

    if (!file.exists()) file.createNewFile()

    while (true) {
        println("\n=== МЕНЮ ===")
        println("1. Добавить строки")
        println("2. Показать файл и статистику")
        println("3. Заменить строку")
        println("0. Выход")
        print("Выберите действие: ")

        when (readln().trim()) {

            "1" -> addLines(file)

            "2" -> showFileAndStats(file)

            "3" -> replaceLine(file)

            "0" -> {
                println("Выход.")
                return
            }

            else -> println("Некорректный ввод.")
        }
    }
}

fun addLines(file: File) {
    while (true) {
        print("Добавить строку? (y/n): ")
        when (readln().trim().lowercase()) {
            "y" -> {
                print("Введите строку: ")
                val line = readln().trim()
                if (line.isNotEmpty()) {
                    file.appendText(line + "\n")
                    println("Строка добавлена!\n")
                } else {
                    println("Пустые строки нельзя!\n")
                }
            }
            "n" -> return
            else -> println("Введите y или n")
        }
    }
}

fun showFileAndStats(file: File) {
    val lines = file.readLines().filter { it.isNotBlank() }

    if (lines.isEmpty()) {
        println("Файл пуст.")
        return
    }

    println("\n=== Содержимое файла ===")

    val total = lines.size
    val wordsPerLine = lines.map { it.split(" ").filter { w -> w.isNotBlank() }.size }

    println("Всего строк: $total")
    println("Минимальное слов: ${wordsPerLine.min()}")
    println("Максимальное слов: ${wordsPerLine.max()}")

    lines.forEachIndexed { i, line ->
        println("${i + 1}: $line")
    }
}

fun replaceLine(file: File) {
    val lines = file.readLines().filter { it.isNotBlank() }.toMutableList()

    if (lines.isEmpty()) {
        println("Файл пуст — нечего заменять")
        return
    }

    println("\nТекущий файл:")
    lines.forEachIndexed { idx, line -> println("${idx + 1}: $line") }

    print("\nВведите номер строки для замены (1..${lines.size}): ")
    val num = readln().toIntOrNull()

    if (num == null || num !in 1..lines.size) {
        println("Ошибка: неверный номер.")
        return
    }

    print("Введите новую строку: ")
    val newLine = readln().trim()

    if (newLine.isBlank()) {
        println("Пустую строку нельзя.")
        return
    }

    lines[num - 1] = newLine

    file.writeText(lines.joinToString("\n"))
    println("Строка заменена!")

    println("\n=== Обновлённый файл ===")
    lines.forEachIndexed { i, line ->
        val words = line.split(" ").filter { it.isNotBlank() }.size
        println("${i + 1}: $line (слов: $words)")
    }
}
