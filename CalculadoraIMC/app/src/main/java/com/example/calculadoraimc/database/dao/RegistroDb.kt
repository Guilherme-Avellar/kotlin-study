package com.example.calculadoraimc.database.dao

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.calculadoraimc.model.Registro

@Database(
    entities = [Registro::class],
    version = 1
)
abstract class RegistroDb: RoomDatabase() {

    abstract fun registroDao(): RegistroDao

    // Tudo que estiver dentro de um bloco com "companion object"
    // é estático, da própria classe.
    companion object {
        private lateinit var instance: RegistroDb

        // Técnica Singleton. Consiste em criar apenas 1 instância do banco de dados, utilizando
        // essa intância pra outros acessos enquanto estiver aberta. Dessa forma economiza recursos
        // computacionais, como memória, processamento etc.
        fun getDatabase(context: Context): RegistroDb {
            if (!::instance.isInitialized) {
                instance = Room
                    .databaseBuilder(
                        context,
                        RegistroDb::class.java,
                        "registro_db"
                    )
                    .allowMainThreadQueries()
                    .fallbackToDestructiveMigration()
                    .build()
            }
            return instance
        }
    }
}
