package com.pratt.bugtracker.data

import androidx.room.TypeConverter

class Converters {
    @TypeConverter fun priorityToString(p: Priority): String = p.name
    @TypeConverter fun stringToPriority(s: String): Priority = Priority.valueOf(s)

    @TypeConverter fun statusToString(s: IssueStatus): String = s.name
    @TypeConverter fun stringToStatus(s: String): IssueStatus = IssueStatus.valueOf(s)

    @TypeConverter fun syncToString(s: SyncState): String = s.name
    @TypeConverter fun stringToSync(s: String): SyncState = SyncState.valueOf(s)
}