package com.example.offlinrfourthapproch

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface InputDao {

    @Query("SELECT * FROM Input ORDER BY id DESC")
    fun getAllInput() : Flow<List<Input>>

    @Insert()
    suspend fun getInsert(input: Input)

    @Query("DELETE FROM Input WHERE id = :id")
    suspend fun deleteInputById(id: Long)

}