# Clinic website

The pages are written in Kotlin with [kotlinx.html](https://github.com/Kotlin/kotlinx.html). Gradle turns them into the HTML files that browsers need.

Run from the project folder (on Windows use `.\gradlew.bat`):

- `./gradlew :website:serve` builds the site and serves it at http://127.0.0.1:8080/ until you stop it.
- `./gradlew :website:buildSite` builds the site into `website/build/site`. **Upload that folder** to a web host.

Page addresses have no `.html`: the fees page is `/fees/`, built as `fees/index.html`. Because of this, view the site through `serve` or a web host, not by opening the files directly.

After any change, build again and refresh the browser. Don't edit files in `build`: they are replaced each time.

## Languages

Every page is in French (`/fees/`), English (`/en/fees/`) and Vietnamese (`/vi/fees/`). The site opens in French; the `folder` values in `Language.kt` decide this. The last menu item (a globe with FR, EN or VI) opens the same page in another language.

In the Kotlin code the three versions sit together, always in the order English, French, Vietnamese: `t("Fees", "Tarifs", "Chi phí")`. The words used by `site.js` are in `texts.js`, in the same three languages. When you change one language, change the others too.

Booking requests always reach the clinic with English labels, plus the visitor's language (`en`, `fr` or `vi`).

## Where things are

Kotlin code is in `src/main/kotlin/com/example/physiotherapy/website`:

- `Clinic.kt`: name, address, phone, email, fees and hours. The name, email, fees and hours are still placeholders.
- `Language.kt`: the list of languages and the `t(...)` helper.
- `pages/Layout.kt`: the header, menu, footer and shared page layout.
- `pages/Falcon.kt`: the logo and the flying falcons.
- `pages/*Page.kt`: one file for each page.
- `Generate.kt` writes the pages; `Serve.kt` is the local server.

In this folder:

- `styles.css`: the design.
- `texts.js`: joint advice, treatment cards and messages, in three languages.
- `site.js`: the buttons, menu, booking form and calculator. Its `FEES` must match `Clinic.kt`.
- `img/*.webp`, one for each area and treatment card: CC0 stock photos, cropped to 700 × 800. To change one, save a photo of that size under the same name. The people are models, not patients. Sources:
  - `neck`: Christian Mackie, https://stocksnap.io/photo/woman-closeup-ODQFVUKLVX
  - `shoulder`: Matt Moloney, https://stocksnap.io/photo/arm-stretch-UF4ECSF4XS
  - `elbow`: https://www.rawpixel.com/image/6042130/photo-image-public-domain-person-woman
  - `wrist`: Healthy Living, https://stocksnap.io/photo/woman-yoga-VCYTBKC78L
  - `back`: https://www.rawpixel.com/image/5947462/free-public-domain-cc0-photo
  - `hip`: Burst, https://stocksnap.io/photo/woman-yoga-TL7LKEE0HR
  - `knee`: Matt Moloney, https://stocksnap.io/photo/female-fitness-IF3TUZPQNY
  - `ankle`: Healthy Living, https://stocksnap.io/photo/tying-shoe-ZAIWKLWEYA
  - `run`: Burst, https://stocksnap.io/photo/woman-running-J5OPJDPN2R
  - `reach`: Healthy Living, https://stocksnap.io/photo/woman-yoga-YMOJD51565
  - `sore`: Healthy Living, https://stocksnap.io/photo/arm-stretch-WMYBCRCSRU
- `img/marianne.webp`: a cleaned-up, enlarged copy of `mariannePhoto.jpg`, which is only 150 × 150 pixels. To use a better photo, save it as `marianne.webp`, square and at least 600 × 600.
- `img/`, `fonts/` (Figtree, Fraunces, and Be Vietnam Pro for Vietnamese; SIL Open Font License).

## Online booking

The clinic will take bookings on a clinic booking platform. Until its link is added, the home page shows a preview form that tells visitors nothing was sent.

1. Choose a platform that suits the clinic's duties under Quebec's Act respecting health and social services information (chapter R-22.1). If it stores information outside Quebec, the clinic must assess the privacy risks first.
2. Put the clinic's booking page address in `bookingUrl` in `Clinic.kt`. A link to that page then replaces the form.
3. Update `pages/PrivacyPage.kt`, which still describes the form: name the platform and where it stores information. Fill in the highlighted blanks, have it reviewed, and remove the draft note.
4. Build and upload the site, then make and cancel one test booking.

## Quebec rules to settle before going live

- Publish the title and contact details of the person in charge of protecting information (section 102 of the Act). The privacy notice has a blank for this.
- Publish the clinic's information governance policy (section 105). The privacy notice does not replace it.
- Keep the French version at least as complete and easy to find as the English one, and have a French speaker review it.
