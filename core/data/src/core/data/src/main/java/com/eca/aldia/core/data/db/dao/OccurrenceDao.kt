package com.eca.aldia.core.data.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.eca.aldia.core.data.db.entity.OccurrenceEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OccurrenceDao {

    /** Devuelve el id nuevo, o -1 si ya existía una ocurrencia con el mismo (reminderId, dueAt). */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(occurrence: OccurrenceEntity): Long

    @Update
    suspend fun update(occurrence: OccurrenceEntity)

    @Query("SELECT * FROM occurrences WHERE id = :id")
    suspend fun getById(id: Long): OccurrenceEntity?

    @Query("SELECT * FROM occurrences WHERE reminderId = :reminderId AND status = 'OPEN' ORDER BY dueAt")
    suspend fun getOpenByReminder(reminderId: Long): List<OccurrenceEntity>

    /** Abiertas con vencimiento antes de [until]: incluye las ya vencidas. Base de la pantalla Hoy. */
    @Query("SELECT * FROM occurrences WHERE status = 'OPEN' AND dueAt < :until ORDER BY dueAt")
    fun observeOpenDueBefore(until: String): Flow<List<OccurrenceEntity>>
}
