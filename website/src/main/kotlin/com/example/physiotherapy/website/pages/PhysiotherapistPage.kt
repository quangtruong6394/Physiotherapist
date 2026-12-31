package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun physiotherapistPage(t: Translator) = subPage(
    t,
    slug = "physiotherapist",
    title = Clinic.PHYSIOTHERAPIST + t(", Physiotherapist", ", physiothérapeute", ", chuyên viên vật lý trị liệu"),
    heading = t("Your physiotherapist", "Votre physiothérapeute", "Chuyên viên vật lý trị liệu của bạn"),
    description = t(
        "Meet Marianne Truong, physiotherapist at Falcon Physiotherapy in Montreal.",
        "Voici Marianne Truong, physiothérapeute chez Physiothérapie Falcon à Montréal.",
        "Giới thiệu Marianne Truong, chuyên viên vật lý trị liệu tại Falcon Physiotherapy ở Montreal.",
    ),
    search = "Physiotherapist page of a sample physiotherapy clinic website in Montreal, Canada. Shows a portrait and areas of focus and languages spoken, with a highlighted blank for the permit number. Also: staff profile, about page.",
) {
    val toBeAdded = t("To be added", "À ajouter", "Sẽ bổ sung")
    section("person band") {
        figure {
            img(
                src = rootFrom(t.language, "physiotherapist") + "img/marianne.webp",
                alt = t(
                    "Marianne, smiling, with long dark hair and a black shirt",
                    "Marianne, sourire aux lèvres, cheveux longs et foncés, chandail noir",
                    "Marianne mỉm cười, tóc dài sẫm màu, mặc áo đen",
                ),
            ) {
                attributes["width"] = "600"
                attributes["height"] = "600"
            }
        }
        div {
            h2 { +Clinic.PHYSIOTHERAPIST }
            p("lead") { +t("Physiotherapist", "Physiothérapeute", "Chuyên viên vật lý trị liệu") }
            el("dl") {
                // A line without an answer yet shows a highlighted "To be added"
                val focus = t("Areas of focus", "Domaines d’intérêt", "Lĩnh vực chuyên sâu")
                for ((label, answer) in listOf(
                    t("OPPQ permit number", "Numéro de permis de l’OPPQ", "Số giấy phép OPPQ") to null,
                    focus to
                        t(
                            "Sports injuries, back pain, recovery after surgery",
                            "Blessures sportives, maux de dos, récupération après une opération",
                            "Chấn thương thể thao, đau lưng, phục hồi sau phẫu thuật",
                        ),
                    t("Languages", "Langues", "Ngôn ngữ") to
                        t("French, English, Vietnamese", "Français, anglais, vietnamien", "Tiếng Pháp, tiếng Anh, tiếng Việt"),
                )) {
                    el("div") {
                        el("dt") { +label }
                        el("dd") {
                            when {
                                answer == null -> el("mark") { +toBeAdded }
                                label == focus -> el("a", "href" to "../areas-of-focus/") {
                                    el("span", "class" to "long") { +answer }
                                    // Narrow screens show this one, so it fits beside its label
                                    el("span", "class" to "short") {
                                        +t("Sports, back, post-surgery", "Sport, dos, postopératoire", "Thể thao, lưng, hậu phẫu")
                                    }
                                }
                                else -> +answer
                            }
                        }
                    }
                }
            }
            p {
                +t(
                    "Physiotherapists in the province must be members of the Ordre professionnel de la physiothérapie du Québec (OPPQ). You can check that someone is a member in good standing at ",
                    "Dans la province, les physiothérapeutes doivent être membres de l’Ordre professionnel de la physiothérapie du Québec (OPPQ). Vous pouvez vérifier qu’une personne est membre en règle sur ",
                    "Chuyên viên vật lý trị liệu trong tỉnh bang phải là thành viên của Ordre professionnel de la physiothérapie du Québec (OPPQ, hội nghề nghiệp vật lý trị liệu Quebec). Bạn có thể kiểm tra tư cách thành viên của họ tại ",
                )
                a(href = t("https://oppq.qc.ca/en/", "https://oppq.qc.ca/", "https://oppq.qc.ca/en/")) { +"oppq.qc.ca" }
                +"."
            }
            p { a(href = "../message/") { +t("Read Marianne’s message", "Lire le message de Marianne", "Đọc lời chào của Marianne") } }
        }
    }
}
