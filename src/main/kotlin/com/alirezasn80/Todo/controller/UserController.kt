package com.alirezasn80.Todo.controller

import com.alirezasn80.Todo.dtos.*
import com.alirezasn80.Todo.exceptions.NotFoundException
import com.alirezasn80.Todo.repository.UserRepository
import jakarta.validation.Valid
import org.springframework.data.domain.Sort
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/users")
class UserController(
    private val repository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    @GetMapping
    fun getAllUsers(
        @RequestParam(required = false, defaultValue = "") sort: String
    ): List<UserDto> {
        val validSort = sort.takeIf { it in listOf("name", "email") } ?: "name"
        return repository.findAll(Sort.by(validSort)).map { it.toUserDto() }
    }

    @GetMapping("/{id}")
    fun getUser(@PathVariable id: Long): ResponseEntity<UserDto> {
        val user = repository.findById(id).orElse(null)
        return if (user == null) {
            ResponseEntity.notFound().build()
        } else {
            ResponseEntity.ok(user.toUserDto())
        }
    }

    @PostMapping
    fun registerUser(
        @Valid @RequestBody request: RegisterUserRequest
    ): ResponseEntity<*> {

        if (repository.existsByEmail(request.email!!))
           return ResponseEntity.badRequest().body(mapOf("Error" to "Email already exist!"))

        val user = request.toUser()
        user.password=passwordEncoder.encode(request.password)
       repository.save(user)
        return ResponseEntity.ok(user.toUserDto())
    }

    @PutMapping("/{id}")
    fun updateUser(
        @PathVariable id: Long,
        @RequestBody request: UpdateUserRequest
    ): ResponseEntity<UserDto>? {
        val user = repository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()

        user.update(request)
        val updatedUser = repository.save(user)

        return ResponseEntity.ok(updatedUser.toUserDto())
    }

    @DeleteMapping("/{id}")
    fun deleteUser(
        @PathVariable id: Long
    ): ResponseEntity<Void> {
        val user = repository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        repository.delete(user)
        return ResponseEntity.noContent().build()
    }

    @PostMapping("/{id}/change-password")
    fun changePassword(
        @PathVariable id: Long,
        @RequestBody request: ChangePasswordRequest
    ): ResponseEntity<Void> {
        val user = repository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()

        if (user.password != request.oldPassword) {
            return ResponseEntity(HttpStatus.UNAUTHORIZED)
        }
        user.changePassword(request)
        repository.save(user)
        return ResponseEntity.noContent().build()
    }

}