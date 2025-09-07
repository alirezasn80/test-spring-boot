package com.alirezasn80.Todo.repository

import com.alirezasn80.Todo.entity.RefreshToken
import com.alirezasn80.Todo.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface RefreshTokenRepository : JpaRepository<RefreshToken, Long> {
    fun findByHashedToken(hashedToken: String): RefreshToken?
}
