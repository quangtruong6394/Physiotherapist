package com.example.physiotherapy.website

import com.example.physiotherapy.website.pages.allPages
import com.example.physiotherapy.website.pages.pageAddress
import java.io.File

/** Writes every page into the folder given as the first argument. */
fun main(args: Array<String>) {
    val folder = File(args[0])
    folder.deleteRecursively()
    folder.mkdirs()
    for (page in allPages) {
        val file = File(folder, page.file)
        file.parentFile.mkdirs()
        file.writeText(page.render())
    }
    // The list of pages to give Google Search Console
    File(folder, "sitemap.xml").writeText(allPages.joinToString("\n", "<?xml version=\"1.0\" encoding=\"UTF-8\"?>\n<urlset xmlns=\"http://www.sitemaps.org/schemas/sitemap/0.9\">\n", "\n</urlset>\n") {
        "<url><loc>${pageAddress(it.language, it.slug)}</loc></url>"
    })
    println("Wrote ${allPages.size} pages to $folder")
}
