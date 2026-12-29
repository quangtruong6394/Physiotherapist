package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Text
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

private val areas = listOf(
    Text("Sports injuries", "Blessures sportives", "Chấn thương thể thao"),
    Text("Back pain", "Maux de dos", "Đau lưng"),
    Text("Recovery after surgery", "Récupération après une opération", "Phục hồi sau phẫu thuật"),
    Text("Pelvic floor rehabilitation", "Rééducation périnéale et pelvienne", "Phục hồi chức năng sàn chậu"),
    Text("Children’s health", "Santé pédiatrique", "Sức khỏe trẻ em"),
    Text(
        "Vestibular rehabilitation, for dizziness and balance",
        "Rééducation vestibulaire, pour les étourdissements et l’équilibre",
        "Phục hồi chức năng tiền đình, cho chứng chóng mặt và mất thăng bằng",
    ),
)

/** Marianne's areas of focus and background, linked from the physiotherapist page. */
fun focusPage(t: Translator) = subPage(
    t,
    slug = "areas-of-focus",
    title = t("Areas of focus", "Domaines d’intérêt", "Lĩnh vực chuyên sâu"),
    heading = t("Marianne’s areas of focus", "Les domaines d’intérêt de Marianne", "Lĩnh vực chuyên sâu của Marianne"),
    description = t(
        "What Marianne treats, how she works, and her training in physiotherapy.",
        "Ce que Marianne traite, son approche et sa formation en physiothérapie.",
        "Marianne điều trị những gì, cách làm việc và quá trình đào tạo về vật lý trị liệu.",
    ),
    search = "Areas of focus page of a sample physiotherapy clinic website in Montreal, Canada. Lists what the physiotherapist treats, her approach, training and interests. Also: biography, profile page.",
) {
    section("focus band") {
        div {
            h2 { +t("What she treats", "Ce qu’elle traite", "Các vấn đề điều trị") }
            p {
                +t(
                    "Marianne mainly treats problems of the muscles, joints and nerves, in people of all ages, from children to older adults.",
                    "Marianne traite surtout les problèmes touchant les muscles, les articulations et les nerfs, chez des personnes de tout âge, des enfants aux aînés.",
                    "Marianne chủ yếu điều trị các vấn đề về cơ, khớp và thần kinh, cho mọi lứa tuổi, từ trẻ em đến người lớn tuổi.",
                )
            }
            ul { for (area in areas) li { +t(area) } }
        }
        div {
            h2 { +t("How she works", "Son approche", "Cách làm việc") }
            p {
                +t(
                    "She helps you reach your own goals, move better and enjoy daily life with less pain.",
                    "Elle vous aide à atteindre vos propres objectifs, à mieux bouger et à profiter du quotidien avec moins de douleur.",
                    "Marianne giúp bạn đạt mục tiêu của mình, vận động tốt hơn và sinh hoạt hằng ngày ít đau hơn.",
                )
            }
            p {
                +t(
                    "Her tools include the McKenzie approach and manual therapy without manipulation. She follows new research and bases her care on evidence.",
                    "Elle utilise notamment l’approche McKenzie et des thérapies manuelles sans manipulation. Elle suit les nouvelles recherches et fonde ses soins sur des données probantes.",
                    "Các phương pháp gồm phương pháp McKenzie và trị liệu bằng tay không nắn chỉnh khớp. Marianne theo dõi các nghiên cứu mới và điều trị dựa trên bằng chứng khoa học.",
                )
            }
        }
        div {
            h2 { +t("Training", "Formation", "Đào tạo") }
            ul {
                li {
                    +t(
                        "Bachelor’s and master’s degrees in physiotherapy, McGill University, 2019",
                        "Baccalauréat et maîtrise en physiothérapie, Université McGill, 2019",
                        "Bằng cử nhân và thạc sĩ vật lý trị liệu, Đại học McGill, 2019",
                    )
                }
                li {
                    +t(
                        "Member of the Ordre professionnel de la physiothérapie du Québec (OPPQ) since 2019",
                        "Membre de l’Ordre professionnel de la physiothérapie du Québec (OPPQ) depuis 2019",
                        "Thành viên của Ordre professionnel de la physiothérapie du Québec (OPPQ) từ năm 2019",
                    )
                }
                li {
                    +t(
                        "Many physiotherapy conferences attended as a student, through the Association Physio Montréal",
                        "De nombreuses conférences en physiothérapie suivies pendant ses études, avec l’Association Physio Montréal",
                        "Tham dự nhiều hội thảo vật lý trị liệu khi còn là sinh viên, qua Association Physio Montréal",
                    )
                }
            }
        }
        div {
            h2 { +t("Outside the clinic", "En dehors de la clinique", "Ngoài giờ làm việc") }
            p {
                +t(
                    "Marianne teaches karate, which she has practised for more than fifteen years. She also enjoys snowboarding, dragon boating, bouldering and hiking.",
                    "Marianne enseigne le karaté, qu’elle pratique depuis plus de quinze ans. Elle aime aussi la planche à neige, le bateau-dragon, l’escalade de bloc et la randonnée.",
                    "Marianne dạy karate, môn võ đã theo tập hơn mười lăm năm. Marianne cũng thích trượt ván tuyết, đua thuyền rồng, leo khối đá và đi bộ đường dài.",
                )
            }
            p { a(href = "../physiotherapist/") { +t("Back to Marianne’s profile", "Retour au profil de Marianne", "Trở về hồ sơ của Marianne") } }
        }
    }
}
