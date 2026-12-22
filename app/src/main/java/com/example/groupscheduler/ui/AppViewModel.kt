package com.example.groupscheduler.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.groupscheduler.data.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AppViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = AppDatabase.get(app).dao()

    val groups: Flow<List<Group>> = dao.getGroups()
    val allMembers: Flow<List<Member>> = dao.getAllMembers()

    fun membersOf(groupId: Long): Flow<List<Member>> = dao.getMembers(groupId)

    fun addGroup(name: String, week: Int) = viewModelScope.launch {
        dao.insertGroup(Group(name = name, weekNumber = week))
    }

    fun updateGroup(group: Group) = viewModelScope.launch {
        dao.updateGroup(group)
    }

    fun deleteGroup(group: Group) = viewModelScope.launch {
        dao.deleteGroup(group)
    }

    fun addMember(groupId: Long, name: String) = viewModelScope.launch {
        dao.insertMember(Member(groupId = groupId, name = name))
    }

    fun deleteMember(member: Member) = viewModelScope.launch {
        dao.deleteMember(member)
    }
}
