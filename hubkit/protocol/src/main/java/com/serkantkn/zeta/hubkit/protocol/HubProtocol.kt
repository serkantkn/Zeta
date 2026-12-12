package com.serkantkn.zeta.hubkit.protocol

/**
 * The names Zeta and a hub app agree on. Version [VERSION] of the protocol; a name is never given
 * a new meaning, only added (PLATFORM.md, "Sürümleme").
 */
object HubProtocol {
    /** The protocol this build speaks. */
    const val VERSION = 1

    /** The action a hub app's service answers. */
    const val ACTION_HUB = "com.serkantkn.zeta.action.HUB"

    /** Service meta-data: the protocol version the hub was written for. */
    const val META_PROTOCOL = "com.serkantkn.zeta.hub.protocol"

    /** Service meta-data: whether the hub is made for a television too (not used before TV support). */
    const val META_TELEVISION = "com.serkantkn.zeta.hub.television"

    /** The kinds of [HubNode]. */
    object Node {
        /** The root: [Prop.TITLE]; children are pages, a bar, a live tile, a takeover and open sub-pages. */
        const val HUB = "hub"
        /** One heading's page: [Prop.TITLE] is the heading. */
        const val PAGE = "page"
        /** What stands in for the pages while it is there (a sign-in, an explanation). */
        const val TAKEOVER = "takeover"
        /** A page opened over the hub, last on top: [Prop.TITLE]. Back sends [Event.BACK] with its key. */
        const val SUB_PAGE = "subpage"
        /** The commands at the bottom: actions and menu items. */
        const val BAR = "bar"
        /** A command with a glyph: [Prop.LABEL], [Prop.ICON]. */
        const val ACTION = "action"
        /** A command in the bar's menu: [Prop.LABEL]. */
        const val MENU_ITEM = "menu"
        /** What the hub's tile and its line in the list say: [Prop.COUNT], [Prop.LINE], [Prop.TITLE]. */
        const val LIVE_TILE = "tile"

        /** A heading over a part of a page: [Prop.TITLE], optionally [Prop.ACTION_LABEL]. */
        const val SECTION = "section"
        /** A line of a list: [Prop.TITLE], [Prop.SUBTITLE], [Prop.META], [Prop.IMAGE], [Prop.COUNT]. */
        const val ITEM = "item"
        /** Words: [Prop.TEXT] in [Prop.STYLE]. */
        const val TEXT = "text"
        /** A button: [Prop.LABEL]. */
        const val BUTTON = "button"
        /** Nothing here yet: [Prop.MESSAGE], optionally [Prop.ACTION_LABEL]. */
        const val EMPTY = "empty"
        /** A word to the person, in a line: [Prop.MESSAGE], optionally [Prop.ACTION_LABEL]. */
        const val NOTICE = "notice"
        /** Still coming. */
        const val LOADING = "loading"
        /** A switch: [Prop.TITLE], [Prop.SUBTITLE], [Prop.CHECKED]. */
        const val SWITCH = "switch"
        /** A setting and its value: [Prop.TITLE], [Prop.VALUE]. */
        const val VALUE = "value"
        /**
         * A box to write in: [Prop.LABEL] while it is empty, [Prop.VALUE] the words in it. Sends
         * [Event.TEXT] as the words change and, with [Prop.SUBMITS], [Event.SUBMIT] when they are sent.
         */
        const val TEXT_FIELD = "textField"

