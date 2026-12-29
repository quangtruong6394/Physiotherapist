package com.example.physiotherapy.website

import com.example.physiotherapy.website.pages.allPages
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
    println("Wrote ${allPages.size} pages to $folder")
}
