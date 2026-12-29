package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun firstVisitPage(t: Translator) = subPage(
    t,
    slug = "first-visit",
    title = t("First visit", "Première visite", "Lần khám đầu tiên"),
    heading = t("Your first visit takes an hour", "Votre première visite dure une heure", "Lần khám đầu tiên kéo dài một giờ"),
    description = t(
        "What happens at a first physiotherapy visit, and what to bring.",
        "Le déroulement d’une première visite en physiothérapie, et ce qu’il faut apporter.",
        "Những gì diễn ra ở lần khám vật lý trị liệu đầu tiên, và những thứ cần mang theo.",
    ),
    search = "First visit page of a sample physiotherapy clinic website in Montreal, Canada. A clock shows how the hour is split between talk, test, treat and plan, with a list of what to bring.",
) {
    val talk = t("Talk", "Échange", "Trao đổi")
    val test = t("Test", "Examen", "Kiểm tra")
    val treat = t("Treat", "Soins", "Điều trị")
    val plan = t("Plan", "Plan", "Kế hoạch")
    section("band") {
        div("dial") {
            el("svg", "viewBox" to "0 0 280 280", "role" to "img", "aria-label" to t(
                "One hour as a clock: 15 minutes talk, 15 test, 20 treat, 10 plan",
                "Une heure sur une horloge : 15 minutes d’échange, 15 d’examen, 20 de soins, 10 pour le plan",
                "Một giờ trên mặt đồng hồ: 15 phút trao đổi, 15 phút kiểm tra, 20 phút điều trị, 10 phút lập kế hoạch",
            )) {
                el("circle", "cx" to "140", "cy" to "140", "r" to "138", "class" to "rim")
                el("g", "stroke-width" to "3", "class" to "cut") {
                    el("path", "fill" to "#a9d8f7", "d" to "M140 140V30A110 110 0 0 1 250 140Z")
                    el("path", "fill" to "#f7c928", "d" to "M140 140H250A110 110 0 0 1 140 250Z")
                    el("path", "fill" to "#d3321a", "d" to "M140 140V250A110 110 0 0 1 44.7 85Z")
                    el("path", "fill" to "var(--plan)", "d" to "M140 140 44.7 85A110 110 0 0 1 140 30Z")
                }
                el("g", "text-anchor" to "middle", "font-weight" to "700", "font-size" to "17") {
                    el("g", "fill" to "#10264a") {
                        el("text", "x" to "190", "y" to "96") { +talk }
                        el("text", "x" to "190", "y" to "196") { +test }
                    }
                    el("g", "fill" to "#fff") {
                        el("text", "x" to "82", "y" to "180") { +treat }
                        el("text", "x" to "107", "y" to "78") { +plan }
                    }
                }
                el("g", "text-anchor" to "middle", "font-size" to "14", "class" to "min") {
                    el("text", "x" to "140", "y" to "21") { +"0" }
                    el("text", "x" to "263", "y" to "145") { +"15" }
                    el("text", "x" to "140", "y" to "269") { +"30" }
                    el("text", "x" to "28", "y" to "80") { +"50" }
                }
            }
            ol("hour") {
                li {
                    attributes["style"] = "--c:#a9d8f7"
                    h3 {
                        +"$talk "
                        b { +t("15 min", "15 min", "15 phút") }
                    }
                    p { +t(
                        "What hurts, when it started, and what you want to get back to.",
                        "Ce qui fait mal, depuis quand, et ce que vous voulez recommencer à faire.",
                        "Bạn đau ở đâu, từ khi nào, và muốn làm lại được điều gì.",
                    ) }
                }
                li {
                    attributes["style"] = "--c:#f7c928"
                    h3 {
                        +"$test "
                        b { +t("15 min", "15 min", "15 phút") }
                    }
                    p { +t(
                        "We check movement, strength and nerves, above and below the sore spot.",
                        "Nous vérifions le mouvement, la force et les nerfs, au-dessus et au-dessous de l’endroit douloureux.",
                        "Chúng tôi kiểm tra cử động, sức mạnh cơ và thần kinh, ở trên và dưới chỗ đau.",
                    ) }
                }
                li {
                    attributes["style"] = "--c:#d3321a"
                    h3 {
                        +"$treat "
                        b { +t("20 min", "20 min", "20 phút") }
                    }
                    p { +t(
                        "Hands-on work and your first exercises, once we agree on a plan and you consent to it.",
                        "Thérapie manuelle et premiers exercices, une fois que nous nous entendons sur un plan et que vous y consentez.",
                        "Trị liệu bằng tay và các bài tập đầu tiên, sau khi hai bên thống nhất kế hoạch và bạn đồng ý.",
                    ) }
                }
                li {
                    attributes["style"] = "--c:var(--plan)"
                    h3 {
                        +"$plan "
                        b { +t("10 min", "10 min", "10 phút") }
                    }
                    p { +t(
                        "Your exercises, how many visits we expect, and what they cost.",
                        "Vos exercices, le nombre de visites prévu et leur coût.",
                        "Bài tập của bạn, số lần khám dự kiến và chi phí.",
                    ) }
                }
            }
        }
        p("bring") {
            b { +t("Bring", "Apportez", "Mang theo") }
            +t(
                " your insurance card, a list of medications, any scan reports, and clothes that let us see the joint. You don’t need a doctor’s referral to see a physiotherapist in Quebec, but some insurers ask for a doctor’s note before they pay, and CNESST and SAAQ claims need a prescription.",
                " votre carte d’assurance, la liste de vos médicaments, vos rapports d’imagerie et des vêtements qui laissent voir l’articulation. Au Québec, vous pouvez consulter en physiothérapie sans référence médicale, mais certains assureurs demandent une note du médecin avant de payer, et les demandes à la CNESST et à la SAAQ exigent une ordonnance.",
                " thẻ bảo hiểm, danh sách thuốc đang dùng, kết quả chụp hình nếu có, và quần áo để lộ được vùng khớp cần khám. Ở Quebec, bạn không cần giấy giới thiệu của bác sĩ để khám vật lý trị liệu, nhưng một số hãng bảo hiểm yêu cầu giấy của bác sĩ trước khi chi trả, và hồ sơ CNESST và SAAQ cần có toa chỉ định.",
            )
        }
    }
}
