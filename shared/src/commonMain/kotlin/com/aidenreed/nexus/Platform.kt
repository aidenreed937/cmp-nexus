package com.aidenreed.nexus

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform