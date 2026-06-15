package com.employee.mongodb_user_management.controllers

import com.employee.mongodb_user_management.dto.LoginUserDTO
import com.employee.mongodb_user_management.dto.UserDTO
import com.employee.mongodb_user_management.impl.AuthRepositoryImpl
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/auth")
class AuthController(private  val authRepositoryImpl: AuthRepositoryImpl) {

    @PostMapping("/login")
    fun loginUser(@RequestBody loginUserDTO: LoginUserDTO) : ResponseEntity<UserDTO> {
        return ResponseEntity.ok(authRepositoryImpl.login(loginUserDTO.email, loginUserDTO.password))
    }

}