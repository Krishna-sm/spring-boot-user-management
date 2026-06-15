package com.employee.mongodb_user_management.repository

import com.employee.mongodb_user_management.dto.UserDTO

interface AuthRepository {
    fun login(email: String, password: String): UserDTO
}