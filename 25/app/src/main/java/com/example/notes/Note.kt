package com.example.notes

import androidx.room.Entity
import androidx.room.PrimaryKey

// Entity — одна таблица в базе данных.
// Каждый объект Note — одна строка таблицы

@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val createdAt: Long
)
