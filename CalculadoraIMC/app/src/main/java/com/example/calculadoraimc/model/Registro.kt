package com.example.calculadoraimc.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity("tbl_registros")
data class Registro(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val medicao: String = "",
    val dataMedicao: String = "",
    @ColumnInfo(name = "is_ok") val isOk: Boolean = false
)