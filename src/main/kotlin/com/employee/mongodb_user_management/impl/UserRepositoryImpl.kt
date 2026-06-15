package com.employee.mongodb_user_management.impl

import com.employee.mongodb_user_management.dto.AddUserDTO
import com.employee.mongodb_user_management.dto.UpdateUserDTO
import com.employee.mongodb_user_management.dto.UserDTO
import com.employee.mongodb_user_management.dto.toEntity
import com.employee.mongodb_user_management.entity.UserEntity
import com.employee.mongodb_user_management.entity.toDTO
import com.employee.mongodb_user_management.entity.update
import com.employee.mongodb_user_management.errors.ApiErrorException
import com.employee.mongodb_user_management.repository.UserRepository
import com.employee.mongodb_user_management.services.UserService
import org.bson.types.ObjectId
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryImpl(private  val userService: UserService, val passwordEncoder: PasswordEncoder) : UserRepository {
    override fun create(addUserDTO: AddUserDTO): UserDTO {



        // check user exist or not based on user email
        if(userService.existsByEmail(addUserDTO.email)){
            throw ApiErrorException(HttpStatus.BAD_REQUEST,"User Already Exists")
        }

    val user = addUserDTO.toEntity( passwordEncoder.encode(addUserDTO.password));
        val result : UserEntity =   userService.save(user)
        return  result.toDTO()

    }


    override fun getAll(): List<UserDTO> {
        val users = userService.findAll().map { it.toDTO() }.toList()
        return  users
    }

    override fun updateUser(id: ObjectId, updateUserDTO: UpdateUserDTO): UserDTO {

        val user: UserEntity = userService.findById(id.toString()).orElseThrow{
            throw ApiErrorException(HttpStatus.BAD_REQUEST,"User with ID $id does not exist")
        }
        return  userService.save(user.update(updateUserDTO)).toDTO()

    }

    override fun deleteUser(id: ObjectId): UserDTO {
        val user: UserEntity = userService.findById(id.toString()).orElseThrow{
            throw ApiErrorException(HttpStatus.BAD_REQUEST,"User with ID $id does not exist")
        }
        userService.deleteById(id.toString())
        return  user.toDTO()
    }

}