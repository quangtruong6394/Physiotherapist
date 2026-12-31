package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun contactPage(t: Translator) = subPage(
    t,
    slug = "contact",
    title = t("Contact", "Contact", "Liên hệ"),
    heading = t("Find us", "Nous trouver", "Tìm phòng khám"),
    description = t(
        "Address, phone, email and opening hours of Falcon Physiotherapy in Montreal.",
        "Adresse, téléphone, courriel et heures d’ouverture de Physiothérapie Falcon à Montréal.",
        "Địa chỉ, điện thoại, email và giờ làm việc của Falcon Physiotherapy ở Montreal.",
    ),
    search = "Contact page of a sample physiotherapy clinic website in Montreal, Canada. Address, phone, email, opening hours and access details. Also: find us, location and hours.",
) {
    section("contact band") {
        div {
            h2 { +t("Visit or call", "Visitez-nous ou appelez", "Đến hoặc gọi điện") }
            address {
                +Clinic.STREET
                br
                +t(Clinic.cityLine)
            }
            p {
                a(href = Clinic.PHONE_LINK) { +Clinic.PHONE }
                br
                a(href = "mailto:${Clinic.EMAIL}") { +Clinic.EMAIL }
            }
            p {
                +t(
                    "Step-free entrance, two accessible parking stalls at the door, and a treatment room on the ground floor.",
                    "Entrée sans marche, deux places de stationnement accessibles à la porte et une salle de traitement au rez-de-chaussée.",
                    "Lối vào không có bậc thềm, hai chỗ đậu xe cho người khuyết tật ngay cửa, và phòng điều trị ở tầng trệt.",
                )
            }
        }
        div {
            h2 { +t("Hours", "Heures d’ouverture", "Giờ làm việc") }
            table("hours") {
                tbody {
                    for ((days, times) in Clinic.hours) {
                        tr {
                            td { +t(days) }
                            td { +t(times) }
                        }
                    }
                }
            }
        }
    }
    section("map band") {
        h2 { +t("Map", "Carte", "Bản đồ") }
        iframe {
            src = mapAddress
            attributes["title"] = t("Map showing the clinic at ", "Carte montrant la clinique au ", "Bản đồ vị trí phòng khám tại ") + Clinic.STREET
            attributes["loading"] = "lazy"
        }
        p {
            a(href = "https://www.google.com/maps/dir/?api=1&destination=${Clinic.LATITUDE},${Clinic.LONGITUDE}", classes = "btn") {
                +t("Get directions", "Obtenir l’itinéraire", "Chỉ đường")
            }
        }
    }
}

/** OpenStreetMap's own embedded map, with a pin on the clinic. */
private const val mapAddress = "https://www.openstreetmap.org/export/embed.html" +
    "?bbox=-73.8755,45.4560,-73.8635,45.4621&layer=mapnik&marker=${Clinic.LATITUDE},${Clinic.LONGITUDE}"
