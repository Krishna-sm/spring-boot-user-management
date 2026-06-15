package com.employee.mongodb_user_management.dto

data class UserDTO(
    val id:String?=null,
    val username : String,
    val email : String,
    val salary : Double
)
