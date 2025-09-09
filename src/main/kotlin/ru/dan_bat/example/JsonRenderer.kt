package ru.dan_bat.example

import ru.dan_bat.parser.MarkdownRenderer

class JsonRenderer : MarkdownRenderer {
    override fun renderHeading(content: String, level: Int): String =
        "{\"type\": \"heading\", \"level\": $level, \"content\": \"$content\"}"

    override fun renderParagraph(content: String): String =
        "{\"type\": \"paragraph\", \"content\": \"$content\"}"

    override fun renderBold(content: String): String =
        "{\"type\": \"bold\", \"content\": \"$content\"}"

    override fun renderItalic(content: String): String =
        "{\"type\": \"italic\", \"content\": \"$content\"}"

    override fun renderCode(content: String): String =
        "{\"type\": \"code\", \"content\": \"$content\"}"

    override fun renderCodeBlock(content: String, language: String?): String =
        "{\"type\": \"code_block\", \"language\": \"${language ?: ""}\", \"content\": \"$content\"}"

    override fun renderListItem(content: String): String =
        "{\"type\": \"list_item\", \"content\": \"$content\"}"

    override fun renderLink(text: String, url: String): String =
        "{\"type\": \"link\", \"text\": \"$text\", \"url\": \"$url\"}"

    override fun renderImage(alt: String, url: String): String =
        "{\"type\": \"image\", \"alt\": \"$alt\", \"url\": \"$url\"}"

    override fun renderHorizontalRule(): String =
        "{\"type\": \"horizontal_rule\"}"

    override fun renderBlockquote(content: String): String =
        "{\"type\": \"blockquote\", \"content\": \"$content\"}"

    override fun wrapDocument(content: String): String =
        "{\"document\": [$content]}"
}