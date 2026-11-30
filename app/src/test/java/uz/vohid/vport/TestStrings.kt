package uz.vohid.vport

import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

/**
 * Unit testlarda `R.string.*` ID sini `strings.xml` dagi matnga aylantiradi (Android Resources'siz).
 * ID -> nom R sinfidan reflection orqali, nom -> matn esa res/values/strings.xml dan olinadi.
 */
object TestStrings {
    private val idToName: Map<Int, String> =
        R.string::class.java.fields.filter { it.type == Int::class.javaPrimitiveType }.associate { it.getInt(null) to it.name }

    private val nameToText: Map<String, String> by lazy {
        val file = listOf("src/main/res/values/strings.xml", "app/src/main/res/values/strings.xml").map(::File).first { it.exists() }
        val nodes = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(file).getElementsByTagName("string")
        (0 until nodes.length).associate { i ->
            val e = nodes.item(i)
            e.attributes.getNamedItem("name").nodeValue to unescape(e.textContent)
        }
    }

    private fun unescape(s: String) = Regex("""\\(.)""").replace(s) { if (it.groupValues[1] == "n") "\n" else it.groupValues[1] }

    fun get(id: Int): String = nameToText.getValue(idToName.getValue(id))
}
