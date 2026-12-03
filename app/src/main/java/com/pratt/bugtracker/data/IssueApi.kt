package com.pratt.bugtracker.data

import retrofit2.http.*

interface IssueApi {
    @GET("issues")
    suspend fun getIssues(): List<IssueDto>

    @POST("issues")
    suspend fun createIssue(@Body body: IssueDto): IssueDto

    @PUT("issues/{id}")
    suspend fun updateIssue(@Path("id") id: String, @Body body: IssueDto): IssueDto

    @DELETE("issues/{id}")
    suspend fun deleteIssue(@Path("id") id: String)
}