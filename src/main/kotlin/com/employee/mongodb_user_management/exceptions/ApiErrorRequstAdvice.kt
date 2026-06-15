package com.employee.mongodb_user_management.exceptions

import com.employee.mongodb_user_management.dto.ApiErrorDTO
import com.employee.mongodb_user_management.errors.ApiErrorException
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ApiErrorRequstAdvice  {

    @ExceptionHandler(ApiErrorException::class)
    fun handler(err: ApiErrorException): ResponseEntity<ApiErrorDTO> {


        val error = ApiErrorDTO(
            code = err.code,
            message =  err.message,
            stack = err.stackTraceToString()
        )

        return ResponseEntity.status(error.code).body(error)
    }
}