        // Layout (PLATFORM.md 17.3, B)
        /** Parts side by side ([Prop.DIRECTION] "row") or under one another, under a [Prop.TITLE]. */
        const val GROUP = "group"
        /** Cards in [Prop.COLUMNS] columns (twice as many on a tablet). */
        const val GRID = "grid"
        /** Cards in a row that scrolls sideways, under a [Prop.TITLE]. */
        const val STRIP = "strip"
        /** A picture with words under it: [Prop.IMAGE], [Prop.TITLE], [Prop.SUBTITLE], [Prop.COUNT], [Prop.WIDE]. */
        const val CARD = "card"
        /** One enormous number: [Prop.VALUE], with [Prop.LABEL] under it. */
        const val BIG_NUMBER = "bigNumber"
        /** A choice of short words in a row: [Prop.OPTIONS], [Prop.VALUE] the chosen; sends [Event.TEXT]. */
        const val CHIPS = "chips"
        /** A search box: as [TEXT_FIELD], drawn as a search. */
        const val SEARCH = "search"
        /** A letter heading a run of a list; touched, the letters to jump to: [Prop.TITLE]. */
        const val LETTER = "letter"
        /** How far something has gone: [Prop.VALUE] from 0 to 1, [Prop.TITLE]. */
        const val PROGRESS = "progress"

        // Input (C)
        /** A box to write a message in, with a send glyph: as [TEXT_FIELD]. */
        const val COMPOSER = "composer"
        /** A number on a slider: [Prop.TITLE], [Prop.VALUE], [Prop.MIN], [Prop.MAX], [Prop.STEP]; sends [Event.NUMBER]. */
        const val SLIDER = "slider"
        /** One of a list, picked in a box that opens: [Prop.TITLE], [Prop.OPTIONS], [Prop.VALUE]; sends [Event.TEXT]. */
        const val CHOICE = "choice"
        /** A date: [Prop.TITLE], [Prop.VALUE] as yyyy-MM-dd; sends [Event.TEXT]. */
        const val DATE = "date"
        /** A time of day: [Prop.TITLE], [Prop.VALUE] as HH:mm; sends [Event.TEXT]. */
        const val TIME = "time"

        // Rich content (D)
        /** A message in a conversation: [Prop.TEXT], [Prop.META], [Prop.MINE]. */
        const val BUBBLE = "bubble"
        /** Something to listen to: [Prop.URL] (https), [Prop.TITLE], [Prop.SUBTITLE]. */
        const val AUDIO = "audio"
        /** A picture across the page, opened whole when touched: [Prop.IMAGE], [Prop.CAPTION]. */
        const val PHOTO = "photo"
        /** Something to watch: [Prop.URL] (https), [Prop.IMAGE] before it plays, [Prop.TITLE]. */
        const val VIDEO = "video"
        /** A piece to read: [Prop.TITLE], [Prop.BYLINE], [Prop.IMAGE], [Prop.BODY] in paragraphs. */
        const val ARTICLE = "article"
        /** A month: [Prop.VALUE] the chosen day (yyyy-MM-dd), [Prop.DATA] the days marked; sends [Event.TEXT]. */
        const val CALENDAR = "calendar"
        /** A place: [Prop.LAT], [Prop.LON], [Prop.ZOOM], [Prop.TITLE]; touched, it opens in the maps hub. */
        const val MAP = "map"
        /** Numbers drawn: [Prop.KIND] "bar" or "line", [Prop.DATA] a list of {label, value}, [Prop.TITLE]. */
        const val CHART = "chart"

        /** The kinds this version knows, with their own versions: what Zeta announces in [Host.COMPONENTS]. */
        val V1: Map<String, Int> = listOf(
            HUB, PAGE, TAKEOVER, SUB_PAGE, BAR, ACTION, MENU_ITEM, LIVE_TILE,
            SECTION, ITEM, TEXT, BUTTON, EMPTY, NOTICE, LOADING, SWITCH, VALUE, TEXT_FIELD,
            GROUP, GRID, STRIP, CARD, BIG_NUMBER, CHIPS, SEARCH, LETTER, PROGRESS,
            COMPOSER, SLIDER, CHOICE, DATE, TIME,
            BUBBLE, AUDIO, PHOTO, VIDEO, ARTICLE, CALENDAR, MAP, CHART
        ).associateWith { 1 }
    }

