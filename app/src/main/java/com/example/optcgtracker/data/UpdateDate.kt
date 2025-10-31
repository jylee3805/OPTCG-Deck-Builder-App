package com.example.optcgtracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "updateDate")
data class UpdateDate(
    @PrimaryKey
    val ID: Int = 0,
    val lastUpdated: Long = 0L,
)

