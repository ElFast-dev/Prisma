package dev.elfast.prisma.data.local

import androidx.room.TypeConverter
import dev.elfast.prisma.domain.model.LibraryStatus
import dev.elfast.prisma.domain.model.MediaType

class PrismaConverters {
    @TypeConverter
    fun mediaTypeToString(value: MediaType): String = value.name

    @TypeConverter
    fun stringToMediaType(value: String): MediaType = MediaType.valueOf(value)

    @TypeConverter
    fun libraryStatusToString(value: LibraryStatus): String = value.name

    @TypeConverter
    fun stringToLibraryStatus(value: String): LibraryStatus = LibraryStatus.valueOf(value)
}
