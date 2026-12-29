// The words that site.js shows, in each language. Keep the same entries in all three.
// Areas: name, advice, movement name, how to do it, and the words after "Book for" when they differ from the name.
const TEXTS = {
  en: {
    areas: {
      neck: ['Neck', 'Often stiffness from long desk days, a strain, or whiplash after a collision. We check movement and the nerves into your arms, then ease the stiff joints and build strength.', 'Slow turns.', 'Look over one shoulder, pause, then the other. Stay inside the range that feels easy.'],
      shoulder: ['Shoulder', 'Often a sore rotator cuff, a stiff frozen shoulder, or a strain from lifting. We check how far and how strongly the arm moves, then load it a little more each week.', 'Arm raise.', 'Lift both arms out and up, slightly in front of you, only as high as is comfortable.'],
      elbow: ['Elbow', 'Often tennis or golfer’s elbow, from gripping and lifting more than the tendon is used to. We adjust what sets it off, then strengthen the forearm gradually.', 'Slow curl.', 'Bend the elbow, then take three seconds to lower the hand back down.'],
      wrist: ['Wrist and hand', 'Often a sprain, a tendon irritated by repeated work, or stiffness after a cast. We restore movement first, then grip strength.', 'Wrist bends.', 'With the arm out in front, tip the hand down and then up, without forcing either end.'],
      back: ['Lower back', 'Most lower back pain is a strain or stiffness that improves with movement. We screen for the rarer causes first, then find the movements that settle it.', 'Hip hinge.', 'Soften the knees and send the hips back while the back stays long, then stand tall.'],
      hip: ['Hip', 'Often sore tendons on the outside of the hip, arthritis, or a groin strain. We look at how you walk and stand on one leg, then strengthen what isn’t helping.', 'Side leg lift.', 'Hold a counter, lift one leg out to the side, and keep your body upright.'],
      knee: ['Knee', 'Often pain around the kneecap, arthritis, or a ligament or meniscus injury. We test the joint, then build the thigh and hip muscles that support it.', 'Sit-back squat.', 'Reach forward and sit back as if to a chair. Go only as low as feels comfortable.'],
      ankle: ['Ankle and foot', 'Often a rolled ankle, a sore Achilles tendon, or heel pain. We settle it, then rebuild the calf strength and balance that help prevent the next sprain.', 'Heel raise.', 'Hold a counter, rise onto your toes, and lower slowly.']
    },
    cases: [
      ['run', 'Running and sports injuries', 'Sprains, strains and tendons, from the first sore day to a planned return to your sport.'],
      ['back', 'Back and neck pain', 'New or long-standing pain, including sciatica and headaches that start in the neck.'],
      ['knee', 'Before and after surgery', 'Strength before a joint replacement or ligament repair, and rehab that follows your surgeon’s protocol.'],
      ['hip', 'Balance and falls', 'Strength and balance work for older adults, and for confidence on icy sidewalks.'],
      ['reach', 'Work injuries', 'Recovery from lifting, reaching and repeated tasks, with a gradual return to duties.'],
      ['sore', 'Collision injuries', 'Whiplash and other soft-tissue injuries, with the reports your insurer asks for.']
    ],
    otherArea: 'Somewhere else, or not sure',
    bookFor: area => `Book for my ${area}`,
    numbers: 'en-CA', dollars: n => `$${n}`,
    calcNote: (total, capped) => `${total} in total${capped ? ', and this uses up your plan’s limit' : ''}. An estimate only: deductibles and per-visit caps can change it.`,
    closedSunday: 'We are closed on Sundays. Please pick another day.',
    eveningDays: 'Evening visits run Monday to Thursday.',
    preview: (visit, when) => `This is a preview, so nothing was sent. The clinic would receive: ${visit}, ${when}.`,
    sending: 'Sending…',
    sent: when => `Request sent for ${when}. We will call to confirm; your visit isn’t booked until we do.`,
    failed: phone => `Your request did not go through. Please try again, or call ${phone}.`
  },
  fr: {
    areas: {
      neck: ['Cou', 'Souvent une raideur après de longues journées de bureau, une élongation ou un coup de fouet cervical après une collision. Nous vérifions vos mouvements et les nerfs qui vont vers les bras, puis nous assouplissons les articulations raides et renforçons les muscles.', 'Rotations lentes.', 'Regardez par-dessus une épaule, faites une pause, puis de l’autre côté. Restez dans l’amplitude qui vous semble facile.', 'mon cou'],
      shoulder: ['Épaule', 'Souvent une coiffe des rotateurs douloureuse, une épaule gelée et raide, ou une blessure en soulevant une charge. Nous vérifions l’amplitude et la force du bras, puis nous augmentons un peu la charge chaque semaine.', 'Élévation des bras.', 'Levez les deux bras sur les côtés, légèrement vers l’avant, seulement jusqu’où c’est confortable.', 'mon épaule'],
      elbow: ['Coude', 'Souvent une épicondylite (coude du joueur de tennis ou de golf), causée par des efforts de prise et de levage auxquels le tendon n’est pas habitué. Nous modifions ce qui la déclenche, puis nous renforçons l’avant-bras graduellement.', 'Flexion lente.', 'Pliez le coude, puis prenez trois secondes pour redescendre la main.', 'mon coude'],
      wrist: ['Poignet et main', 'Souvent une entorse, un tendon irrité par un travail répétitif ou une raideur après un plâtre. Nous rétablissons d’abord le mouvement, puis la force de préhension.', 'Flexions du poignet.', 'Le bras devant vous, inclinez la main vers le bas, puis vers le haut, sans forcer.', 'mon poignet ou ma main'],
      back: ['Bas du dos', 'La plupart des maux de bas de dos sont une élongation ou une raideur qui s’améliore avec le mouvement. Nous écartons d’abord les causes plus rares, puis nous trouvons les mouvements qui soulagent.', 'Bascule des hanches.', 'Pliez légèrement les genoux et reculez les hanches en gardant le dos long, puis redressez-vous.', 'mon dos'],
      hip: ['Hanche', 'Souvent des tendons douloureux sur le côté de la hanche, de l’arthrose ou une élongation à l’aine. Nous observons votre marche et votre équilibre sur une jambe, puis nous renforçons ce qui en a besoin.', 'Élévation latérale.', 'Tenez-vous à un comptoir, levez une jambe sur le côté et gardez le corps droit.', 'ma hanche'],
      knee: ['Genou', 'Souvent une douleur autour de la rotule, de l’arthrose ou une blessure à un ligament ou au ménisque. Nous évaluons l’articulation, puis nous renforçons les muscles de la cuisse et de la hanche qui la soutiennent.', 'Accroupissement assis.', 'Tendez les bras devant vous et reculez comme pour vous asseoir. Descendez seulement jusqu’où c’est confortable.', 'mon genou'],
      ankle: ['Cheville et pied', 'Souvent une cheville foulée, un tendon d’Achille douloureux ou une douleur au talon. Nous calmons la douleur, puis nous rebâtissons la force du mollet et l’équilibre qui aident à prévenir la prochaine entorse.', 'Montée sur les orteils.', 'Tenez-vous à un comptoir, montez sur la pointe des pieds et redescendez lentement.', 'ma cheville ou mon pied']
    },
    cases: [
      ['run', 'Course à pied et blessures sportives', 'Entorses, élongations et tendons, du premier jour de douleur jusqu’à un retour planifié au sport.'],
      ['back', 'Maux de dos et de cou', 'Douleurs récentes ou de longue date, y compris la sciatique et les maux de tête qui partent du cou.'],
      ['knee', 'Avant et après une opération', 'Renforcement avant une prothèse ou une réparation ligamentaire, et réadaptation selon le protocole de votre chirurgien ou chirurgienne.'],
      ['hip', 'Équilibre et chutes', 'Exercices de force et d’équilibre pour les personnes âgées, et pour marcher avec confiance sur les trottoirs glacés.'],
      ['reach', 'Blessures au travail', 'Récupération après des blessures liées au levage, aux mouvements d’extension et aux tâches répétitives, avec un retour graduel au travail.'],
      ['sore', 'Accidents de la route', 'Coup de fouet cervical et autres blessures des tissus mous, avec les rapports demandés par votre assureur.']
    ],
    otherArea: 'Ailleurs, ou je ne sais pas',
    bookFor: area => `Prendre rendez-vous pour ${area}`,
    numbers: 'fr-CA', dollars: n => `${n}\u00a0$`,
    calcNote: (total, capped) => `${total} au total${capped ? ', ce qui épuise le maximum de votre régime' : ''}. Estimation seulement\u00a0: les franchises et les plafonds par visite peuvent la modifier.`,
    closedSunday: 'Nous sommes fermés le dimanche. Veuillez choisir un autre jour.',
    eveningDays: 'Les visites en soirée ont lieu du lundi au jeudi.',
    preview: (visit, when) => `Ceci est un aperçu\u00a0: rien n’a été envoyé. La clinique recevrait\u00a0: ${visit}, ${when}.`,
    sending: 'Envoi en cours…',
    sent: when => `Demande envoyée\u00a0: ${when}. Nous vous appellerons pour confirmer; le rendez-vous n’est pas fixé avant cet appel.`,
    failed: phone => `Votre demande n’a pas été envoyée. Veuillez réessayer ou appeler au ${phone}.`
  },
  vi: {
    areas: {
      neck: ['Cổ', 'Thường là cứng cổ do ngồi làm việc lâu, căng cơ, hoặc chấn thương cổ do giật mạnh sau va chạm xe. Chúng tôi kiểm tra cử động và các dây thần kinh xuống cánh tay, rồi làm mềm các khớp bị cứng và tăng sức mạnh cơ.', 'Xoay cổ chậm.', 'Nhìn qua một bên vai, dừng lại, rồi sang bên kia. Chỉ xoay trong mức thấy dễ chịu.'],
      shoulder: ['Vai', 'Thường là đau gân chóp xoay, đông cứng khớp vai, hoặc căng cơ do nâng vật nặng. Chúng tôi kiểm tra tầm vận động và sức mạnh của cánh tay, rồi tăng dần mức tập mỗi tuần.', 'Nâng tay.', 'Nâng hai tay sang ngang và lên cao, hơi chếch về phía trước, chỉ đến mức thấy thoải mái.'],
      elbow: ['Khuỷu tay', 'Thường là đau khuỷu tay kiểu chơi quần vợt hoặc chơi gôn, do cầm nắm và nâng quá mức gân quen chịu. Chúng tôi điều chỉnh động tác gây đau, rồi tăng dần sức mạnh cẳng tay.', 'Gập tay chậm.', 'Gập khuỷu tay, rồi hạ bàn tay xuống từ từ trong ba giây.'],
      wrist: ['Cổ tay và bàn tay', 'Thường là bong gân, gân bị kích ứng do làm việc lặp lại, hoặc cứng khớp sau khi bó bột. Chúng tôi phục hồi cử động trước, rồi đến lực nắm.', 'Gập cổ tay.', 'Đưa tay ra trước, gập bàn tay xuống rồi lên, không cố ép.'],
      back: ['Thắt lưng', 'Phần lớn đau thắt lưng là do căng cơ hoặc cứng khớp và sẽ đỡ hơn khi vận động. Trước hết chúng tôi loại trừ các nguyên nhân hiếm gặp, rồi tìm những động tác giúp giảm đau.', 'Gập hông.', 'Hơi chùng gối, đẩy hông ra sau và giữ lưng thẳng, rồi đứng thẳng lên.'],
      hip: ['Hông', 'Thường là đau gân phía ngoài hông, thoái hóa khớp, hoặc căng cơ háng. Chúng tôi quan sát cách bạn đi và đứng một chân, rồi tập mạnh những cơ còn yếu.', 'Nâng chân sang bên.', 'Vịn vào mặt bàn, nâng một chân sang bên và giữ thân người thẳng.'],
      knee: ['Đầu gối', 'Thường là đau quanh xương bánh chè, thoái hóa khớp, hoặc chấn thương dây chằng hay sụn chêm. Chúng tôi kiểm tra khớp, rồi tập mạnh cơ đùi và cơ hông để nâng đỡ khớp gối.', 'Ngồi xổm lùi hông.', 'Đưa tay ra trước và ngả hông về sau như sắp ngồi ghế. Chỉ hạ xuống đến mức thấy thoải mái.'],
      ankle: ['Cổ chân và bàn chân', 'Thường là lật cổ chân, đau gân gót (gân Achilles), hoặc đau gót chân. Chúng tôi làm dịu cơn đau, rồi phục hồi sức mạnh bắp chân và khả năng giữ thăng bằng để giúp ngừa bong gân lần sau.', 'Nhón gót.', 'Vịn vào mặt bàn, nhón lên bằng mũi chân rồi hạ xuống từ từ.']
    },
    cases: [
      ['run', 'Chấn thương khi chạy bộ và chơi thể thao', 'Bong gân, căng cơ và đau gân, từ ngày đầu bị đau đến khi trở lại chơi thể thao theo kế hoạch.'],
      ['back', 'Đau lưng và đau cổ', 'Cơn đau mới hoặc kéo dài, kể cả đau thần kinh tọa và đau đầu xuất phát từ cổ.'],
      ['knee', 'Trước và sau phẫu thuật', 'Tập mạnh cơ trước khi thay khớp hoặc tái tạo dây chằng, và phục hồi theo phác đồ của bác sĩ phẫu thuật.'],
      ['hip', 'Thăng bằng và té ngã', 'Bài tập sức mạnh và thăng bằng cho người lớn tuổi, và để tự tin hơn khi đi trên vỉa hè đóng băng.'],
      ['reach', 'Chấn thương khi làm việc', 'Phục hồi sau chấn thương do nâng, với và làm động tác lặp lại, rồi dần trở lại công việc.'],
      ['sore', 'Chấn thương do tai nạn xe', 'Chấn thương cổ do giật mạnh và các tổn thương mô mềm khác, kèm các báo cáo mà hãng bảo hiểm yêu cầu.']
    ],
    otherArea: 'Chỗ khác, hoặc không chắc',
    bookFor: area => `Đặt hẹn khám ${area}`,
    numbers: 'en-CA', dollars: n => `$${n}`,
    calcNote: (total, capped) => `Tổng cộng ${total}${capped ? ', và đã dùng hết mức tối đa của bảo hiểm' : ''}. Đây chỉ là ước tính: khoản khấu trừ và mức tối đa cho mỗi lần khám có thể làm thay đổi con số này.`,
    closedSunday: 'Phòng khám nghỉ Chủ Nhật. Vui lòng chọn ngày khác.',
    eveningDays: 'Lịch khám buổi tối chỉ có từ thứ Hai đến thứ Năm.',
    preview: (visit, when) => `Đây là bản xem thử nên chưa có gì được gửi đi. Phòng khám sẽ nhận được: ${visit}, ${when}.`,
    sending: 'Đang gửi…',
    sent: when => `Đã gửi yêu cầu: ${when}. Chúng tôi sẽ gọi để xác nhận; lịch hẹn chỉ có hiệu lực sau cuộc gọi đó.`,
    failed: phone => `Yêu cầu của bạn chưa gửi được. Vui lòng thử lại hoặc gọi ${phone}.`
  }
};
