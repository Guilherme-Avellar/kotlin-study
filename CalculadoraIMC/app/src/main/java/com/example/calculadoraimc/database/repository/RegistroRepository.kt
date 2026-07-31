package com.example.calculadoraimc.database.repository

import android.content.Context
import com.example.calculadoraimc.database.dao.RegistroDb
import com.example.calculadoraimc.model.Registro

class RegistroRepository(context: Context) {

    var db = RegistroDb.getDatabase(context).registroDao()

    fun salvar(registro: Registro): Long {
        return db.salvar(registro)
    }

    fun atualizar(registro: Registro): Int {
        return db.atualizar(registro)
    }

    fun excluir(registro: Registro): Int {
        return db.excluir(registro)
    }

    fun listarRegistros(): List<Registro> {
        return db.listarRegistros()
    }

    fun buscarRegistroPeloId(id: Long): Registro {
        return db.buscarRegistroPeloId(id)
    }

}