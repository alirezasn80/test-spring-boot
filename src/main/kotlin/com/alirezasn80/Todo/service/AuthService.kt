package com.alirezasn80.Todo.service

import com.alirezasn80.Todo.entity.User
import com.alirezasn80.Todo.repository.UserRepository
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service


@Service
class AuthService(
    private val userRepository: UserRepository
) {

    fun getCurrentUser(): User? {
        val authentication = SecurityContextHolder.getContext().authentication

        val userId = authentication.principal as Long

        return userRepository.findById(userId).orElse(null)
    }

}