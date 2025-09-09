package ru.dan_bat.example

import ru.dan_bat.parser.MarkdownRenderer

class HtmlRenderer : MarkdownRenderer {
    override fun renderHeading(content: String, level: Int): String =
        "<h$level>$content</h$level>"

    override fun renderParagraph(content: String): String =
        "<p>$content</p>"

    override fun renderBold(content: String): String =
        "<strong>$content</strong>"

    override fun renderItalic(content: String): String =
        "<em>$content</em>"

    override fun renderCode(content: String): String =
        "<code>$content</code>"

    override fun renderCodeBlock(content: String, language: String?): String =
        "<pre><code${if (language != null) " class=\"language-$language\"" else ""}>$content</code></pre>"

    override fun renderListItem(content: String): String =
        "<li>$content</li>"

    override fun renderLink(text: String, url: String): String =
        "<a href=\"$url\">$text</a>"

    override fun renderImage(alt: String, url: String): String =
        "<img src=\"$url\" alt=\"$alt\" />"

    override fun renderHorizontalRule(): String =
        "<hr />"

    override fun renderBlockquote(content: String): String =
        "<blockquote>$content</blockquote>"

    override fun wrapDocument(content: String): String =
        "<!DOCTYPE html>\n<html>\n<body>\n$content\n</body>\n</html>"
}