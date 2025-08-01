package led.server.data.database

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import led.server.data.di.PlatformParameters

actual fun databaseBuilder(platformParameters: PlatformParameters): RoomDatabase.Builder<FavoriteDatabase> {
    val dbFile = platformParameters.context.getDatabasePath(DB_FILE_NAME)
    return Room.databaseBuilder<FavoriteDatabase>(
        context = platformParameters.context.applicationContext,
        name = dbFile.absolutePath
    )
        .setDriver(BundledSQLiteDriver())
}