package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun messagePage(t: Translator) = subPage(
    t,
    slug = "message",
    title = t("Message", "Message", "Lời chào"),
    heading = t("A message from Marianne", "Un message de Marianne", "Lời chào từ Marianne"),
    description = t(
        "A welcome from Marianne at Falcon Physiotherapy in Montreal.",
        "Le mot de bienvenue de Marianne, de Physiothérapie Falcon à Montréal.",
        "Lời chào mừng của Marianne tại Falcon Physiotherapy ở Montreal.",
    ),
    search = "Welcome message page of a sample physiotherapy clinic website in Montreal, Canada. A short note from the physiotherapist, with a link to the physiotherapist page.",
) {
    section("letter band") {
        p { +t("Welcome.", "Bienvenue.", "Xin chào bạn.") }
        p {
            +t(
                "Pain can make ordinary things hard: sleeping, lifting a child, walking the dog, getting through a shift.",
                "La douleur peut compliquer les gestes de tous les jours\u00A0: dormir, prendre un enfant dans ses bras, promener le chien, finir une journée de travail.",
                "Cơn đau có thể khiến những việc bình thường trở nên khó khăn: ngủ, bế con, dắt chó đi dạo, làm hết ca làm việc.",
            )
        }
        p {
            +t(
                "Tell us what you want to get back to, and we will build your plan around it. We explain what we find in plain words, and you decide what happens next.",
                "Dites-nous ce que vous voulez recommencer à faire, et nous bâtirons votre plan en conséquence. Nous vous expliquons nos constats en mots simples, et c’est vous qui décidez de la suite.",
                "Hãy cho chúng tôi biết bạn muốn làm lại được điều gì, và chúng tôi sẽ lập kế hoạch điều trị theo mục tiêu đó. Chúng tôi giải thích kết quả khám bằng lời lẽ dễ hiểu, và bạn là người quyết định bước tiếp theo.",
            )
        }
        p("sign") { +"Marianne" }
        p { a(href = "../physiotherapist/") { +t("Meet Marianne", "Faire connaissance avec Marianne", "Tìm hiểu về Marianne") } }
    }
}
