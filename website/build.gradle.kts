plugins {
    alias(libs.plugins.kotlinJvm)
}

dependencies {
    implementation(libs.kotlinx.html)
}

val pagesDir = layout.buildDirectory.dir("pages")
val siteDir = layout.buildDirectory.dir("site")

val generatePages = tasks.register<JavaExec>("generatePages") {
    description = "Writes the HTML pages from the Kotlin code."
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass = "com.example.physiotherapy.website.GenerateKt"
    args(pagesDir.get().asFile.path)
    outputs.dir(pagesDir)
}

val buildSite = tasks.register<Sync>("buildSite") {
    group = "website"
    description = "Builds the complete website, ready to upload, in website/build/site."
    from(generatePages)
    from("styles.css", "texts.js", "site.js", "figure.js")
    for (folder in listOf("img", "fonts", "vendor", "woman")) {
        from(folder) {
            into(folder)
            // Notes and original photos; the site uses the drawn logo and marianne.webp
            exclude("FalconLogo.jpg", "mariannePhoto.jpg", "resume.txt")
        }
    }
    into(siteDir)
}

tasks.register<JavaExec>("serve") {
    group = "website"
    description = "Builds the website and serves it at http://127.0.0.1:8080/ until stopped."
    dependsOn(buildSite)
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass = "com.example.physiotherapy.website.ServeKt"
    args(siteDir.get().asFile.path)
}

tasks.assemble { dependsOn(buildSite) }
