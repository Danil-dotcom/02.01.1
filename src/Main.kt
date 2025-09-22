fun main() {
    println("Введите строку:")
    val text = readLine() ?: ""

    val result = compressText(text)
    println("Результат: $result")
}

fun compressText(text: String): String {
    if (text.isEmpty()) {
        return ""
    }

    var result = ""
    var currentChar = text[0]
    var count = 1

    for (i in 1 until text.length) {
        if (text[i] == currentChar) {
            count++
        } else {

            result += if (count > 1) {
                "$currentChar$count"
            } else {
                "$currentChar"
            }

            currentChar = text[i]
            count = 1
        }
    }

    result += if (count > 1) {
        "$currentChar$count"
    } else {
        "$currentChar"
    }

    return result
}