package ru.dan_bat.parser

class MarkdownParser {

    fun parse(markdown: String): List<MarkdownElement> {
        val lines = markdown.split("\n")
        val elements = mutableListOf<MarkdownElement>()
        var i = 0

        while (i < lines.size) {
            val line = lines[i]

            when {
                // Пустая строка
                line.isBlank() -> {
                    i++
                    continue
                }

                // Заголовки
                line.startsWith("#") -> {
                    val level = line.takeWhile { it == '#' }.length
                    val content = line.drop(level).trim()
                    elements.add(MarkdownElement(ElementType.HEADING, content, level))
                }

                // Горизонтальная линия
                line.trim().matches(Regex("^-{3,}$|^\\*{3,}$|^_{3,}$")) -> {
                    elements.add(MarkdownElement(ElementType.HORIZONTAL_RULE, ""))
                }

                // Блок кода
                line.trim().startsWith("```") -> {
                    val language = line.trim().substring(3).ifBlank { null }
                    val codeBlock = StringBuilder()
                    i++

                    while (i < lines.size && !lines[i].trim().startsWith("```")) {
                        codeBlock.append(lines[i]).append("\n")
                        i++
                    }

                    val attributes = if (language != null) mapOf("language" to language) else emptyMap()
                    elements.add(MarkdownElement(ElementType.CODE_BLOCK, codeBlock.toString().trimEnd(), 0, attributes))
                }

                // Цитата
                line.trim().startsWith(">") -> {
                    val content = line.trim().substring(1).trim()
                    elements.add(MarkdownElement(ElementType.BLOCKQUOTE, content))
                }

                // Список
                line.trim().matches(Regex("^[*\\-+]\\s+.+")) -> {
                    val content = line.trim().substring(2)
                    elements.add(MarkdownElement(ElementType.LIST_ITEM, content))
                }

                // Нумерованный список
                line.trim().matches(Regex("^\\d+\\.\\s+.+")) -> {
                    val content = line.trim().substringAfter(". ")
                    elements.add(MarkdownElement(ElementType.LIST_ITEM, content))
                }

                // Обычный параграф
                else -> {
                    elements.add(MarkdownElement(ElementType.PARAGRAPH, line))
                }
            }

            i++
        }

        return elements
    }

    private fun parseInlineElements(text: String, renderer: MarkdownRenderer): String {
        var result = text

        // Жирный текст **text** или __text__
        result = result.replace(Regex("\\*\\*(.*?)\\*\\*")) { matchResult ->
            renderer.renderBold(matchResult.groupValues[1])
        }
        result = result.replace(Regex("__(.*?)__")) { matchResult ->
            renderer.renderBold(matchResult.groupValues[1])
        }

        // Курсив *text* или _text_
        result = result.replace(Regex("(?<!\\*)\\*([^*]+?)\\*(?!\\*)")) { matchResult ->
            renderer.renderItalic(matchResult.groupValues[1])
        }
        result = result.replace(Regex("(?<!_)_([^_]+?)_(?!_)")) { matchResult ->
            renderer.renderItalic(matchResult.groupValues[1])
        }

        // Инлайн код `code`
        result = result.replace(Regex("`([^`]+?)`")) { matchResult ->
            renderer.renderCode(matchResult.groupValues[1])
        }

        // Ссылки [text](url)
        result = result.replace(Regex("\\[([^\\]]+?)\\]\\(([^)]+?)\\)")) { matchResult ->
            renderer.renderLink(matchResult.groupValues[1], matchResult.groupValues[2])
        }

        // Изображения ![alt](url)
        result = result.replace(Regex("!\\[([^\\]]*?)\\]\\(([^)]+?)\\)")) { matchResult ->
            renderer.renderImage(matchResult.groupValues[1], matchResult.groupValues[2])
        }

        return result
    }

    fun render(elements: List<MarkdownElement>, renderer: MarkdownRenderer): String {
        val content = StringBuilder()

        for (element in elements) {
            val processedContent = parseInlineElements(element.content, renderer)

            when (element.type) {
                ElementType.HEADING -> {
                    content.append(renderer.renderHeading(processedContent, element.level)).append("\n")
                }
                ElementType.PARAGRAPH -> {
                    content.append(renderer.renderParagraph(processedContent)).append("\n")
                }
                ElementType.CODE_BLOCK -> {
                    val language = element.attributes["language"]
                    content.append(renderer.renderCodeBlock(element.content, language)).append("\n")
                }
                ElementType.BLOCKQUOTE -> {
                    content.append(renderer.renderBlockquote(processedContent)).append("\n")
                }
                ElementType.LIST_ITEM -> {
                    content.append(renderer.renderListItem(processedContent)).append("\n")
                }
                ElementType.HORIZONTAL_RULE -> {
                    content.append(renderer.renderHorizontalRule()).append("\n")
                }
                else -> {
                    content.append(renderer.renderParagraph(processedContent)).append("\n")
                }
            }
        }

        return renderer.wrapDocument(content.toString())
    }

}