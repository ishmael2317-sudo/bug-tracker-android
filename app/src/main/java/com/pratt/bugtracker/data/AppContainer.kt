package com.pratt.bugtracker.data

import android.content.Context
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppContainer {
    // We will change this URL later when we set up the fake server!
    private const val BASE_URL = "https://mockapi.io/"

    lateinit var repository: IssueRepository
        private set
    lateinit var syncScheduler: SyncScheduler
        private set

    fun init(context: Context) {
        // If it's already built, don't build it again!
        if (::repository.isInitialized) return

        // 1. Build the Database
        val database = IssueDatabase.get(context)

        // 2. Build the Internet connection
        val api = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(IssueApi::class.java)

        // 3. Put them in the toolbox
        syncScheduler = SyncScheduler(context)
        repository = IssueRepository(database.issueDao(), api, syncScheduler)
    }
}