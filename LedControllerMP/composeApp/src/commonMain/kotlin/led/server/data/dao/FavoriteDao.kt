package led.server.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import led.server.data.entity.FavoriteEntity

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorite ORDER BY id")
    fun getAll(): Flow<List<FavoriteEntity>>

    @Query("DELETE FROM favorite")
    suspend fun clearAll(): Int

    @Delete
    suspend fun delete(newsEntity: FavoriteEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(newsEntity: FavoriteEntity)

    @Update
    suspend fun update(newsEntity: FavoriteEntity)
}