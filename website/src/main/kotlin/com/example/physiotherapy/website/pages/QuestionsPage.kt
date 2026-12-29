package com.example.physiotherapy.website.pages

import com.example.physiotherapy.website.Text
import com.example.physiotherapy.website.Translator
import kotlinx.html.*

private val questions = listOf(
    Text("Will the RAMQ pay for this?", "Est-ce que la RAMQ paie?", "RAMQ có trả chi phí này không?") to Text(
        "Not at a private clinic like ours. Most people use an insurance plan from work or school, or pay directly. Physiotherapy is free in public institutions such as hospitals, rehabilitation centres and CLSCs.",
        "Pas dans une clinique privée comme la nôtre. La plupart des gens utilisent l’assurance de leur travail ou de leur école, ou paient eux-mêmes. La physiothérapie est gratuite dans les établissements publics, comme les hôpitaux, les centres de réadaptation et les CLSC.",
        "RAMQ (bảo hiểm y tế công của Quebec) không trả tại phòng khám tư như chúng tôi. Phần lớn mọi người dùng bảo hiểm của nơi làm việc hoặc trường học, hoặc tự trả. Vật lý trị liệu miễn phí tại các cơ sở công như bệnh viện, trung tâm phục hồi chức năng và CLSC (trung tâm dịch vụ cộng đồng địa phương).",
    ),
    Text(
        "What if I was hurt at work or in a road accident?",
        "Et si ma blessure vient du travail ou d’un accident de la route?",
        "Nếu tôi bị thương khi làm việc hoặc do tai nạn giao thông thì sao?",
    ) to Text(
        "The CNESST covers work injuries and the SAAQ covers road accidents, once they accept your claim. Get a prescription for physiotherapy from your doctor or specialized nurse practitioner, and bring it with your claim number. The SAAQ pays up to a set amount for each treatment, so ask us what you would pay yourself.",
        "La CNESST couvre les blessures au travail et la SAAQ, les accidents de la route, une fois votre demande acceptée. Demandez une ordonnance de physiothérapie à votre médecin ou à une infirmière praticienne spécialisée ou un infirmier praticien spécialisé, et apportez-la avec votre numéro de réclamation. La SAAQ paie jusqu’à un montant fixe par traitement; demandez-nous ce qu’il vous resterait à payer.",
        "CNESST chi trả cho chấn thương lao động và SAAQ chi trả cho tai nạn giao thông, sau khi họ chấp thuận hồ sơ của bạn. Hãy xin toa chỉ định vật lý trị liệu từ bác sĩ hoặc y tá thực hành chuyên khoa, và mang theo cùng số hồ sơ. SAAQ chỉ trả đến một mức nhất định cho mỗi lần điều trị, nên hãy hỏi chúng tôi về phần bạn phải tự trả.",
    ),
    Text("How many visits will I need?", "Combien de visites me faudra-t-il?", "Tôi cần khám bao nhiêu lần?") to Text(
        "It depends on the injury, how long you have had it and what you want to do. You get an estimate at the first visit, and we review it with you as you progress.",
        "Cela dépend de la blessure, de son ancienneté et de ce que vous voulez faire. Vous recevez une estimation à la première visite, et nous la révisons avec vous selon vos progrès.",
        "Điều này tùy vào chấn thương, thời gian bị đau và mục tiêu của bạn. Bạn sẽ nhận được ước tính ở lần khám đầu, và chúng tôi sẽ cùng bạn xem lại theo tiến triển.",
    ),
    Text("Will it hurt?", "Est-ce que ça fait mal?", "Có đau không?") to Text(
        "Some exercises can bring on mild soreness that settles within a day or so. Sharp or lasting pain is a reason to stop and tell us, and you can ask us to stop at any time.",
        "Certains exercices peuvent causer une légère douleur qui disparaît en un jour ou deux. Si la douleur est vive ou persistante, arrêtez et dites-le-nous. Vous pouvez nous demander d’arrêter à tout moment.",
        "Một số bài tập có thể gây ê ẩm nhẹ và hết sau khoảng một ngày. Nếu đau nhói hoặc đau kéo dài, hãy dừng lại và báo cho chúng tôi. Bạn có thể yêu cầu dừng bất cứ lúc nào.",
    ),
    Text(
        "Do I need an X-ray or MRI first?",
        "Ai-je besoin d’une radiographie ou d’une IRM avant?",
        "Tôi có cần chụp X-quang hoặc MRI trước không?",
    ) to Text(
        "Most people don’t. If your assessment suggests you need imaging or a doctor, we will tell you and help you with the next step.",
        "La plupart des gens n’en ont pas besoin. Si votre évaluation indique qu’il vous faut une imagerie ou une consultation médicale, nous vous le dirons et vous aiderons pour la suite.",
        "Phần lớn mọi người không cần. Nếu kết quả khám cho thấy bạn cần chụp hình hoặc gặp bác sĩ, chúng tôi sẽ cho bạn biết và hỗ trợ bước tiếp theo.",
    ),
    Text(
        "Can I check a physiotherapist’s permit?",
        "Puis-je vérifier le permis d’un ou d’une physiothérapeute?",
        "Tôi có thể kiểm tra giấy phép của chuyên viên vật lý trị liệu không?",
    ) to Text(
        "Yes. Everyone who practises as a physiotherapist in the province must be a member of the Ordre professionnel de la physiothérapie du Québec (OPPQ). Its public register shows whether someone is a member in good standing.",
        "Oui. Toute personne qui exerce comme physiothérapeute dans la province doit être membre de l’Ordre professionnel de la physiothérapie du Québec (OPPQ). Son répertoire public indique si une personne est membre en règle.",
        "Có. Mọi chuyên viên vật lý trị liệu hành nghề trong tỉnh bang phải là thành viên của Ordre professionnel de la physiothérapie du Québec (OPPQ). Danh bạ công khai của hội cho biết một người có phải là thành viên hợp lệ hay không.",
    ),
    Text("When should I not wait for a visit?", "Quand ne faut-il pas attendre un rendez-vous?", "Khi nào không nên chờ đến lịch hẹn?") to Text(
        "Call 911 or go to emergency for new weakness or numbness in both legs, numbness around the groin, loss of bladder or bowel control, chest pain, sudden trouble breathing, or a limb that looks deformed after a fall. If it is not an emergency and you are unsure what to do, call Info-Santé at 811 to speak with a nurse.",
        "Appelez le 911 ou allez à l’urgence si vous avez une faiblesse ou un engourdissement nouveaux dans les deux jambes, un engourdissement autour de l’aine, une perte de contrôle de la vessie ou des intestins, une douleur à la poitrine, une difficulté soudaine à respirer, ou un membre qui semble déformé après une chute. Si ce n’est pas une urgence et que vous ne savez pas quoi faire, appelez Info-Santé au 811 pour parler à une infirmière ou un infirmier.",
        "Hãy gọi 911 hoặc đến phòng cấp cứu nếu hai chân mới bị yếu hoặc tê, tê quanh vùng háng, mất kiểm soát tiểu tiện hoặc đại tiện, đau ngực, khó thở đột ngột, hoặc tay hay chân trông biến dạng sau khi ngã. Nếu không phải trường hợp khẩn cấp và bạn không biết nên làm gì, hãy gọi Info-Santé ở số 811 để nói chuyện với y tá.",
    ),
)

fun questionsPage(t: Translator) = subPage(
    t,
    slug = "questions",
    title = t("Questions", "Questions", "Câu hỏi"),
    heading = t("Questions people ask first", "Les questions les plus fréquentes", "Những câu hỏi thường gặp"),
    description = t(
        "Answers about coverage, work and road accidents, number of visits, imaging and when to get urgent care.",
        "Réponses sur l’assurance, les accidents du travail et de la route, le nombre de visites, l’imagerie et les urgences.",
        "Giải đáp về bảo hiểm, tai nạn lao động và giao thông, số lần khám, chụp hình và khi nào cần cấp cứu.",
    ),
    search = "Questions page of a sample physiotherapy clinic website in Montreal, Canada. Answers on Quebec coverage, visits, imaging, licensing and urgent care. Also: FAQ, help page.",
) {
    section("band") {
        div("faq") {
            questions.forEachIndexed { index, (question, answer) ->
                details {
                    if (index == 0) attributes["open"] = ""
                    summary { +t(question) }
                    p { +t(answer) }
                }
            }
        }
    }
}
