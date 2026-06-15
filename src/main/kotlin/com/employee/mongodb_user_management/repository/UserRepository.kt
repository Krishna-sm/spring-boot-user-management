package com.employee.mongodb_user_management.repository

import com.employee.mongodb_user_management.dto.AddUserDTO
import com.employee.mongodb_user_management.dto.UpdateUserDTO
import com.employee.mongodb_user_management.dto.UserDTO
import org.bson.types.ObjectId

interface  UserRepository {

    fun create(addUserDTO: AddUserDTO) : UserDTO
    fun getAll() : List<UserDTO>
    fun updateUser(id: ObjectId, updateUserDTO: UpdateUserDTO) : UserDTO
    fun deleteUser(id: ObjectId) : UserDTO

}