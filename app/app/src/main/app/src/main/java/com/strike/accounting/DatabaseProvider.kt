package com.strike.accounting

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: StrikeDatabase? = null

    fun getDatabase(context: Context): StrikeDatabase {
        return INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                StrikeDatabase::class.java,
                "strike_accounting.db"
            )
            .build()
            .also { INSTANCE = it }
        }
    }
}
