package com.wachira.firebasebackend.data

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wachira.firebasebackend.models.FootballResponse
import com.wachira.firebasebackend.models.StandingResponse
import com.wachira.firebasebackend.models.TeamResponse
import kotlinx.coroutines.launch

class FootballViewModel : ViewModel() {
    private val apiService = FootballApiService.create()
    private val manUtdId = 66

    private val _teamData = mutableStateOf<TeamResponse?>(null)
    val teamData: State<TeamResponse?> = _teamData

    private val _matchesData = mutableStateOf<FootballResponse?>(null)
    val matchesData: State<FootballResponse?> = _matchesData

    private val _standingsData = mutableStateOf<StandingResponse?>(null)
    val standingsData: State<StandingResponse?> = _standingsData

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    init {
        fetchManUtdData()
    }

    fun fetchManUtdData() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                // Fetch all data in parallel or sequence
                _teamData.value = apiService.getTeam(manUtdId)
                _matchesData.value = apiService.getTeamMatches(manUtdId)
                _standingsData.value = apiService.getStandings()
            } catch (e: Exception) {
                _error.value = "Failed to update: ${e.message}. Check API key."
            } finally {
                _isLoading.value = false
            }
        }
    }
}
