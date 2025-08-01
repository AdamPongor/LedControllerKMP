package led.server.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite")
data class FavoriteEntity (
    @ColumnInfo(name = "id") @PrimaryKey(autoGenerate = true) var id: Long? = null,
    @ColumnInfo(name = "name") var name: String,
    @ColumnInfo(name = "effect") var effect: Int,
    @ColumnInfo(name = "effectColor") var effectColor: Int,
    @ColumnInfo(name = "extra") var extra: Int,
    @ColumnInfo(name = "extraColor") var extraColor: Int,
    @ColumnInfo(name = "parameters") var params: String,
    @ColumnInfo(name = "extraParameters") var extraParams: String,
)