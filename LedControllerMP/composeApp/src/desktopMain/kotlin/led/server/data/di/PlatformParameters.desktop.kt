package led.server.data.di

import org.koin.core.module.Module
import org.koin.dsl.module

actual class PlatformParameters {
    actual fun getModule(): Module {
        return module {}
    }
}