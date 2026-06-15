package com.employee.mongodb_user_management.entity

import com.employee.mongodb_user_management.dto.UpdateUserDTO
import com.employee.mongodb_user_management.dto.UserDTO
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "users")
class UserEntity(
    @Id var id: String? = null,
    var username: String,
    var password: String,
    var email: String,
    var salary: Double = 0.0
)


fun UserEntity.toDTO(): UserDTO = UserDTO(
    id = this.id,
    username = this.username,
    email = this.email,
    salary = this.salary
)

fun UserEntity.update(updateUserDTO: UpdateUserDTO): UserEntity {
    updateUserDTO.username?.let { this.username = it }
    updateUserDTO.email?.let { this.email = it }
    updateUserDTO.salary?.let { this.salary = it }

    return this
}