package com.sayyidulluthfi074.tasku.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val judul: String,
    val mataKuliah: String,
    val deadline: Long,
    val isSelesai: Boolean = false
)