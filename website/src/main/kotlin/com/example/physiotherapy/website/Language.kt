package com.example.physiotherapy.website

/** The site's languages, in the order the switch shows them. French is in the top folder, so the site opens in French. */
enum class Language(val code: String, val folder: String, val label: String) {
    FRENCH("fr-CA", "", "Français"),
    ENGLISH("en-CA", "en/", "English"),
    VIETNAMESE("vi", "vi/", "Tiếng Việt"),
}

/** The same words in each language. */
data class Text(val en: String, val fr: String, val vi: String)

/** Picks the words for one language: `t("Hello", "Bonjour", "Xin chào")`. */
class Translator(val language: Language) {
    operator fun invoke(en: String, fr: String, vi: String): String = when (language) {
        Language.ENGLISH -> en
        Language.FRENCH -> fr
        Language.VIETNAMESE -> vi
    }

    operator fun invoke(text: Text): String = invoke(text.en, text.fr, text.vi)
}
