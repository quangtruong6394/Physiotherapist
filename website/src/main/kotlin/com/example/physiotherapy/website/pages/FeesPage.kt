package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun feesPage(t: Translator) = subPage(
    t,
    slug = "fees",
    title = t("Fees", "Tarifs", "Chi phí"),
    heading = t("What it costs, before and after insurance", "Le coût, avant et après l’assurance", "Chi phí trước và sau khi có bảo hiểm"),
    description = t(
        "Physiotherapy fees, and a calculator for your share after insurance.",
        "Les tarifs de physiothérapie et un calculateur de votre part après l’assurance.",
        "Chi phí vật lý trị liệu và công cụ tính phần bạn phải trả sau khi có bảo hiểm.",
    ),
    search = "Fees page of a sample physiotherapy clinic website in Montreal, Canada. A price list and a calculator that estimates the visitor's share after insurance. Also: price list, cost estimator.",
) {
    section("fees band") {
        div {
            table {
                thead {
                    tr {
                        th { +t("Visit", "Visite", "Loại khám") }
                        th { +t("Length", "Durée", "Thời gian") }
                        th { +t("Fee", "Tarif", "Chi phí") }
                    }
                }
                tbody {
                    for (fee in Clinic.fees) {
                        tr {
                            td { +t(fee.visit) }
                            td { +t(fee.length) }
                            td { +t(fee.price) }
                        }
                    }
                }
            }
            p {
                +t(
                    "Physiotherapy is exempt from GST and QST. We can bill most extended health plans directly, so you pay only your share on the day. Hurt at work or in a collision? Tell us when you book, because CNESST and SAAQ claims follow their own steps and need a prescription.",
                    "La physiothérapie est exonérée de la TPS et de la TVQ. Nous pouvons facturer directement la plupart des assurances privées\u00A0: vous ne payez que votre part le jour même. Blessure au travail ou accident de la route? Dites-le-nous en prenant rendez-vous, car les demandes à la CNESST et à la SAAQ suivent leurs propres étapes et exigent une ordonnance.",
                    "Vật lý trị liệu được miễn thuế GST và QST. Chúng tôi có thể tính tiền trực tiếp với phần lớn các hãng bảo hiểm sức khỏe tư nhân, nên bạn chỉ trả phần của mình vào ngày khám. Bị thương khi làm việc hoặc do tai nạn xe? Hãy cho chúng tôi biết khi đặt hẹn, vì hồ sơ CNESST và SAAQ có thủ tục riêng và cần toa chỉ định.",
                )
            }
        }
        form(classes = "calc") {
            id = "calc"
            h3 { +t("Estimate your share", "Estimez votre part", "Ước tính phần bạn trả") }
            label {
                attributes["for"] = "visits"
                +t("Visits, including the first ", "Visites, y compris la première ", "Số lần khám, kể cả lần đầu ")
                el("output", "id" to "visitsOut", "for" to "visits") { +"6" }
            }
            el("input", "type" to "range", "id" to "visits", "min" to "1", "max" to "12", "value" to "6")
            label {
                attributes["for"] = "cover"
                +t("Your plan pays", "Votre régime paie", "Bảo hiểm của bạn trả")
            }
            select {
                id = "cover"
                option {
                    attributes["value"] = "0"
                    +t("Nothing, I have no plan", "Rien, je n’ai pas d’assurance", "Không trả, tôi không có bảo hiểm")
                }
                for (percent in listOf(50, 70, 80, 90, 100)) {
                    option {
                        attributes["value"] = "$percent"
                        if (percent == 80) attributes["selected"] = ""
                        +t("$percent%", "$percent\u00A0%", "$percent%")
                    }
                }
            }
            label {
                attributes["for"] = "max"
                +t("Physiotherapy money left in your plan this year", "Montant restant pour la physiothérapie cette année", "Số tiền bảo hiểm còn lại cho vật lý trị liệu năm nay")
            }
            span("money") {
                el("input", "type" to "number", "id" to "max", "min" to "0", "max" to "10000", "step" to "50", "value" to "500", "inputmode" to "numeric")
            }
            div("bar") {
                attributes["aria-hidden"] = "true"
                el("i", "id" to "barPlan")
                el("i", "id" to "barYou")
            }
            el("dl", "aria-live" to "polite") {
                el("div") {
                    el("dt") { +t("Plan pays", "Le régime paie", "Bảo hiểm trả") }
                    el("dd", "id" to "planPays") { +t("\$500", "500\u00A0\$", "\$500") }
                }
                el("div") {
                    el("dt") { +t("You pay", "Vous payez", "Bạn trả") }
                    el("dd", "id" to "youPay") { +t("\$145", "145\u00A0\$", "\$145") }
                }
            }
            p {
                id = "calcNote"
            }
        }
    }
}
