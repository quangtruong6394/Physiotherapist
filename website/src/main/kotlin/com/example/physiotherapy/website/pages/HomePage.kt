package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

/** The form sends English option values, so the clinic reads every request in one language. */
fun homePage(t: Translator) = Page(t.language, "") {
    val root = rootFrom(t.language, "")
    pageHead(
        t,
        slug = "",
        title = "${t(Clinic.name)} ${t(Clinic.city)} | ${Clinic.PHYSIOTHERAPIST}, ${t("physiotherapist", "physiothérapeute", "vật lý trị liệu")}",
        description = t(
            "Physiotherapy in Montreal for back, neck, knee, shoulder and sports injuries. See how each joint is treated and ask for a visit. No referral needed.",
            "Physiothérapie à Montréal pour le dos, le cou, le genou, l’épaule et les blessures sportives. Voyez comment chaque articulation est traitée et demandez un rendez-vous. Aucune référence requise.",
            "Vật lý trị liệu ở Montreal cho lưng, cổ, đầu gối, vai và chấn thương thể thao. Xem cách điều trị từng khớp và gửi yêu cầu đặt hẹn. Không cần giấy giới thiệu.",
        ),
        search = "Home page of a sample physiotherapy clinic website in Montreal, Canada. Visitors tap a joint on an animated 3D sporty woman to see the movement and how that area is treated, then fill in a booking request. Illustrated Rockies and canola fields that turn from day to dusk. Also: physio clinic landing page.",
        themeColor = "#a9d8f7",
    )
    body {
        skipLink(t)
        siteHeader(t, "")
        main {
            id = "main"
            section("hero band") {
                id = "top"
                div("cloud") {
                    attributes["aria-hidden"] = "true"
                }
                falconFlock(count = 5)
                div("land") {
                    attributes["aria-hidden"] = "true"
                }
                div("say") {
                    h1 { +t("Show us where it hurts", "Montrez-nous où ça fait mal", "Bạn đau ở đâu?") }
                    p("lead") {
                        +t(
                            "We are a physiotherapy clinic in Montreal. Tap a joint on the figure, or pick one here, to see the movement and how we would treat it.",
                            "Nous sommes une clinique de physiothérapie à Montréal. Touchez une articulation du personnage, ou choisissez-en une ici, pour voir le mouvement et comment nous la traiterions.",
                            "Chúng tôi là phòng khám vật lý trị liệu ở Montreal. Chạm vào một khớp trên nhân vật, hoặc chọn ở đây, để xem động tác và cách chúng tôi điều trị.",
                        )
                    }
                    div("areas") {
                        id = "areas"
                        attributes["role"] = "group"
                        attributes["aria-label"] = t("Choose the sore area", "Choisir la région douloureuse", "Chọn vùng bị đau")
                    }
                    div("answer") {
                        attributes["aria-live"] = "polite"
                        h2 {
                            id = "aName"
                            +t("Shoulder", "Épaule", "Vai")
                        }
                        p {
                            id = "aText"
                            +t(
                                "Often a sore rotator cuff, a stiff frozen shoulder, or a strain from lifting. We check how far and how strongly the arm moves, then load it a little more each week.",
                                "Souvent une coiffe des rotateurs douloureuse, une épaule gelée et raide, ou une blessure en soulevant une charge. Nous vérifions l’amplitude et la force du bras, puis nous augmentons un peu la charge chaque semaine.",
                                "Thường là đau gân chóp xoay, đông cứng khớp vai, hoặc căng cơ do nâng vật nặng. Chúng tôi kiểm tra tầm vận động và sức mạnh của cánh tay, rồi tăng dần mức tập mỗi tuần.",
                            )
                        }
                        p {
                            b {
                                id = "aMove"
                                +t("Arm raise.", "Élévation des bras.", "Nâng tay.")
                            }
                            +" "
                            span {
                                id = "aHow"
                                +t(
                                    "Lift both arms out and up, slightly in front of you, only as high as is comfortable.",
                                    "Levez les deux bras sur les côtés, légèrement vers l’avant, seulement jusqu’où c’est confortable.",
                                    "Nâng hai tay sang ngang và lên cao, hơi chếch về phía trước, chỉ đến mức thấy thoải mái.",
                                )
                            }
                        }
                        a(href = "#book", classes = "btn") {
                            id = "aBook"
                            +t("Book for my shoulder", "Prendre rendez-vous pour mon épaule", "Đặt hẹn khám vai")
                        }
                    }
                }
                div("stage") {
                    img(src = "${root}img/shoulder.webp", alt = "") {
                        id = "poster"
                        attributes["width"] = "560"
                        attributes["height"] = "640"
                    }
                    canvas {
                        id = "figure"
                        attributes["role"] = "img"
                        attributes["aria-label"] = t(
                            "Animated sporty woman showing the movement for the chosen area",
                            "Femme sportive animée montrant le mouvement pour la région choisie",
                            "Nhân vật nữ thể thao 3D minh họa động tác cho vùng đã chọn",
                        )
                    }
                    span("tag") {
                        id = "tag"
                        attributes["hidden"] = ""
                    }
                    p("hint") { +t("Drag to turn the figure", "Glissez pour tourner le personnage", "Kéo để xoay nhân vật") }
                }
            }
            section("dusk band") {
                div("book") {
                    id = "book"
                    if (Clinic.bookingUrl.isNotEmpty()) onlineBooking(t) else form {
                        id = "request"
                        attributes["data-phone"] = Clinic.PHONE
                        h2 { +t("Ask for a visit", "Demander un rendez-vous", "Yêu cầu đặt hẹn") }
                        p { +t(
                            "Tell us what suits you and we will call to confirm a time.",
                            "Dites-nous ce qui vous convient et nous vous appellerons pour confirmer l’heure.",
                            "Cho chúng tôi biết lúc nào tiện cho bạn, và chúng tôi sẽ gọi để xác nhận giờ hẹn.",
                        ) }
                        div("two") {
                            p {
                                label {
                                    attributes["for"] = "name"
                                    +t("Full name", "Nom complet", "Họ và tên")
                                }
                                el("input", "id" to "name", "name" to "name", "autocomplete" to "name", "required" to "")
                            }
                            p {
                                label {
                                    attributes["for"] = "phone"
                                    +t("Phone", "Téléphone", "Điện thoại")
                                }
                                el("input", "id" to "phone", "name" to "phone", "type" to "tel", "autocomplete" to "tel", "required" to "", "pattern" to "[0-9+\\(\\)\\-\\. ]{10,}", "title" to t("A phone number with area code", "Un numéro de téléphone avec l’indicatif régional", "Số điện thoại có mã vùng"))
                            }
                            p {
                                label {
                                    attributes["for"] = "kind"
                                    +t("Visit", "Type de visite", "Loại khám")
                                }
                                select {
                                    id = "kind"
                                    attributes["name"] = "visit"
                                    option {
                                        attributes["value"] = "First assessment, 60 min"
                                        +t("First assessment, 60 min", "Première évaluation, 60 min", "Khám lần đầu, 60 phút")
                                    }
                                    option {
                                        attributes["value"] = "Follow-up, 40 min"
                                        +t("Follow-up, 40 min", "Suivi, 40 min", "Tái khám, 40 phút")
                                    }
                                    option {
                                        attributes["value"] = "Video follow-up, 30 min"
                                        +t("Video follow-up, 30 min", "Suivi par vidéo, 30 min", "Tái khám qua video, 30 phút")
                                    }
                                    option {
                                        attributes["value"] = "Free phone chat, 10 min"
                                        +t("Free phone chat, 10 min", "Appel gratuit, 10 min", "Trao đổi miễn phí qua điện thoại, 10 phút")
                                    }
                                }
                            }
                            p {
                                label {
                                    attributes["for"] = "area"
                                    +t("Sore area", "Région douloureuse", "Vùng bị đau")
                                }
                                select {
                                    id = "area"
                                    attributes["name"] = "area"
                                }
                            }
                            p {
                                label {
                                    attributes["for"] = "day"
                                    +t("Preferred day", "Jour souhaité", "Ngày mong muốn")
                                }
                                el("input", "id" to "day", "name" to "day", "type" to "date", "required" to "")
                            }
                            p {
                                label {
                                    attributes["for"] = "time"
                                    +t("Time of day", "Moment de la journée", "Buổi")
                                }
                                select {
                                    id = "time"
                                    attributes["name"] = "time"
                                    option {
                                        attributes["value"] = "Morning"
                                        +t("Morning", "Matin", "Buổi sáng")
                                    }
                                    option {
                                        attributes["value"] = "Afternoon"
                                        +t("Afternoon", "Après-midi", "Buổi chiều")
                                    }
                                    option {
                                        attributes["value"] = "Evening, Monday to Thursday"
                                        +t("Evening, Monday to Thursday", "Soir, du lundi au jeudi", "Buổi tối, thứ Hai đến thứ Năm")
                                    }
                                }
                            }
                        }
                        p {
                            +t(
                                "We use these details only to arrange your visit. Please keep medical details for the visit itself. ",
                                "Nous utilisons ces renseignements uniquement pour organiser votre visite. Veuillez garder les détails médicaux pour le rendez-vous. ",
                                "Chúng tôi chỉ dùng thông tin này để sắp xếp lịch khám. Vui lòng để dành thông tin bệnh lý cho buổi khám. ",
                            )
                            a(href = "privacy/") { +t("Read our privacy notice", "Lire notre avis de confidentialité", "Đọc thông báo về quyền riêng tư") }
                        }
                        p {
                            attributes["hidden"] = ""
                            label {
                                attributes["for"] = "extra"
                                +t("Leave this empty", "Laissez ce champ vide", "Để trống ô này")
                            }
                            el("input", "id" to "extra", "name" to "_gotcha", "tabindex" to "-1", "autocomplete" to "off")
                        }
                        button(classes = "btn") { +t("Send request", "Envoyer la demande", "Gửi yêu cầu") }
                        p("result") {
                            id = "result"
                            attributes["role"] = "status"
                        }
                    }
                }
            }
        }
        siteFooter(t, "")
        // The 3D files come last, so the buttons work before the figure has loaded
        siteScripts(t, "", "vendor/three.min.js", "figure.js")
    }
}

/** Takes the form's place once the clinic has a booking platform. Visitors enter their details there, not on this site. */
private fun DIV.onlineBooking(t: Translator) = div("online") {
    h2 { +t("Book a visit", "Prendre rendez-vous", "Đặt hẹn") }
    p { +t(
        "Choose a time on our secure booking page. It opens on our booking provider’s site.",
        "Choisissez une heure sur notre page de réservation sécurisée. Elle s’ouvre sur le site de notre fournisseur de réservation.",
        "Chọn giờ hẹn trên trang đặt hẹn bảo mật của chúng tôi. Trang này mở trên trang web của nhà cung cấp dịch vụ đặt hẹn.",
    ) }
    a(href = Clinic.bookingUrl, classes = "btn") { +t("See available times", "Voir les disponibilités", "Xem giờ còn trống") }
    p {
        +t("Prefer to call? ", "Vous préférez appeler? ", "Bạn muốn gọi điện? ")
        a(href = Clinic.PHONE_LINK) { +Clinic.PHONE }
    }
}
