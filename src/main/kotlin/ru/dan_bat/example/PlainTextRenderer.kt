package ru.dan_bat.example

import ru.dan_bat.parser.MarkdownRenderer

class PlainTextRenderer : MarkdownRenderer {
    override fun renderHeading(content: String, level: Int): String =
        "${"#".repeat(level)} $content"

    override fun renderParagraph(content: String): String =
        content

    override fun renderBold(content: String): String =
        "**$content**"

    override fun renderItalic(content: String): String =
        "*$content*"

    override fun renderCode(content: String): String =
        "`$content`"

    override fun renderCodeBlock(content: String, language: String?): String =
        "```${language ?: ""}\n$content\n```"

    override fun renderListItem(content: String): String =
        "• $content"

    override fun renderLink(text: String, url: String): String =
        "$text ($url)"

    override fun renderImage(alt: String, url: String): String =
        "[Изображение: $alt] ($url)"

    override fun renderHorizontalRule(): String =
        "---"

    override fun renderBlockquote(content: String): String =
        "> $content"

    override fun wrapDocument(content: String): String =
        content
}