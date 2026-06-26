package com.example.offlinrfourthapproch

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideInputDatabase(@ApplicationContext context: Context): InputDatabase {
        return Room.databaseBuilder(
            context,
            InputDatabase::class.java,
            "note_database"
        ).fallbackToDestructiveMigration(dropAllTables = true).build()
    }

    @Provides
    fun provideInputDao(database: InputDatabase): InputDao {
        return database.InputDao()
    }

}