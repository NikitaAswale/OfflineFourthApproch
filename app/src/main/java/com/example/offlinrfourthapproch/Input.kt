package com.example.offlinrfourthapproch

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "Input")
data class Input(
    @PrimaryKey(autoGenerate = true)
    val id : Long = 0,
    val username : String,
    val phoneNumber : Int,
    val Gender : String,
    val profession : String
)
