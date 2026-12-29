package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Translator
import kotlinx.html.*

/** The cards themselves are in texts.js. */
fun treatmentPage(t: Translator) = subPage(
    t,
    slug = "treatment",
    title = t("Treatment", "Traitements", "Điều trị"),
    heading = t("What we treat", "Ce que nous traitons", "Chúng tôi điều trị"),
    description = t(
        "Sports, back, neck, surgery, balance, work and collision injuries treated by physiotherapy in Montreal.",
        "Physiothérapie à Montréal pour les blessures sportives, le dos, le cou, l’équilibre, les suites d’une opération, les accidents du travail et de la route.",
        "Vật lý trị liệu ở Montreal cho chấn thương thể thao, đau lưng, đau cổ, phẫu thuật, thăng bằng, tai nạn lao động và tai nạn xe.",
    ),
    search = "Treatment page of a sample physiotherapy clinic website in Montreal, Canada. Six illustrated cards show the injuries and conditions treated. Also: services page.",
) {
    section("band") {
        div("cases") {
            id = "cases"
        }
    }
}