    /** The names of a node's [HubNode.props]. */
    object Prop {
        const val TITLE = "title"
        const val SUBTITLE = "subtitle"
        const val META = "meta"
        /** A picture: a content:// address the hub app has let Zeta read, or https://. */
        const val IMAGE = "image"
        const val COUNT = "count"
        const val TEXT = "text"
        /** [Style] of a [Node.TEXT]. */
        const val STYLE = "style"
        const val LABEL = "label"
        /** One of [Icon]. */
        const val ICON = "icon"
        const val MESSAGE = "message"
        const val ACTION_LABEL = "actionLabel"
        const val CHECKED = "checked"
        const val VALUE = "value"
        /** The live tile's line under the hub's name in Aura, and its tile's back. */
        const val LINE = "line"
        /** The node answers a touch. */
        const val CLICKABLE = "clickable"
        /** The node answers a long press. */
        const val LONG_CLICKABLE = "longClickable"
        /** Touching it opens a sub-page: in Aura its words fly up to become the page's title. */
        const val OPENS = "opens"
        /** The image is a person or a round thing. */
        const val ROUND = "round"
        /** A [Node.TEXT_FIELD]'s words are sent with the keyboard's send key. */
        const val SUBMITS = "submits"
        /** JSON: a list of {label, value} to choose from. */
        const val OPTIONS = "options"
        /** JSON: what a [Node.CHART] draws, or the days a [Node.CALENDAR] marks. */
        const val DATA = "data"
        /** Double. */
        const val MIN = "min"
        /** Double. */
        const val MAX = "max"
        /** Double. */
        const val STEP = "step"
        /** Int: how many lines a box to write in shows. */
        const val LINES = "lines"
        /** Int. */
        const val COLUMNS = "columns"
        /** "row" or "column". */
        const val DIRECTION = "direction"
        /** A card twice as wide. */
        const val WIDE = "wide"
        /** A message the person sent. */
        const val MINE = "mine"
        const val URL = "url"
        const val CAPTION = "caption"
        const val BODY = "body"
        const val BYLINE = "byline"
        /** Double. */
        const val LAT = "lat"
        /** Double. */
        const val LON = "lon"
        /** Double. */
        const val ZOOM = "zoom"
        const val KIND = "kind"
        /** The line can be ticked: [CHECKED] says whether it is; touching it sends [Event.TOGGLE]. */
        const val CHECKABLE = "checkable"
        /** A page that is pulled down to be refreshed sends [Event.REFRESH]. */
        const val REFRESHABLE = "refreshable"
        /** The page is being refreshed. */
        const val REFRESHING = "refreshing"
        /** A picture (https) behind the whole hub. */
        const val BACKGROUND = "background"
        /** The key of the page the hub opens on. */
        const val START_PAGE = "startPage"
        /** A live tile's lines, which take turns (JSON list), and its picture. */
        const val LINES_TURNING = "turning"
    }

    /** How a [Node.TEXT] reads. */
    object Style {
        const val TITLE = "title"
        const val BODY = "body"
        const val CAPTION = "caption"
        /** Words set large and light, as a page's own heading. */
        const val HEADLINE = "headline"
        /** Words set off, with the accent beside them. */
        const val QUOTE = "quote"
    }

    /** The glyphs a command may have; Zeta draws them in its own set. */
    object Icon {
        const val ADD = "add"
        const val REFRESH = "refresh"
        const val SEARCH = "search"
        const val EDIT = "edit"
        const val DELETE = "delete"
        const val SHARE = "share"
        const val SETTINGS = "settings"
        const val CHECK = "check"
        const val CLOSE = "close"
        const val STAR = "star"
        const val PLAY = "play"
        const val PAUSE = "pause"
        const val NEXT = "next"
        const val PREVIOUS = "previous"
        const val SEND = "send"
        const val FILTER = "filter"
        const val SORT = "sort"
        const val PIN = "pin"
        const val CALENDAR = "calendar"
        const val MAP = "map"
    }

