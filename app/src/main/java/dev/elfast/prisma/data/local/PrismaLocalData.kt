package dev.elfast.prisma.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import androidx.room.Upsert
import dev.elfast.prisma.model.MediaItem
import dev.elfast.prisma.model.MediaType
import dev.elfast.prisma.model.PersonCredit
import dev.elfast.prisma.model.WatchEvent
import kotlinx.coroutines.flow.Flow
import org.json.JSONArray
import org.json.JSONObject

@Entity(
    tableName = "media_items",
    indices = [Index(value = ["mediaType", "tmdbId"], unique = true)]
)
data class MediaEntity(
    @PrimaryKey val mediaId: String,
    val tmdbId: Long?,
    val mediaType: String,
    val title: String,
    val originalTitle: String,
    val releaseDate: String,
    val countryCode: String,
    val runtime: String,
    val genres: List<String>,
    val status: String,
    val overview: String,
    val palette: List<Long>,
    val collection: String?,
    val people: List<PersonCredit>,
    val recommendationIds: List<String>,
    val posterPath: String?,
    val backdropPath: String?,
    val originalLanguage: String?,
    val voteAverage: Double?,
    val voteCount: Long?,
    val updatedAt: Long
)

@Entity(
    tableName = "pending_entries",
    foreignKeys = [
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["mediaId"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["mediaId"])]
)
data class PendingEntryEntity(
    @PrimaryKey val mediaId: String,
    val createdAt: Long
)

@Entity(
    tableName = "watch_events",
    foreignKeys = [
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["mediaId"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["mediaId", "watchedOn"]), Index(value = ["mediaId"])]
)
data class WatchEventEntity(
    @PrimaryKey val id: String,
    val mediaId: String,
    val watchedOn: String,
    val ratingScore: Int?,
    val createdAt: Long
)

