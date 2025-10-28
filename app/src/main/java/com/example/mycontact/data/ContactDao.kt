package com.example.mycontact.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update

//interface yg digunakan utk komunikasi antar table

@Dao
interface ContactDao {
    //buat fungsi utk  insert data dengan keyword insert
    @Insert
    suspend fun insert(contact: Contact): Long

    //fungsi utk update
    @Update
    suspend fun update(contact: Contact)

    //fungsi utk delete
    @Delete
    suspend fun delete(contact: Contact)

    @Query("SELECT * FROM contacts ORDER BY name ASC")
    suspend fun getAll(): List<Contact>
}