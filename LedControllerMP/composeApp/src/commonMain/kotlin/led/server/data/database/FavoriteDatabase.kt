package led.server.data.database

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import led.server.data.dao.FavoriteDao
import led.server.data.entity.FavoriteEntity

@Database(entities = [FavoriteEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class FavoriteDatabase(): RoomDatabase() {
    abstract fun favoriteDao(): FavoriteDao
}

@Suppress("NO_ACTUAL_FOR_EXPECT")
expect object AppDatabaseConstructor : RoomDatabaseConstructor<FavoriteDatabase> {
    override fun initialize(): FavoriteDatabase
}

const val DB_FILE_NAME = "favorites.db"

//companion object {
//    @Volatile
//    private var INSTANCE: FavoriteDatabase? = null
//
//    fun getDatabase(context: Context): FavoriteDatabase  {
//        return INSTANCE ?: synchronized(this) {
//            Room.databaseBuilder(context, FavoriteDatabase::class.java, "favorites_database")
//                .fallbackToDestructiveMigration()
//                .build()
//                .also { INSTANCE = it }
//        }
//    }
//}