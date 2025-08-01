package led.server.data.database

import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import led.server.data.di.PlatformParameters
import java.io.File

actual fun databaseBuilder(platformParameters: PlatformParameters): RoomDatabase.Builder<FavoriteDatabase> {
    val dbFile = File(System.getProperty("java.io.tmpdir"), DB_FILE_NAME)
    return Room.databaseBuilder<FavoriteDatabase>(
        name = dbFile.absolutePath,
    )
        .setDriver(BundledSQLiteDriver())
}