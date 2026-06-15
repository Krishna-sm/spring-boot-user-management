package com.employee.mongodb_user_management.services

import com.employee.mongodb_user_management.entity.UserEntity
import org.springframework.data.mongodb.repository.MongoRepository
import org.springframework.stereotype.Service

@Service
interface  UserService : MongoRepository<UserEntity, String> {

    fun existsByEmail(email: String): Boolean

    fun findByEmail(email: String): UserEntity
}