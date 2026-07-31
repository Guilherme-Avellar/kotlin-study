package com.example.calculadoraimc.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.calculadoraimc.model.Registro

// Quem implementa essa interface (RegistroDao) é a biblioteca Room, mais precisamente,
// o processador de anotações do Room em tempo de compilação (KSP/kapt).
// RegistroDb.kt é onde a classe kotlin vai herdar a classe da biblioteca room, que possui
// as funcionalidades. Visivelmente quem está usando essa interface é RegistroDb.kt
// que é chamada no arquivo RegistroRepository.kt

@Dao
interface RegistroDao {

    @Insert
    fun salvar(registro: Registro): Long

    @Update
    fun atualizar(registro: Registro): Int

    @Delete
    fun excluir(registro: Registro): Int

    @Query("SELECT * FROM tbl_registros WHERE id = :id")
    fun buscarRegistroPeloId(id: Long): Registro

    @Query("SELECT * FROM tbl_registros ORDER BY medicao ASC")
    fun listarRegistros(): List<Registro>

}