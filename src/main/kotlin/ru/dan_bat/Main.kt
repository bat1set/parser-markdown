package ru.dan_bat

import ru.dan_bat.example.*
import ru.dan_bat.parser.MarkdownParser

fun main() {
    val parser = MarkdownParser()

    val markdownText = """
        # Заголовок 1
        
        Это **жирный текст** и *курсив*.
        
        ## Заголовок 2
        
        Вот `инлайн код` и [ссылка](https://example.com).
        
        ```kotlin
        fun hello() {
            println("Hello, World!")
        }
        ```
        
        > Это цитата
        
        * Элемент списка 1
        * Элемент списка 2
        
        ---
        
        ![Изображение](image.jpg)
    """.trimIndent()

    // Парсим Markdown
    val elements = parser.parse(markdownText)

    // Различные форматы вывода
    println("=== HTML ===")
    println(parser.render(elements, HtmlRenderer()))

    println("\n=== Plain Text ===")
    println(parser.render(elements, PlainTextRenderer()))

    println("\n=== JSON (кастомный рендерер) ===")
    println(parser.render(elements, JsonRenderer()))
}