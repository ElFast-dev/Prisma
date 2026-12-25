package com.jcw.prisma.data.local

import android.content.Context
import androidx.room.Room

/** Proveedor singleton ligado al proceso; siempre utiliza applicationContext. */
object PrismaDatabaseProvider {
    @Volatile
    private var instance: PrismaDatabase? = null

    fun get(context: Context): PrismaDatabase =
        instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                PrismaDatabase::class.java,
                PrismaDatabase.DATABASE_NAME
            ).build().also { database ->
                instance = database
            }
        }
}
