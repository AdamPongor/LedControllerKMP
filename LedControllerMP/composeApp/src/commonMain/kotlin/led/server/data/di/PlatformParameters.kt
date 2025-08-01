package led.server.data.di

import org.koin.core.module.Module

expect class PlatformParameters {
    fun getModule(): Module
}