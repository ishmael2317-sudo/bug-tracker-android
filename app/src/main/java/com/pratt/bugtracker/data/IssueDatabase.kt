package com.pratt.bugtracker.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(entities = [IssueEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class IssueDatabase : RoomDatabase() {

    abstract fun issueDao(): IssueDao

    companion object {
        @Volatile private var INSTANCE: IssueDatabase? = null

        fun get(context: Context): IssueDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    IssueDatabase::class.java,
                    "issue-db"
                ).build().also { INSTANCE = it }
            }
    }
}