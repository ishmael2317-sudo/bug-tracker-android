package com.pratt.bugtracker.data

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "issues",
    indices = [Index(value = ["remoteId"], unique = true)]
)
data class IssueEntity(
    @PrimaryKey(autoGenerate = true) val localId: Long = 0,
    val remoteId: String? = null,
    val title: String,
    val description: String,
    val priority: Priority,
    val status: IssueStatus,
    val createdAt: Long,
    val updatedAt: Long = System.currentTimeMillis(),
    val syncState: SyncState = SyncState.PENDING_CREATE
)

enum class Priority { LOW, MEDIUM, HIGH, CRITICAL }
enum class IssueStatus { OPEN, IN_PROGRESS, CLOSED }
enum class SyncState { PENDING_CREATE, PENDING_UPDATE, PENDING_DELETE, SYNCED }