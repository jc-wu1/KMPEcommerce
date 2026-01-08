package com.jcs.kmpecommerce

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform