package com.heat.care.admin

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
