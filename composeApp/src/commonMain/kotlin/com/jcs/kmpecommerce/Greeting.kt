package com.jcs.kmpecommerce

class Greeting {
    private val platform = getPlatform()

    fun greet(): String {
        return "Halo, ${platform.name}!"
    }
}