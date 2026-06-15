package com.employee.mongodb_user_management.dto

import com.employee.mongodb_user_management.entity.UserEntity

data class AddUserDTO(
    val username : String,
    var password : String,
    var email : String,
    var salary : Double
)


fun AddUserDTO.toEntity( hashPassword: String?) = UserEntity(
    username = this.username,
    password = hashPassword!!,
    email = this.email,
    salary = this.salary
)