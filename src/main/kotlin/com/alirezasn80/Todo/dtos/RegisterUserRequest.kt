package com.alirezasn80.Todo.dtos

import com.alirezasn80.Todo.entity.User
import com.alirezasn80.Todo.validation.Lowercase
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class RegisterUserRequest(
    @field:NotBlank(message = "Name required!")
    @field:Size(max = 255, min = 3, message = "Name length incorrect!")
    val name: String?,

    @field:NotBlank(message = "Email required!")
    @field:Email(message = "Email must be valid!")
    @field:Lowercase("Must be lowercase")
    val email: String?,

    @field:NotBlank(message = "Password required!")
    @field:Size(min = 6, max = 24, message = "Password Length incorrect!")
    val password: String?
)


fun User.toRegisterUserRequest() = RegisterUserRequest(
    name = name!!,
    email = email!!,
    password = password!!,
)