package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Clinic
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

fun privacyPage(t: Translator) = Page(t.language, "privacy") {
    pageHead(
        t,
        slug = "privacy",
        title = t("Privacy notice", "Avis de confidentialité", "Thông báo về quyền riêng tư") + ", " + t(Clinic.name),
        description = t(
            "What Falcon Physiotherapy collects through this website, why, who sees it, and your rights.",
            "Ce que Physiothérapie Falcon recueille sur ce site, pourquoi, qui y a accès, et vos droits.",
            "Falcon Physiotherapy thu thập thông tin gì qua trang web này, để làm gì, ai được xem, và quyền của bạn.",
        ),
        search = "Draft privacy notice for a sample physiotherapy clinic website in Montreal, Canada. Explains what the booking form collects and why, who sees it, patient rights in Quebec and how to complain. Highlighted blanks mark what the clinic still has to fill in. Also: privacy policy.",
    )
    body {
        skipLink(t)
        siteHeader(t, "privacy")
        main {
            id = "main"
            skyBand(t("Privacy notice", "Avis de confidentialité", "Thông báo về quyền riêng tư"))
            section("band notice") {
                p("draft") {
                    b { +t("Draft.", "Ébauche.", "Bản nháp.") }
                    +t(
                        " The clinic must fill in the highlighted blanks and have this notice reviewed before the site goes live.",
                        " La clinique doit remplir les champs surlignés et faire réviser cet avis avant la mise en ligne du site.",
                        " Phòng khám phải điền các chỗ được tô sáng và nhờ người có chuyên môn xem lại thông báo này trước khi đưa trang web vào hoạt động.",
                    )
                }
                p("lead") {
                    +t(
                        "This notice covers the Falcon Physiotherapy website and its booking form. Your treatment records are covered by the information we give you at the clinic.",
                        "Cet avis porte sur le site Web de Physiothérapie Falcon et son formulaire de demande de rendez-vous. Pour votre dossier de traitement, consultez l’information remise à la clinique.",
                        "Thông báo này áp dụng cho trang web của Falcon Physiotherapy và biểu mẫu đặt hẹn. Hồ sơ điều trị của bạn được nêu trong thông tin chúng tôi đưa cho bạn tại phòng khám.",
                    )
                }
                h2 { +t("What we collect, and why", "Ce que nous recueillons, et pourquoi", "Chúng tôi thu thập gì, và để làm gì") }
                p {
                    +t(
                        "When you ask for a visit, we collect your name, phone number, type of visit, sore area, preferred day and time, and the language of the page. We use them to call you, arrange the visit and match you with the right appointment.",
                        "Lorsque vous demandez un rendez-vous, nous recueillons votre nom, votre numéro de téléphone, le type de visite, la région douloureuse, ainsi que le jour et le moment souhaités et la langue de la page. Nous les utilisons pour vous appeler, organiser la visite et vous proposer le bon type de rendez-vous.",
                        "Khi bạn yêu cầu đặt hẹn, chúng tôi thu thập tên, số điện thoại, loại khám, vùng bị đau, ngày giờ mong muốn và ngôn ngữ của trang. Chúng tôi dùng thông tin này để gọi cho bạn, sắp xếp buổi khám và chọn loại lịch hẹn phù hợp.",
                    )
                }
                p {
                    +t(
                        "We collect it through the booking form or by phone. Quebec’s Act respecting health and social services information protects it and lets us collect only what we need. By sending the form, you agree that we may use your details for these purposes. Please don’t add medical details; we will ask about those in person.",
                        "Nous les recueillons au moyen du formulaire ou par téléphone. La Loi sur les renseignements de santé et de services sociaux du Québec les protège et nous permet de recueillir seulement ce qui est nécessaire. En envoyant le formulaire, vous acceptez que nous utilisions vos renseignements à ces fins. Veuillez ne pas ajouter de détails médicaux; nous en parlerons en personne.",
                        "Chúng tôi thu thập qua biểu mẫu đặt hẹn hoặc qua điện thoại. Luật của Quebec về thông tin y tế và dịch vụ xã hội (Loi sur les renseignements de santé et de services sociaux) bảo vệ thông tin này và chỉ cho phép chúng tôi thu thập những gì cần thiết. Khi gửi biểu mẫu, bạn đồng ý cho chúng tôi dùng thông tin vào các mục đích trên. Vui lòng không ghi thêm chi tiết bệnh lý; chúng tôi sẽ hỏi trực tiếp khi gặp bạn.",
                    )
                }
                p { +t(
                    "You can book by phone at ${Clinic.PHONE} instead of using the form.",
                    "Vous pouvez aussi prendre rendez-vous par téléphone au ${Clinic.PHONE}, sans utiliser le formulaire.",
                    "Bạn có thể đặt hẹn qua điện thoại số ${Clinic.PHONE} thay vì dùng biểu mẫu.",
                ) }
                h2 { +t("What stays on your device", "Ce qui reste sur votre appareil", "Những gì chỉ lưu trên thiết bị của bạn") }
                p {
                    +t(
                        "The joints you tap and the numbers you enter in the cost estimate are not sent to us. This site sets no cookies and uses no advertising or analytics tools.",
                        "Les articulations que vous touchez et les chiffres que vous entrez dans le calculateur ne nous sont pas envoyés. Ce site n’utilise aucun témoin (cookie) ni aucun outil de publicité ou d’analyse.",
                        "Các khớp bạn chạm vào và những con số bạn nhập khi ước tính chi phí không được gửi cho chúng tôi. Trang web này không đặt cookie và không dùng công cụ quảng cáo hay phân tích.",
                    )
                }
                p { +t(
                    "Our website host may keep technical logs of visits.",
                    "Notre hébergeur Web peut conserver des journaux techniques des visites.",
                    "Nhà cung cấp dịch vụ lưu trữ web có thể giữ nhật ký kỹ thuật về các lượt truy cập.",
                ) }
                p { +t(
                    "The map on our contact page comes from OpenStreetMap, which receives your IP address when the map loads. The directions link opens Google Maps.",
                    "La carte de notre page Contact provient d’OpenStreetMap, qui reçoit votre adresse IP lorsque la carte se charge. Le lien vers l’itinéraire ouvre Google Maps.",
                    "Bản đồ trên trang Liên hệ do OpenStreetMap cung cấp; dịch vụ này nhận địa chỉ IP của bạn khi bản đồ tải. Liên kết chỉ đường sẽ mở Google Maps.",
                ) }
                h2 { +t("Who sees your request", "Qui voit votre demande", "Ai xem yêu cầu của bạn") }
                p {
                    +t(
                        "Clinic staff who arrange visits, and the companies that deliver and store it for us: ",
                        "Le personnel de la clinique qui organise les visites, et les entreprises qui la transmettent et la conservent pour nous : ",
                        "Nhân viên phòng khám phụ trách lịch hẹn, và các công ty chuyển và lưu trữ yêu cầu cho chúng tôi: ",
                    )
                    mark { +t("website host, form and email providers", "hébergeur Web, fournisseurs du formulaire et du courriel", "nhà cung cấp lưu trữ web, biểu mẫu và email") }
                    +t(". They hold it in ", ". Elles la conservent ici\u00A0: ", ". Họ lưu trữ tại ")
                    mark { +t("province or country", "province ou pays", "tỉnh bang hoặc quốc gia") }
                    +t(
                        ". We don’t sell your information. We share it with others only with your consent or where the law allows or requires it.",
                        ". Nous ne vendons pas vos renseignements. Nous les communiquons à d’autres seulement avec votre consentement ou lorsque la loi le permet ou l’exige.",
                        ". Chúng tôi không bán thông tin của bạn. Chúng tôi chỉ chia sẻ với người khác khi bạn đồng ý, hoặc khi luật cho phép hay bắt buộc.",
                    )
                }
                h2 { +t("How long we keep it", "Durée de conservation", "Chúng tôi giữ thông tin bao lâu") }
                p {
                    +t(
                        "If you become a patient, your request may become part of your record, which we must keep for at least 5 years after your last visit. If you don’t, we delete it after ",
                        "Si vous commencez des traitements chez nous, votre demande peut être versée à votre dossier, que nous devons conserver au moins 5 ans après votre dernière visite. Sinon, nous la supprimons après ",
                        "Nếu bạn trở thành bệnh nhân, yêu cầu này có thể được đưa vào hồ sơ của bạn, và chúng tôi phải giữ hồ sơ ít nhất 5 năm sau lần khám cuối. Nếu không, chúng tôi xóa sau ",
                    )
                    mark { +t("number of days", "nombre de jours", "số ngày") }
                    +"."
                }
                h2 { +t("Your rights", "Vos droits", "Quyền của bạn") }
                p { +t("You can ask us to:", "Vous pouvez nous demander\u00A0:", "Bạn có thể yêu cầu chúng tôi:") }
                ul {
                    li { +t(
                        "show you the information we hold about you",
                        "de vous montrer les renseignements que nous détenons sur vous",
                        "cho bạn xem thông tin chúng tôi giữ về bạn",
                    ) }
                    li { +t(
                        "correct it if it is wrong, incomplete or unclear",
                        "de les corriger s’ils sont inexacts, incomplets ou équivoques",
                        "sửa lại nếu thông tin sai, thiếu hoặc không rõ",
                    ) }
                    li { +t("tell you who has seen or used it, and when", "de vous dire qui les a consultés ou utilisés, et quand", "cho bạn biết ai đã xem hoặc dùng thông tin, và khi nào") }
                    li { +t(
                        "stop a particular staff member, or a type of staff, from seeing it, unless your life or safety is at risk",
                        "d’empêcher un membre ou une catégorie du personnel d’y avoir accès, sauf si votre vie ou votre intégrité est en danger",
                        "không cho một nhân viên hoặc một nhóm nhân viên xem thông tin, trừ khi tính mạng hoặc sự an toàn của bạn bị đe dọa",
                    ) }
                    li { +t(
                        "refuse access for some research, and in some cases for close family after a death",
                        "de refuser l’accès pour certaines recherches et, dans certains cas, à vos proches après un décès",
                        "từ chối cho xem để phục vụ một số nghiên cứu, và trong một số trường hợp, cho người thân sau khi qua đời",
                    ) }
                }
                p {
                    +t(
                        "To see or correct your information, write to the person in charge of protecting it. We will answer within 30 days. The same person handles your other requests, questions and complaints:",
                        "Pour consulter ou corriger vos renseignements, écrivez à la personne responsable de leur protection. Nous répondrons dans les 30 jours. Cette personne traite aussi vos autres demandes, vos questions et vos plaintes\u00A0:",
                        "Để xem hoặc sửa thông tin của mình, hãy viết thư cho người phụ trách bảo vệ thông tin. Chúng tôi sẽ trả lời trong vòng 30 ngày. Người này cũng giải quyết các yêu cầu khác, câu hỏi và khiếu nại của bạn:",
                    )
                }
                address {
                    mark { +t("Name or job title", "Nom ou titre du poste", "Tên hoặc chức danh") }
                    +t(", person in charge of the protection of information", ", responsable de la protection des renseignements", ", người phụ trách bảo vệ thông tin")
                    br
                    +"${Clinic.STREET}, ${t(Clinic.cityLine)}"
                    br
                    +Clinic.PHONE
                    br
                    +Clinic.EMAIL
                }
                p {
                    +t(
                        "If we refuse your request or don’t answer in time, you can ask the Commission d’accès à l’information to review it, normally within 30 days. You can also file a complaint with the Commission about how we handle your information. Visit ",
                        "Si nous refusons votre demande ou n’y répondons pas à temps, vous pouvez en demander la révision à la Commission d’accès à l’information, normalement dans les 30 jours. Vous pouvez aussi porter plainte à la Commission au sujet de notre gestion de vos renseignements. Consultez ",
                        "Nếu chúng tôi từ chối yêu cầu hoặc không trả lời đúng hạn, bạn có thể đề nghị Commission d’accès à l’information (ủy ban về quyền tiếp cận thông tin của Quebec) xem xét lại, thông thường trong vòng 30 ngày. Bạn cũng có thể khiếu nại với Ủy ban về cách chúng tôi xử lý thông tin của bạn. Xem tại ",
                    )
                    a(href = "https://www.cai.gouv.qc.ca") { +"cai.gouv.qc.ca" }
                    +"."
                }
                h2 { +t("Changes", "Modifications", "Thay đổi") }
                p {
                    +t(
                        "We will post any changes on this page. In effect from ",
                        "Nous publierons toute modification sur cette page. En vigueur à partir du ",
                        "Mọi thay đổi sẽ được đăng trên trang này. Có hiệu lực từ ",
                    )
                    mark { +t("date", "date", "ngày") }
                    +"."
                }
            }
        }
        footer("band") {
            p {
                b { +t(Clinic.name) }
                br
                a(href = "../") { +t("Back to the clinic site", "Retour au site de la clinique", "Trở về trang của phòng khám") }
            }
            p { +t(
                "Sample website: the clinic name and email are placeholders.",
                "Site d’exemple\u00A0: le nom de la clinique et le courriel sont fictifs.",
                "Trang web mẫu: tên và email của phòng khám chỉ là ví dụ.",
            ) }
        }
        siteScripts(t, "privacy")
    }
}
