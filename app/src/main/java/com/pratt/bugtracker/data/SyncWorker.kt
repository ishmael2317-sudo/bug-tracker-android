package com.pratt.bugtracker.data

import android.content.Context
import androidx.work.*

class SyncScheduler(private val context: Context) {
    fun enqueueSync() {
        val request = OneTimeWorkRequestBuilder<SyncWorker>()
            .setConstraints(Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build())
            .setBackoffCriteria(BackoffPolicy.EXPONENTIAL, 30, java.util.concurrent.TimeUnit.SECONDS)
            .build()
        WorkManager.getInstance(context).enqueueUniqueWork("issue-sync", ExistingWorkPolicy.KEEP, request)
    }
}