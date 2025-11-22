package dev.carlosivis.clicker

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform