package com.example.physiotherapy.website

/** The clinic's details, used by every page. The name, email, fees and hours are still placeholders. */
object Clinic {
    val name = Text("Falcon Physiotherapy", "Physiothérapie Falcon", "Falcon Physiotherapy")
    val city = Text("Montreal", "Montréal", "Montreal")
    const val STREET = "17291 Antoine Faucon"

    /** Where the building is, from OpenStreetMap. Change both with the address. */
    const val LATITUDE = 45.4590389
    const val LONGITUDE = -73.8694898
    val cityLine = Text("Montreal, Quebec H9J 3S9", "Montréal (Québec) H9J 3S9", "Montreal, Quebec H9J 3S9")
    const val PHONE = "(514) 443-0646"
    const val PHONE_LINK = "tel:+15144430646"
    const val EMAIL = "hello@falcon.example"

    const val PHYSIOTHERAPIST = "Marianne Truong"

    /** Where the site is published. Search engines need full addresses; change this if the site gets its own domain. */
    const val SITE = "https://quangtruong6394.github.io/Physiotherapist/"

    /** Extra search words, common misspellings included. Google ignores this list; some other search engines may read it. */
    const val SEARCH_WORDS = "Physiotherapy, Physiothérapie, Physiotherapist, Physiothérapeute, Falcon Physiotherapy, Physiothérapie Falcon, " +
        "Marianne Physiotherapist, Marianne Truong Physiotherapist, Marianne Truong physiothérapeute, " +
        "Phisiothery, Falcon Physiotheray, Marianne truong Phisiotherapist"

    /** The clinic's page on its booking platform, starting with https://. While empty, the site shows the preview form. */
    val bookingUrl = ""

    val hours = listOf(
        Text("Monday to Thursday", "Du lundi au jeudi", "Thứ Hai đến thứ Năm") to
            Text("7 am to 8 pm", "7 h à 20 h", "7:00 đến 20:00"),
        Text("Friday", "Vendredi", "Thứ Sáu") to
            Text("7 am to 5 pm", "7 h à 17 h", "7:00 đến 17:00"),
        Text("Saturday", "Samedi", "Thứ Bảy") to
            Text("9 am to 2 pm", "9 h à 14 h", "9:00 đến 14:00"),
        Text("Sunday and holidays", "Dimanche et jours fériés", "Chủ Nhật và ngày lễ") to
            Text("Closed", "Fermé", "Nghỉ"),
    )

    /** The calculator in site.js has its own copy of the first two fees. */
    val fees = listOf(
        Fee(Text("First assessment", "Première évaluation", "Khám lần đầu"), 60, 145),
        Fee(Text("Follow-up", "Suivi", "Tái khám"), 40, 100),
        Fee(Text("Video follow-up", "Suivi par vidéo", "Tái khám qua video"), 30, 80),
        Fee(Text("Phone chat before you book", "Appel avant de réserver", "Trao đổi qua điện thoại trước khi đặt hẹn"), 10, 0),
    )
}

/** One kind of visit. A [dollars] of 0 is shown as free. */
data class Fee(val visit: Text, val minutes: Int, val dollars: Int) {
    val length = Text("$minutes min", "$minutes min", "$minutes phút")
    val price = if (dollars == 0) Text("Free", "Gratuit", "Miễn phí")
        else Text("\$$dollars", "$dollars\u00A0\$", "\$$dollars")
}
