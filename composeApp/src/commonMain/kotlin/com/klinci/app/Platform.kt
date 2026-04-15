package com.klinci.app

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform