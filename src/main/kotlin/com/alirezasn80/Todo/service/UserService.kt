package com.alirezasn80.Todo.service

import com.alirezasn80.Todo.repository.UserRepository
import org.springframework.security.core.userdetails.User
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service


@Service
class UserService(
    private val userRepository: UserRepository
) : UserDetailsService {



    override fun loadUserByUsername(email: String?): UserDetails {
        val user = userRepository.findByEmail(email!!) ?: throw UsernameNotFoundException("User Not Found!")

        return User(
            user.name,
            user.password,
            emptyList()
        )
    }


}