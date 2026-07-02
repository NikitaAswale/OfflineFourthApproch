package com.example.offlinrfourthapproch

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateProfileViewModel @Inject constructor(
    private val repository: CreateProfileRepository
): ViewModel() {

    private val _input = MutableStateFlow<List<Input>>(emptyList())
    val input: StateFlow<List<Input>> = _input

    init {
        viewModelScope.launch {
            repository.getAllInput().collect{
                _input.value = it
            }
        }
    }

    fun insertInput(username : String, phonenumber : Int, Gender: String, profession: String) {
        viewModelScope.launch {
            repository.getInsert(username,phonenumber,Gender,profession)
        }
    }

    fun deleteNotes(id: Long) {
        viewModelScope.launch {
            repository.deleteInputById(id)
        }
    }
}