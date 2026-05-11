package com.demo.todo

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform