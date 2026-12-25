package com.jcw.prisma.data.local

import androidx.room.TypeConverter
import com.jcw.prisma.data.model.CatalogMediaType
import com.jcw.prisma.data.model.TrackingLevel
import java.time.LocalDate

/** Conversiones explícitas para mantener valores de base de datos estables y legibles. */
internal class PrismaRoomConverters {
    @TypeConverter
    fun catalogMediaTypeToDatabase(value: CatalogMediaType): String = value.databaseValue

    @TypeConverter
    fun catalogMediaTypeFromDatabase(value: String): CatalogMediaType =
        CatalogMediaType.fromDatabaseValue(value)

    @TypeConverter
    fun trackingLevelToDatabase(value: TrackingLevel): String = value.databaseValue

    @TypeConverter
    fun trackingLevelFromDatabase(value: String): TrackingLevel =
        TrackingLevel.fromDatabaseValue(value)

    @TypeConverter
    fun localDateToDatabase(value: LocalDate?): String? = value?.toString()

    @TypeConverter
    fun localDateFromDatabase(value: String?): LocalDate? =
        value?.let(LocalDate::parse)
}
