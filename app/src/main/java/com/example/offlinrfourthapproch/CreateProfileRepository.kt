package com.example.offlinrfourthapproch

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CreateProfileRepository @Inject constructor(
    private val inputDao : InputDao
) {

    fun getAllInput() : Flow<List<Input>> = inputDao.getAllInput()

    suspend fun getInsert(username: String, phonenumber : Int, Gender : String, profession : String){
        inputDao.getInsert(
            Input(
                username = username,
                phoneNumber = phonenumber,
                Gender = Gender,
                profession = profession
            )
        )
    }

    suspend fun deleteInputById(id: Long) {
        inputDao.deleteInputById(id)
    }
}