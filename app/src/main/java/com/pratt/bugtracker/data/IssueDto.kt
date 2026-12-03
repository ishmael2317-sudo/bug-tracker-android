package com.pratt.bugtracker.data

import com.google.gson.annotations.SerializedName

data class IssueDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("priority") val priority: String,
    @SerializedName("status") val status: String,
    @SerializedName("createdAt") val createdAt: Long,
    @SerializedName("updatedAt") val updatedAt: Long
)

// Converts local Database entity -> Internet DTO
fun IssueEntity.toDto() = IssueDto(
    id = remoteId ?: "",
    title = title,
    description = description,
    priority = priority.name,
    status = status.name,
    createdAt = createdAt,
    updatedAt = updatedAt
)

// Converts Internet DTO -> local Database entity
fun IssueDto.toEntity() = IssueEntity(
    remoteId = id,
    title = title,
    description = description,
    priority = Priority.valueOf(priority),
    status = IssueStatus.valueOf(status),
    createdAt = createdAt,
    updatedAt = updatedAt,
    syncState = SyncState.SYNCED
)