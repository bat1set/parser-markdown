package ru.dan_bat.parser

interface MarkdownRenderer {
    fun renderHeading(content: String, level: Int): String
    fun renderParagraph(content: String): String
    fun renderBold(content: String): String
    fun renderItalic(content: String): String
    fun renderCode(content: String): String
    fun renderCodeBlock(content: String, language: String? = null): String
    fun renderListItem(content: String): String
    fun renderLink(text: String, url: String): String
    fun renderImage(alt: String, url: String): String
    fun renderHorizontalRule(): String
    fun renderBlockquote(content: String): String
    fun wrapDocument(content: String): String
}