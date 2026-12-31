package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Language
import com.example.physiotherapy.website.Text
import com.example.physiotherapy.website.Translator
import kotlinx.html.*
import kotlinx.html.stream.appendHTML

/**
 * One page of the site in one language. Its [slug] is its web address: "fees" is shown as /fees/ in French,
 * /en/fees/ in English and /vi/fees/ in Vietnamese. "" is the homepage.
 * Each page is written as index.html in a folder of its own, so no address ends in .html.
 */
class Page(val language: Language, val slug: String, private val content: HTML.() -> Unit) {
    val file: String get() = language.folder + (if (slug.isEmpty()) "" else "$slug/") + "index.html"

    fun render(): String = buildString {
        append("<!DOCTYPE html>\n")
        appendHTML(prettyPrint = false).html {
            lang = language.code
            content()
        }
        append("\n")
    }
}

private val pages = listOf<(Translator) -> Page>(
    ::homePage, ::messagePage, ::physiotherapistPage, ::focusPage, ::firstVisitPage, ::treatmentPage,
    ::questionsPage, ::feesPage, ::contactPage, ::privacyPage,
)

val allPages = Language.entries.flatMap { language -> pages.map { page -> page(Translator(language)) } }

/** The way from the page [slug] back to the site's top folder, where the pictures and scripts are. */
fun rootFrom(language: Language, slug: String) =
    (if (language.folder.isEmpty()) "" else "../") + (if (slug.isEmpty()) "" else "../")

/** A link from the page [from] to the page [to] in the same language. */
private fun linkTo(to: String, from: String) = when {
    from.isEmpty() && to.isEmpty() -> "./"
    from.isEmpty() -> "$to/"
    to.isEmpty() -> "../"
    else -> "../$to/"
}

private class MenuGroup(val title: Text, vararg val links: Pair<Text, String>)

private val menu = listOf(
    MenuGroup(
        Text("Homepage", "Accueil", "Trang chủ"),
        Text("Home", "Page d’accueil", "Trang đầu") to "",
        Text("Message", "Message", "Lời chào") to "message",
        Text("Physiotherapist", "Physiothérapeute", "Chuyên viên vật lý trị liệu") to "physiotherapist",
        Text("Areas of focus", "Domaines d’intérêt", "Lĩnh vực chuyên sâu") to "areas-of-focus",
    ),
    MenuGroup(Text("Customers", "Clientèle", "Khách hàng"), Text("First visit", "Première visite", "Lần khám đầu tiên") to "first-visit"),
    MenuGroup(Text("Services", "Services", "Dịch vụ"), Text("Treatment", "Traitements", "Điều trị") to "treatment"),
    MenuGroup(
        Text("Help", "Aide", "Trợ giúp"),
        Text("Questions", "Questions", "Câu hỏi") to "questions",
        Text("Fees", "Tarifs", "Chi phí") to "fees",
    ),
    MenuGroup(Text("Contact", "Contact", "Liên hệ"), Text("Find us", "Nous trouver", "Tìm phòng khám") to "contact"),
)

private val bookAVisit = Text("Book a visit", "Prendre rendez-vous", "Đặt hẹn")

/** The full public address of a page. */
fun pageAddress(language: Language, slug: String) = Clinic.SITE + language.folder + (if (slug.isEmpty()) "" else "$slug/")

/** Who and where the clinic is, in the form search engines read. Placeholders (email, hours, fees) are left out. */
private fun businessFacts(t: Translator) = """{"@context":"https://schema.org","@type":"MedicalBusiness","@id":"${Clinic.SITE}#clinic",""" +
    """"name":"${t(Clinic.name)}","alternateName":["${Clinic.name.en}","${Clinic.name.fr}"],"url":"${pageAddress(t.language, "")}","image":"${Clinic.SITE}img/marianne.webp",""" +
    """"telephone":"${Clinic.PHONE_LINK.removePrefix("tel:")}","address":{"@type":"PostalAddress","streetAddress":"${Clinic.STREET}","addressLocality":"Montréal","addressRegion":"QC","postalCode":"H9J 3S9","addressCountry":"CA"},"geo":{"@type":"GeoCoordinates","latitude":${Clinic.LATITUDE},"longitude":${Clinic.LONGITUDE}},""" +
    """"employee":{"@type":"Person","name":"${Clinic.PHYSIOTHERAPIST}","jobTitle":"${t("Physiotherapist", "Physiothérapeute", "Chuyên viên vật lý trị liệu")}","url":"${pageAddress(t.language, "physiotherapist")}"}}"""

