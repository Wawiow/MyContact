package com.example.mycontact.data

import androidx.room.Entity
import androidx.room.PrimaryKey

//data class
//ini adalah skema dari sebuah data
//sekaligus sebagai blueprint sebuah data

@Entity(tableName = "contacts")
data class Contact (
    //buat primary key dantipe data long lalu diberi default value 0
    @PrimaryKey(true) val id: Long = 0,
    val name: String,
    val phone: String
)

