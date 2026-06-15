package com.employee.mongodb_user_management.impl

import com.employee.mongodb_user_management.dto.UserDTO
import com.employee.mongodb_user_management.entity.toDTO
import com.employee.mongodb_user_management.errors.ApiErrorException
import com.employee.mongodb_user_management.repository.AuthRepository
import com.employee.mongodb_user_management.services.UserService
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Repository

@Repository
class AuthRepositoryImpl(private  val passwordEncoder : PasswordEncoder, private  val userService: UserService) : AuthRepository {
    override fun login(
        email: String,
        password: String
    ): UserDTO {

        if(!userService.existsByEmail(email)){
                throw ApiErrorException(HttpStatus.BAD_REQUEST, "Email doesn't exist")
        }
        val  user = userService.findByEmail(email)

        val isMatch = passwordEncoder.matches(password,user.password,)

        if(!isMatch){
            throw ApiErrorException(HttpStatus.BAD_REQUEST, "Password doesn't match")
        }
        return  user.toDTO()

    }

}