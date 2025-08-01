package led.server

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform