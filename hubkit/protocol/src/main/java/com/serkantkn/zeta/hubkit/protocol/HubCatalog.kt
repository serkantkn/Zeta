package com.serkantkn.zeta.hubkit.protocol

import com.serkantkn.zeta.hubkit.protocol.HubProtocol.Node
import com.serkantkn.zeta.hubkit.protocol.HubProtocol.Prop

/**
 * Every part a hub document may use and what each takes (PLATFORM.md, 17): the one list Zeta's
 * document runtime reads parts by, the hub builder offers them from, and checks are made against.
 * A part's props carry the same names in a document as in [HubNode]s.
 */
object HubCatalog {

    /** What a prop holds, and so how a document writes it and how the builder edits it. */
    enum class Kind {
        /** Words: plain, `@name` from the document's words, `{expr}` written in. */
        WORDS,
        /** A number, or `{expr}`. */
        NUMBER,
        /** true or false, or `{expr}`. */
        FLAG,
        /** An https address, of a picture or of something to play. */
        ADDRESS,
        /** One of [Prop.options]. */
        STYLE,
        /** One of [HubProtocol.Icon]. */
        ICON,
        /** Words written back into the state: `{path}`. */
        BOUND_WORDS,
        /** true or false written back into the state: `{path}`. */
        BOUND_FLAG,
        /** A number written back into the state: `{path}`. */
        BOUND_NUMBER,
        /** A list of {label, value}. */
        CHOICES,
        /** Any value: a list or map, sent to Zeta as JSON. */
        DATA,
        /** Steps to run, or the name of an action. */
        ACTION,
        /** Lines of a long-press menu: a list of {label, do}. */
        MENU
    }

    /** One prop of a part. */
    class PropSpec(val name: String, val kind: Kind, val options: List<String> = emptyList())

    /** Where the builder shelves a part. */
    enum class Shelf { LIST, LAYOUT, INPUT, MEDIA, STATE }

    /** One part: its kind, its props, whether it holds parts of its own, and where it is shelved. */
    class Part(val type: String, val shelf: Shelf, val props: List<PropSpec>, val holds: Boolean = false) {
        fun prop(name: String): PropSpec? = props.firstOrNull { it.name == name }
    }

    /** The prop that each event runs, by the name a document writes it. */
    const val ON_CLICK = "onClick"
    const val ON_LONG_CLICK = "onLongClick"
    const val ON_ACTION = "onAction"
    const val ON_CHANGE = "onChange"
    const val ON_SUBMIT = "onSubmit"
    const val MENU = "menu"

    private fun words(vararg names: String) = names.map { PropSpec(it, Kind.WORDS) }
    private fun action(name: String) = PropSpec(name, Kind.ACTION)

    val parts: List<Part> = listOf(
        // A list and its lines
        Part(Node.SECTION, Shelf.LIST, words(Prop.TITLE, Prop.ACTION_LABEL) + action(ON_ACTION)),
        Part(Node.ITEM, Shelf.LIST, words(Prop.TITLE, Prop.SUBTITLE, Prop.META) + listOf(
            PropSpec(Prop.IMAGE, Kind.ADDRESS), PropSpec(Prop.ROUND, Kind.FLAG), PropSpec(Prop.COUNT, Kind.NUMBER),
            PropSpec(Prop.CHECKED, Kind.BOUND_FLAG), action(ON_CLICK), action(ON_LONG_CLICK), action(ON_CHANGE), PropSpec(MENU, Kind.MENU)
        )),
        Part(Node.TEXT, Shelf.LIST, words(Prop.TEXT) + PropSpec(
            Prop.STYLE, Kind.STYLE,
            listOf(HubProtocol.Style.BODY, HubProtocol.Style.TITLE, HubProtocol.Style.CAPTION, HubProtocol.Style.HEADLINE, HubProtocol.Style.QUOTE)
        )),
        Part(Node.BUTTON, Shelf.LIST, words(Prop.LABEL) + action(ON_CLICK)),
        Part(Node.EMPTY, Shelf.LIST, words(Prop.MESSAGE, Prop.ACTION_LABEL) + action(ON_ACTION)),
        Part(Node.NOTICE, Shelf.LIST, words(Prop.MESSAGE, Prop.ACTION_LABEL) + action(ON_ACTION)),
        Part(Node.LOADING, Shelf.LIST, emptyList()),
        Part(Node.VALUE, Shelf.LIST, words(Prop.TITLE, Prop.VALUE) + action(ON_CLICK)),
        Part(Node.LETTER, Shelf.LIST, words(Prop.TITLE)),

        // Layout
        Part(Node.GROUP, Shelf.LAYOUT, words(Prop.TITLE) + PropSpec(Prop.DIRECTION, Kind.STYLE, listOf("column", "row")), holds = true),
        Part(Node.GRID, Shelf.LAYOUT, listOf(PropSpec(Prop.COLUMNS, Kind.NUMBER)), holds = true),
        Part(Node.STRIP, Shelf.LAYOUT, words(Prop.TITLE), holds = true),
        Part(Node.CARD, Shelf.LAYOUT, words(Prop.TITLE, Prop.SUBTITLE) + listOf(
            PropSpec(Prop.IMAGE, Kind.ADDRESS), PropSpec(Prop.COUNT, Kind.NUMBER), PropSpec(Prop.WIDE, Kind.FLAG),
            action(ON_CLICK), action(ON_LONG_CLICK), PropSpec(MENU, Kind.MENU)
        )),
        Part(Node.BIG_NUMBER, Shelf.LAYOUT, words(Prop.VALUE, Prop.LABEL)),
        Part(Node.PROGRESS, Shelf.LAYOUT, words(Prop.TITLE) + PropSpec(Prop.VALUE, Kind.NUMBER)),

        // Input
        Part(Node.SWITCH, Shelf.INPUT, words(Prop.TITLE, Prop.SUBTITLE) + PropSpec(Prop.CHECKED, Kind.BOUND_FLAG) + action(ON_CHANGE)),
        Part(Node.TEXT_FIELD, Shelf.INPUT, words(Prop.LABEL) + listOf(
            PropSpec(Prop.VALUE, Kind.BOUND_WORDS), PropSpec(Prop.LINES, Kind.NUMBER), action(ON_SUBMIT)
        )),
        Part(Node.SEARCH, Shelf.INPUT, words(Prop.LABEL) + PropSpec(Prop.VALUE, Kind.BOUND_WORDS) + action(ON_SUBMIT)),
        Part(Node.COMPOSER, Shelf.INPUT, words(Prop.LABEL) + PropSpec(Prop.VALUE, Kind.BOUND_WORDS) + action(ON_SUBMIT)),
        Part(Node.CHIPS, Shelf.INPUT, listOf(PropSpec(Prop.VALUE, Kind.BOUND_WORDS), PropSpec(Prop.OPTIONS, Kind.CHOICES), action(ON_CHANGE))),
        Part(Node.CHOICE, Shelf.INPUT, words(Prop.TITLE) + listOf(PropSpec(Prop.VALUE, Kind.BOUND_WORDS), PropSpec(Prop.OPTIONS, Kind.CHOICES), action(ON_CHANGE))),
        Part(Node.SLIDER, Shelf.INPUT, words(Prop.TITLE) + listOf(
            PropSpec(Prop.VALUE, Kind.BOUND_NUMBER), PropSpec(Prop.MIN, Kind.NUMBER), PropSpec(Prop.MAX, Kind.NUMBER),
            PropSpec(Prop.STEP, Kind.NUMBER), action(ON_CHANGE)
        )),
        Part(Node.DATE, Shelf.INPUT, words(Prop.TITLE) + PropSpec(Prop.VALUE, Kind.BOUND_WORDS) + action(ON_CHANGE)),
        Part(Node.TIME, Shelf.INPUT, words(Prop.TITLE) + PropSpec(Prop.VALUE, Kind.BOUND_WORDS) + action(ON_CHANGE)),

        // Rich content
        Part(Node.BUBBLE, Shelf.MEDIA, words(Prop.TEXT, Prop.META) + listOf(PropSpec(Prop.MINE, Kind.FLAG), action(ON_LONG_CLICK), PropSpec(MENU, Kind.MENU))),
        Part(Node.AUDIO, Shelf.MEDIA, words(Prop.TITLE, Prop.SUBTITLE) + PropSpec(Prop.URL, Kind.ADDRESS)),
        Part(Node.PHOTO, Shelf.MEDIA, words(Prop.CAPTION) + PropSpec(Prop.IMAGE, Kind.ADDRESS)),
        Part(Node.VIDEO, Shelf.MEDIA, words(Prop.TITLE) + listOf(PropSpec(Prop.URL, Kind.ADDRESS), PropSpec(Prop.IMAGE, Kind.ADDRESS))),
        Part(Node.ARTICLE, Shelf.MEDIA, words(Prop.TITLE, Prop.BYLINE, Prop.BODY) + PropSpec(Prop.IMAGE, Kind.ADDRESS)),
        Part(Node.CALENDAR, Shelf.MEDIA, listOf(PropSpec(Prop.VALUE, Kind.BOUND_WORDS), PropSpec(Prop.DATA, Kind.DATA), action(ON_CHANGE))),
        Part(Node.MAP, Shelf.MEDIA, words(Prop.TITLE) + listOf(PropSpec(Prop.LAT, Kind.NUMBER), PropSpec(Prop.LON, Kind.NUMBER), PropSpec(Prop.ZOOM, Kind.NUMBER))),
        Part(Node.CHART, Shelf.MEDIA, words(Prop.TITLE) + listOf(PropSpec(Prop.KIND, Kind.STYLE, listOf("bar", "line")), PropSpec(Prop.DATA, Kind.DATA)))
    )

    private val byType = parts.associateBy { it.type }

    fun part(type: String?): Part? = type?.let { byType[it] }

    /** What a page, the hub and a repeated part may say besides their parts. */
    object Repeat {
        /** A list to repeat the part for. */
        const val EACH = "each"
        /** The name each element goes by (default "item"); `index` is its place. */
        const val AS = "as"
        /** What tells the elements apart, so a line keeps its place as the list changes. */
        const val KEY = "key"
        /** Only the elements for which this holds. */
        const val FILTER = "filter"
        /** The elements in the order of this. */
        const val SORT = "sort"
        /** Largest first. */
        const val DESCENDING = "descending"
        /** A [Node.LETTER] before each run that starts with a new letter of this. */
        const val LETTERS = "letters"
        /** Shown only when this holds. */
        const val WHEN = "when"
    }
}
