package com.alirezasn80.Todo.controller

import com.alirezasn80.Todo.dtos.UserDto
import com.alirezasn80.Todo.dtos.toUserDto
import com.alirezasn80.Todo.exceptions.NotFoundException
import com.alirezasn80.Todo.repository.UserRepository
import com.alirezasn80.Todo.service.JwtService
import jakarta.validation.Valid
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/auth")
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val jwtService: JwtService,
    private val userRepository: UserRepository
) {

    @PostMapping("/login")
    fun login(
        @Valid @RequestBody request: LoginRequest
    ): ResponseEntity<JwtResponse> {
        authenticationManager
            .authenticate(UsernamePasswordAuthenticationToken(request.email, request.password))


        val user = userRepository.findByEmail(request.email) ?: throw NotFoundException("Email does not exist!")
        val accessToken = jwtService.generateAccessToken(user)
        val refreshToken = jwtService.generateRefreshToken(user)

        jwtService.storeRefreshToken(user, refreshToken)

        val jwtResponse = JwtResponse(accessToken, refreshToken)
        return ResponseEntity.ok(jwtResponse)
    }

    @PostMapping("/refresh")
    fun refresh(@RequestBody request: RefreshRequest): ResponseEntity<Any> {

        if (!jwtService.validateRefreshToken(request.refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(mapOf("Error" to "Invalid refresh token "))
        }

        val userId = jwtService.getUserIdFromToken(request.refreshToken)

        val user = userRepository.findById(userId).orElse(null) ?: throw NotFoundException("UserId not found!")

        jwtService.deleteToken(request.refreshToken)

        val newAccessToken = jwtService.generateAccessToken(user)
        val newRefreshToken = jwtService.generateRefreshToken(user)

        jwtService.storeRefreshToken(user, newRefreshToken)

        return ResponseEntity.ok(JwtResponse(newAccessToken, newRefreshToken))
    }

    @GetMapping("/me")
    fun me(): ResponseEntity<UserDto> {
        val authentication = SecurityContextHolder.getContext().authentication
        val userId = (authentication.principal) as Long

        val user = userRepository.findById(userId).orElse(null) ?: throw NotFoundException("Email Not Found")

        return ResponseEntity.ok(user.toUserDto())
    }

    //requests--------------------

    data class LoginRequest(

        @field:Email(message = "incorrect email!")
        @field:NotBlank(message = "email can't be empty!")
        val email: String,

        @field:NotBlank(message = "password can't be empty!")
        val password: String
    )

    data class RefreshRequest(
        val refreshToken: String
    )

    // responses -------------

    data class JwtResponse(
        val accessToken: String = "",
        val refreshToken: String = "",
    )
}

