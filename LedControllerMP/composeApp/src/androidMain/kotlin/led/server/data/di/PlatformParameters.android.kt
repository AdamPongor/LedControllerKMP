package led.server.data.di

import android.content.Context
import org.koin.core.module.Module
import org.koin.dsl.module

actual class PlatformParameters(
    val context : Context
) {
    actual fun getModule(): Module {
        return module {
            single {
                context
            }
        }
    }
}