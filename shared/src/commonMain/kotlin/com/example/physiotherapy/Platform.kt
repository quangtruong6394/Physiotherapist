package com.example.physiotherapy

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