@Entity(
    tableName = "media_ratings",
    foreignKeys = [
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["mediaId"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class MediaRatingEntity(
    @PrimaryKey val mediaId: String,
    val ratingScore: Int,
    val updatedAt: Long
)

@Entity(
    tableName = "personal_lists",
    indices = [Index(value = ["normalizedName"], unique = true)]
)
data class PersonalListEntity(
    @PrimaryKey val listId: String,
    val name: String,
    val normalizedName: String,
    val createdAt: Long
)

@Entity(
    tableName = "personal_list_items",
    primaryKeys = ["listId", "mediaId"],
    foreignKeys = [
        ForeignKey(
            entity = PersonalListEntity::class,
            parentColumns = ["listId"],
            childColumns = ["listId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = MediaEntity::class,
            parentColumns = ["mediaId"],
            childColumns = ["mediaId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["mediaId"]), Index(value = ["listId", "position"])]
)
data class PersonalListItemEntity(
    val listId: String,
    val mediaId: String,
    val position: Int,
    val addedAt: Long
)

@Entity(tableName = "recent_searches")
data class RecentSearchEntity(
    @PrimaryKey val searchKey: String,
    val query: String,
    val usedAt: Long
)

@Dao
interface PrismaDao {
    @Query("SELECT * FROM media_items ORDER BY title COLLATE NOCASE ASC")
    fun observeMedia(): Flow<List<MediaEntity>>

    @Query("SELECT mediaId FROM pending_entries")
    fun observePendingIds(): Flow<List<String>>

    @Query("SELECT * FROM watch_events ORDER BY watchedOn DESC, createdAt DESC")
    fun observeWatchEvents(): Flow<List<WatchEventEntity>>

    @Query("SELECT * FROM media_ratings")
    fun observeMediaRatings(): Flow<List<MediaRatingEntity>>

    @Query("SELECT * FROM personal_lists ORDER BY createdAt ASC")
    fun observeLists(): Flow<List<PersonalListEntity>>

    @Query("SELECT * FROM personal_list_items ORDER BY position ASC, addedAt ASC")
    fun observeListItems(): Flow<List<PersonalListItemEntity>>

    @Query("SELECT * FROM recent_searches ORDER BY usedAt DESC LIMIT 8")
    fun observeRecentSearches(): Flow<List<RecentSearchEntity>>

    @Upsert
    suspend fun upsertMedia(items: List<MediaEntity>)

    @Upsert
    suspend fun upsertMedia(item: MediaEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPendingEntry(entry: PendingEntryEntity)

    @Query("DELETE FROM pending_entries WHERE mediaId = :mediaId")
    suspend fun deletePendingEntry(mediaId: String)

    @Query("SELECT COUNT(*) FROM watch_events WHERE mediaId = :mediaId")
    suspend fun countWatchEvents(mediaId: String): Int

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertWatchEvent(event: WatchEventEntity)

    @Query("DELETE FROM watch_events WHERE mediaId = :mediaId AND id = :eventId")
    suspend fun deleteWatchEvent(mediaId: String, eventId: String)

    @Query("UPDATE watch_events SET ratingScore = :score WHERE mediaId = :mediaId AND id = :eventId")
    suspend fun updateWatchEventRating(mediaId: String, eventId: String, score: Int?)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMediaRating(rating: MediaRatingEntity)

    @Query("DELETE FROM media_ratings WHERE mediaId = :mediaId")
    suspend fun deleteMediaRating(mediaId: String)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertList(list: PersonalListEntity): Long

    @Query("SELECT * FROM personal_lists WHERE normalizedName = :normalizedName LIMIT 1")
    suspend fun findListByNormalizedName(normalizedName: String): PersonalListEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertListItem(item: PersonalListItemEntity)

    @Query("SELECT COALESCE(MAX(position), -1) + 1 FROM personal_list_items WHERE listId = :listId")
    suspend fun nextListPosition(listId: String): Int

    @Query("DELETE FROM personal_list_items WHERE listId = :listId AND mediaId = :mediaId")
    suspend fun deleteListItem(listId: String, mediaId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRecentSearch(search: RecentSearchEntity)

    @Query("DELETE FROM recent_searches WHERE searchKey = :searchKey")
    suspend fun deleteRecentSearch(searchKey: String)

    @Query("DELETE FROM recent_searches")
    suspend fun clearRecentSearches()

    @Query(
        "DELETE FROM recent_searches WHERE searchKey NOT IN " +
            "(SELECT searchKey FROM recent_searches ORDER BY usedAt DESC LIMIT 8)"
    )
    suspend fun pruneRecentSearches()
}

class PrismaConverters {
    @TypeConverter
    fun stringListToJson(values: List<String>): String =
        JSONArray().apply { values.forEach { put(it) } }.toString()

    @TypeConverter
    fun jsonToStringList(value: String): List<String> = runCatching {
        val array = JSONArray(value)
        List(array.length()) { index -> array.getString(index) }
    }.getOrDefault(emptyList())

    @TypeConverter
    fun longListToJson(values: List<Long>): String =
        JSONArray().apply { values.forEach { put(it) } }.toString()

    @TypeConverter
    fun jsonToLongList(value: String): List<Long> = runCatching {
        val array = JSONArray(value)
        List(array.length()) { index -> array.getLong(index) }
    }.getOrDefault(emptyList())

    @TypeConverter
    fun peopleToJson(values: List<PersonCredit>): String =
        JSONArray().apply {
            values.forEach { person ->
                put(
                    JSONObject()
                        .put("name", person.name)
                        .put("role", person.role)
                        .put("initials", person.initials)
                )
            }
        }.toString()

    @TypeConverter
    fun jsonToPeople(value: String): List<PersonCredit> = runCatching {
        val array = JSONArray(value)
        List(array.length()) { index ->
            val person = array.getJSONObject(index)
            PersonCredit(
                name = person.optString("name"),
                role = person.optString("role"),
                initials = person.optString("initials")
            )
        }
    }.getOrDefault(emptyList())
}

@Database(
    entities = [
        MediaEntity::class,
        PendingEntryEntity::class,
        WatchEventEntity::class,
        MediaRatingEntity::class,
        PersonalListEntity::class,
        PersonalListItemEntity::class,
        RecentSearchEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(PrismaConverters::class)
abstract class PrismaDatabase : RoomDatabase() {
    abstract fun prismaDao(): PrismaDao

    companion object {
        @Volatile
        private var instance: PrismaDatabase? = null

        fun getInstance(context: android.content.Context): PrismaDatabase =
            instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    PrismaDatabase::class.java,
                    "prisma-local.db"
                ).build().also { instance = it }
            }
    }
}

fun MediaItem.toEntity(now: Long = System.currentTimeMillis()): MediaEntity =
    MediaEntity(
        mediaId = id,
        tmdbId = tmdbId,
        mediaType = type.name,
        title = title,
        originalTitle = originalTitle,
        releaseDate = releaseDate,
        countryCode = countryCode,
        runtime = runtime,
        genres = genres,
        status = status,
        overview = overview,
        palette = palette,
        collection = collection,
        people = people,
        recommendationIds = recommendationIds,
        posterPath = posterPath,
        backdropPath = backdropPath,
        originalLanguage = originalLanguage,
        voteAverage = voteAverage,
        voteCount = voteCount,
        updatedAt = now
    )

fun MediaEntity.toDomain(): MediaItem =
    MediaItem(
        id = mediaId,
        type = runCatching { MediaType.valueOf(mediaType) }.getOrDefault(MediaType.MOVIE),
        title = title,
        originalTitle = originalTitle,
        releaseDate = releaseDate,
        countryCode = countryCode,
        runtime = runtime,
        genres = genres,
        status = status,
        overview = overview,
        palette = palette,
        collection = collection,
        people = people,
        recommendationIds = recommendationIds,
        tmdbId = tmdbId,
        posterPath = posterPath,
        backdropPath = backdropPath,
        originalLanguage = originalLanguage,
        voteAverage = voteAverage,
        voteCount = voteCount
    )

fun WatchEventEntity.toDomain(): WatchEvent =
    WatchEvent(id = id, watchedOn = watchedOn, ratingScore = ratingScore)
