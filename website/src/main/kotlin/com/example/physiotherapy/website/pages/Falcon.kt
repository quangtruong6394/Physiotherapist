package com.example.physiotherapy.website.pages

import kotlinx.html.HTMLTag
import kotlinx.html.Tag
import kotlinx.html.visit

/** Any element kotlinx.html has no function for, mainly the parts of an SVG drawing. */
fun Tag.el(name: String, vararg attributes: Pair<String, String>, content: HTMLTag.() -> Unit = {}) {
    HTMLTag(name, consumer, attributes.toMap(), null, inlineTag = false, emptyTag = false).visit(content)
}

private const val VIEW_BOX = "-4 12 95 95"
private const val TILT = "rotate(-38 50 50)"
private const val MIRROR = "matrix(1 0 0 -1 0 100)"
private const val GOLD = "var(--gold)"

private const val WING = "M69 45C74 35 74 26 67 19C57 9 41 4 20 3C27 7 32 11 35 15L30 15C36 19 40 23 42 27L38 28C43 33 45 38 43 46Z"
private const val BODY = "M84 45.5C80 41.5 74 42 69 43.5C60 42.5 50 43 42 45.5L9 43.5C7 48 7 52 9 56.5L42 54.5C50 57 60 57.5 69 56.5C74 58 80 57.5 83 54C85.5 51.5 86 48 84 45.5Z"
private const val WING_PANEL = "M66 38C67 31 65 26 60 22C54 17 47 14 39 12C47 18 52 25 53 38Z"
private const val TAIL_BAND = "M16 43.9L21 44.2C19.5 48 19.5 52 21 55.8L16 56.1C14.5 52 14.5 48 16 43.9Z"
private const val BEAK = "M83.6 45.2C87.6 45.4 90.4 48 89.8 53.2C88.4 51.4 86.8 51.1 84.8 51.3C85.2 49 84.8 47 83.6 45.2Z"

private fun Tag.path(d: String, vararg attributes: Pair<String, String>) = el("path", "d" to d, *attributes)

private fun Tag.eye() = el("circle", "cx" to "79", "cy" to "47", "r" to "1.5", "fill" to GOLD)

/** The logo in the header. */
fun Tag.falconLogo() = el("svg", "viewBox" to VIEW_BOX, "aria-hidden" to "true") {
    el("g", "transform" to TILT) {
        el("g", "fill" to "currentColor") {
            path(WING)
            path(WING, "transform" to MIRROR)
            path(BODY)
        }
        el("g", "fill" to GOLD) {
            path(WING_PANEL)
            path(WING_PANEL, "transform" to MIRROR)
            path(TAIL_BAND)
            path(BEAK)
        }
        eye()
    }
}

/** The falcons that cross the sky at the top of every page. styles.css sets each one's size, height, timing and colours. */
fun Tag.falconFlock(count: Int) = el("div", "class" to "flock", "aria-hidden" to "true") {
    el("svg", "width" to "0", "height" to "0") {
        el("symbol", "id" to "falcon", "viewBox" to VIEW_BOX) {
            el("g", "transform" to TILT, "fill" to "currentColor") {
                el("g", "class" to "wings") {
                    path(WING)
                    path(WING, "transform" to MIRROR)
                    path(WING_PANEL, "fill" to GOLD)
                    path(WING_PANEL, "transform" to MIRROR, "fill" to GOLD)
                }
                path(BODY)
                path(TAIL_BAND, "fill" to GOLD)
                path(BEAK, "fill" to GOLD)
                eye()
            }
        }
    }
    repeat(count) {
        el("svg", "class" to "bird") { el("use", "href" to "#falcon") }
    }
}
