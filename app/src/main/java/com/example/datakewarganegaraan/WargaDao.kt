package com.example.datakewarganegaraan

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Delete
import androidx.room.Update

@Dao
interface WargaDao {

    @Insert
    fun insertWarga(warga: Warga)

    @Delete
    fun deleteWarga(warga: Warga)

    @Query("SELECT * FROM warga ORDER BY id DESC")
    fun getAllWarga(): List<Warga>
}