    /** The [android.os.Bundle] Zeta sends with [IZetaHub.hello]. */
    object Host {
        /** Int: the protocol Zeta speaks. */
        const val PROTOCOL = "protocol"
        /** Bundle: node kind to its version, for every kind Zeta can draw. */
        const val COMPONENTS = "components"
        /** String: "phone" or "tablet". */
        const val FORM_FACTOR = "formFactor"
        /** String: "aura", "mosaic" or "panorama" - for the hub to know, not to draw by. */
        const val LAYOUT = "layout"
        /** String: a BCP 47 language tag. */
        const val LOCALE = "locale"
        /** Boolean: the dark theme. */
        const val DARK = "dark"
        /** Int: the accent colour, ARGB. */
        const val ACCENT = "accent"
    }

    /** The [android.os.Bundle] Zeta sends with [IZetaHub.event]. */
    object Event {
        /** String: what happened, one of the kinds below. */
        const val KIND = "kind"
        /** String: the node it happened to. */
        const val KEY = "key"
        /** Boolean: a switch's new state. */
        const val CHECKED = "checked"
        /** Int: the page now in front. */
        const val INDEX = "index"
        /** Boolean: for [VISIBLE]. */
        const val SHOWN = "shown"
        /** String: a [Node.TEXT_FIELD]'s words, for [TEXT]. */
        const val VALUE = "value"
        /** Double: for [NUMBER]. */
        const val AMOUNT = "amount"
        /** String: for [ANSWER], the question's [Command.ID]. */
        const val ID = "id"
        /** Boolean: for [ANSWER], whether the person said yes. */
        const val YES = "yes"

        const val CLICK = "click"
        const val LONG_CLICK = "longClick"
        const val TOGGLE = "toggle"
        /** The secondary action of a section, an empty page or a notice. */
        const val ACTION = "action"
        const val PAGE = "page"
        /** Back on an open sub-page ([KEY] is the sub-page's). */
        const val BACK = "back"
        /** The hub came into view or went out of it. */
        const val VISIBLE = "visible"
        /** A [Node.TEXT_FIELD]'s words changed ([VALUE]). */
        const val TEXT = "text"
        /** A [Node.TEXT_FIELD]'s words were sent. */
        const val SUBMIT = "submit"
        /** A slider moved ([AMOUNT]). */
        const val NUMBER = "number"
        /** A page was pulled down to be refreshed ([KEY] is the page's). */
        const val REFRESH = "refresh"
        /** The answer to a [Command.ASK]: [ID], [YES]. */
        const val ANSWER = "answer"
    }

    /**
     * Writing a live tile while the hub is closed: `ContentResolver.call` on Zeta's provider at
     * [AUTHORITY_SUFFIX] after Zeta's package name, method [METHOD], arg the hub service's class name.
     */
    object Tile {
        const val AUTHORITY_SUFFIX = ".hubtiles"
        const val METHOD = "tile"
        /** Int. */
        const val COUNT = "count"
        /** String. */
        const val LINE = "line"
        /** String. */
        const val TITLE = "title"
        /** Boolean, in the answer: whether Zeta took it. */
        const val OK = "ok"
    }

    /** The [android.os.Bundle] a hub app sends with [IZetaHost.command]. */
    object Command {
        const val KIND = "kind"
        const val TEXT = "text"
        const val URL = "url"
        const val TITLE = "title"
        /** The words of the button that agrees. */
        const val YES = "yes"
        /** The words of the button that declines. */
        const val NO = "no"
        /** What the answer is sent back with. */
        const val ID = "id"

        /** A short note at the top of the screen: [TEXT]. */
        const val TOAST = "toast"
        /** A page on the web, in Zeta's internet hub: [URL], https only. */
        const val OPEN_URL = "openUrl"
        /** The system's share sheet: [TEXT]. */
        const val SHARE = "share"
        /** Close the hub, as Back on its first page would. */
        const val CLOSE_HUB = "closeHub"
        /** A question: [TITLE], [TEXT], [YES], [NO]; answered with [Event.ANSWER] and [ID]. */
        const val ASK = "ask"
    }
}
