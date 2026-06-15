package com.employee.mongodb_user_management.exceptions

import com.employee.mongodb_user_management.errors.ApiErrorException
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class RuntimeExceptions {

    @ExceptionHandler(Exception::class)
    fun handler(
        exception: Exception,
        request: HttpServletRequest
    ): ResponseEntity<Map<String, Any?>> {

        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                mapOf(
                    "message" to exception.message,
                    "code" to HttpStatus.INTERNAL_SERVER_ERROR.value(),
                    "path" to request.requestURI
                )
            )
    }
}