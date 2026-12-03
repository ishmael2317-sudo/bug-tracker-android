package com.pratt.bugtracker.data

import kotlinx.coroutines.flow.Flow

class IssueRepository(
    private val dao: IssueDao,
    private val api: IssueApi,
    private val syncScheduler: SyncScheduler
) {
    // The UI will watch this live stream of data
    val allIssues: Flow<List<IssueEntity>> = dao.observeAll()

    suspend fun createIssue(issue: IssueEntity): Long {
        val id = dao.insert(issue.copy(syncState = SyncState.PENDING_CREATE))
        syncScheduler.enqueueSync() // Tell background worker to sync
        return id
    }

    suspend fun updateIssue(issue: IssueEntity) {
        dao.update(issue.copy(
            updatedAt = System.currentTimeMillis(),
            syncState = SyncState.PENDING_UPDATE
        ))
        syncScheduler.enqueueSync()
    }

    suspend fun deleteIssue(issue: IssueEntity) {
        dao.update(issue.copy(syncState = SyncState.PENDING_DELETE))
        syncScheduler.enqueueSync()
    }
}