package com.employee.mongodb_user_management.controllers

import com.employee.mongodb_user_management.dto.AddUserDTO
import com.employee.mongodb_user_management.dto.UpdateUserDTO
import com.employee.mongodb_user_management.dto.UserDTO
import com.employee.mongodb_user_management.impl.UserRepositoryImpl
import org.apache.catalina.User
import org.apache.coyote.Response
import org.bson.types.ObjectId
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/users")
class UserController(private  val repositoryImpl: UserRepositoryImpl) {

    @GetMapping("/")
    fun index() : ResponseEntity<List<UserDTO>>  {
        return ResponseEntity.ok(repositoryImpl.getAll())
    }


    @PostMapping("/")
    fun create(@RequestBody addUserDTO: AddUserDTO) : ResponseEntity<UserDTO> {
    val response = repositoryImpl.create(addUserDTO)
        return ResponseEntity.ok(response)
    }

    @DeleteMapping("/{id}")
        fun deleteUser(@PathVariable id: ObjectId) : ResponseEntity<UserDTO>{
            return ResponseEntity.ok(repositoryImpl.deleteUser(id))
        }



    @PutMapping("/{id}")
    fun update(@PathVariable id: ObjectId, @RequestBody updateUserDTO: UpdateUserDTO): ResponseEntity<UserDTO> {
        return ResponseEntity.ok(repositoryImpl.updateUser(id, updateUserDTO))
    }
}