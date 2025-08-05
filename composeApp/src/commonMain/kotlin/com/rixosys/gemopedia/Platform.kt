package com.rixosys.gemopedia

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform