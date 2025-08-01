package led.server.data.database

import androidx.room.RoomDatabase
import led.server.data.di.PlatformParameters

expect fun databaseBuilder(platformParameters: PlatformParameters) : RoomDatabase.Builder<FavoriteDatabase>