/** [search] describes the page for claude.ai search; [description] is what search engines show. */
fun HTML.pageHead(t: Translator, slug: String, title: String, description: String, search: String, themeColor: String? = null) = head {
    val root = rootFrom(t.language, slug)
    meta(charset = "utf-8")
    meta(name = "viewport", content = "width=device-width, initial-scale=1")
    title(title)
    meta(name = "claude:search", content = search + t("", " In French.", " In Vietnamese."))
    meta(name = "description", content = description)
    themeColor?.let { meta(name = "theme-color", content = it) }
    meta(name = "keywords", content = Clinic.SEARCH_WORDS)
    // One address for each page, and the same page in the other languages
    link(rel = "canonical", href = pageAddress(t.language, slug))
    for (language in Language.entries) link(rel = "alternate", href = pageAddress(language, slug)) { attributes["hreflang"] = language.code }
    link(rel = "alternate", href = pageAddress(Language.FRENCH, slug)) { attributes["hreflang"] = "x-default" }
    if (slug == "" || slug == "physiotherapist") script(type = "application/ld+json") { unsafe { +businessFacts(t) } }
    link(rel = "icon", href = "${root}img/falcon-icon.svg", type = "image/svg+xml")
    link(rel = "stylesheet", href = "${root}styles.css")
}

fun BODY.skipLink(t: Translator) =
    a(href = "#main", classes = "skip") { +t("Skip to content", "Aller au contenu", "Đến nội dung chính") }

/** The last menu item: a globe and a short code. Screen readers hear the word "language". Each language opens the same page in that language. */
private fun NAV.languageMenu(t: Translator, current: String) = details("langs") {
    attributes["name"] = "menu"
    summary {
        attributes["aria-label"] = t("EN, language", "FR, langue", "VI, ngôn ngữ")
        el("svg", "viewBox" to "0 0 24 24", "aria-hidden" to "true") {
            el("path", "d" to "M12 3a9 9 0 1 0 0 18a9 9 0 0 0 0-18ZM3 12h18M12 3c5 5 5 13 0 18c-5-5-5-13 0-18Z")
        }
        +t("EN", "FR", "VI")
    }
    div {
        for (language in Language.entries) {
            val page = rootFrom(t.language, current) + language.folder + (if (current.isEmpty()) "" else "$current/")
            a(href = page.ifEmpty { "./" }) {
                attributes["lang"] = language.code
                attributes["hreflang"] = language.code
                if (language == t.language) attributes["aria-current"] = "true"
                +language.label
            }
        }
    }
}

fun BODY.siteHeader(t: Translator, current: String) = header("band") {
    a(href = linkTo("", from = current), classes = "logo") {
        falconLogo()
        +t(Clinic.name)
    }
    nav {
        attributes["aria-label"] = t("Main", "Menu principal", "Menu chính")
        id = "menu"
        for (group in menu) {
            details {
                attributes["name"] = "menu"
                if (group.links.any { it.second == current }) classes = setOf("here")
                summary { +t(group.title) }
                div {
                    for ((label, page) in group.links) {
                        a(href = linkTo(page, from = current)) {
                            if (page == current) attributes["aria-current"] = "page"
                            +t(label)
                        }
                    }
                }
            }
        }
        languageMenu(t, current)
    }
    a(href = if (current.isEmpty()) "#book" else "../#book", classes = "btn") { +t(bookAVisit) }
}

fun BODY.siteFooter(t: Translator, current: String) = footer("band") {
    p {
        b { +t(Clinic.name) }
        br
        +t(
            "General information only. It does not replace an assessment by a health professional.",
            "Information générale seulement. Elle ne remplace pas une évaluation par un professionnel ou une professionnelle de la santé.",
            "Chỉ là thông tin chung, không thay thế việc khám của chuyên viên y tế.",
        )
        br
        a(href = linkTo("privacy", from = current)) { +t("Privacy notice", "Avis de confidentialité", "Thông báo về quyền riêng tư") }
    }
    p {
        +t(
            "Sample website: the clinic name, welcome message, email, fees and hours are placeholders.",
            "Site d’exemple\u00A0: le nom de la clinique, le message d’accueil, le courriel, les tarifs et les heures sont fictifs.",
            "Trang web mẫu: tên phòng khám, lời chào, email, chi phí và giờ làm việc chỉ là ví dụ.",
        )
    }
}

/** The page's scripts. The words come first because site.js uses them. */
fun BODY.siteScripts(t: Translator, slug: String, vararg more: String) {
    for (file in listOf("texts.js", "site.js", *more)) script(src = rootFrom(t.language, slug) + file) {}
}

/** The page title over mountains, with the same falcons as the homepage. */
fun MAIN.skyBand(heading: String) = section("top band") {
    div("land") { attributes["aria-hidden"] = "true" }
    falconFlock(count = 5)
    h1 { +heading }
}

/** The layout shared by every page except the homepage and the privacy notice. */
fun subPage(
    t: Translator,
    slug: String,
    title: String,
    heading: String,
    description: String,
    search: String,
    content: MAIN.() -> Unit,
) = Page(t.language, slug) {
    pageHead(t, slug, "$title, ${t(Clinic.name)}", description, search)
    body {
        skipLink(t)
        siteHeader(t, slug)
        main {
            id = "main"
            skyBand(heading)
            content()
            section("ask band") {
                h2 { +t("Ready to get moving?", "On se remet en mouvement?", "Sẵn sàng vận động trở lại?") }
                a(href = "../#book", classes = "btn") { +t(bookAVisit) }
            }
        }
        siteFooter(t, slug)
        siteScripts(t, slug)
    }
}
