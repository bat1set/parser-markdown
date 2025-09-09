package ru.dan_bat.parser

data class MarkdownElement(
    val type: ElementType,
    val content: String,
    val level: Int = 0,
    val attributes: Map<String, String> = emptyMap()
)
