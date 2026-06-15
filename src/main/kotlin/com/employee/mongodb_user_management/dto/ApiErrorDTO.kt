package com.employee.mongodb_user_management.dto

import org.springframework.http.HttpStatus

data class ApiErrorDTO(
    val code: HttpStatus,
    val message: String,
    val stack : String?
)
