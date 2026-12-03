package com.pratt.bugtracker.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    // CREATE
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(issue: IssueEntity): Long

    // READ (Live stream that the UI watches)
    @Query("SELECT * FROM issues ORDER BY createdAt DESC")
    fun observeAll(): Flow<List<IssueEntity>>

    // READ (Single ticket)
    @Query("SELECT * FROM issues WHERE localId = :id")
    suspend fun getById(id: Long): IssueEntity?

    // READ (Find by server ID)
    @Query("SELECT * FROM issues WHERE remoteId = :remoteId LIMIT 1")
    suspend fun getByRemoteId(remoteId: String): IssueEntity?

    // READ (Find everything that hasn't synced to the server yet)
    @Query("SELECT * FROM issues WHERE syncState != 'SYNCED'")
    suspend fun getPendingSync(): List<IssueEntity>

    // UPDATE
    @Update
    suspend fun update(issue: IssueEntity)

    // DELETE
    @Delete
    suspend fun delete(issue: IssueEntity)
}