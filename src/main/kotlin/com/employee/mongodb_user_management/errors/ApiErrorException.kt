package com.employee.mongodb_user_management.errors

import org.springframework.http.HttpStatus

class ApiErrorException(val code: HttpStatus, override val message: String) : RuntimeException(message)