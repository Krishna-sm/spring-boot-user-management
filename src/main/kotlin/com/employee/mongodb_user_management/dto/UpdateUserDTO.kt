package com.employee.mongodb_user_management.dto

data class UpdateUserDTO(
    val username:String?= null,
    val email:String?= null,
    val salary:Double? = null
)
