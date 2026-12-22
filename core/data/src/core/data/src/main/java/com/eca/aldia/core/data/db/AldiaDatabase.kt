package com.eca.aldia.core.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.eca.aldia.core.data.db.dao.CategoryDao
import com.eca.aldia.core.data.db.dao.OccurrenceDao
import com.eca.aldia.core.data.db.dao.PaymentDao
import com.eca.aldia.core.data.db.dao.ReminderDao
import com.eca.aldia.core.data.db.entity.CategoryEntity
import com.eca.aldia.core.data.db.entity.OccurrenceEntity
import com.eca.aldia.core.data.db.entity.PaymentEntity
import com.eca.aldia.core.data.db.entity.ReminderEntity

/**
 * Base de datos local de AlDía. Los esquemas exportados viven en core/data/schemas
 * y se suben a Git: son la referencia para escribir las migraciones.
 *
 * No se usa fallbackToDestructiveMigration: ante un cambio de versión sin migración
 * la app debe fallar en desarrollo, nunca borrar los datos del usuario.
 */
@Database(
    entities = [
        CategoryEntity::class,
        ReminderEntity::class,
        OccurrenceEntity::class,
        PaymentEntity::class,
    ],
    version = 1,
    exportSchema = true,
)
abstract class AldiaDatabase : RoomDatabase() {

    abstract fun categoryDao(): CategoryDao
    abstract fun reminderDao(): ReminderDao
    abstract fun occurrenceDao(): OccurrenceDao
    abstract fun paymentDao(): PaymentDao

    companion object {
        const val NAME = "aldia.db"

        fun create(context: Context): AldiaDatabase =
            Room.databaseBuilder(context.applicationContext, AldiaDatabase::class.java, NAME).build()

        /** Solo para pruebas: vive en memoria y desaparece al cerrarse. */
        fun inMemory(context: Context): AldiaDatabase =
            Room.inMemoryDatabaseBuilder(context.applicationContext, AldiaDatabase::class.java).build()
    }
}
