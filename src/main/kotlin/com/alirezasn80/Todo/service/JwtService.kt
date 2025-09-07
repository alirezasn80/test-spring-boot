package com.alirezasn80.Todo.service

import com.alirezasn80.Todo.config.JwtConfig
import com.alirezasn80.Todo.entity.RefreshToken
import com.alirezasn80.Todo.entity.Role
import com.alirezasn80.Todo.entity.User
import com.alirezasn80.Todo.exceptions.NotFoundException
import com.alirezasn80.Todo.repository.RefreshTokenRepository
import io.jsonwebtoken.Claims
import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service
import java.security.MessageDigest
import java.time.Instant
import java.util.*

@Service
class JwtService(
    @Autowired private val jwtConfig: JwtConfig,
    private val refreshTokenRepository: RefreshTokenRepository
) {

    fun generateAccessToken(user: User): String {
        return generateToken(user, "access", jwtConfig.accessTokenExpiration!!)
    }

    fun generateRefreshToken(user: User): String {
        return generateToken(user, "refresh", jwtConfig.refreshTokenExpiration!!)
    }

    fun validateAccessToken(token: String): Boolean {
        try {
            val claims = getClaims(token)
            val tokenType = claims["type"] as? String ?: return false
            return claims.expiration.after(Date()) && tokenType == "access"
        } catch (ex: JwtException) {
            return false
        }
    }

    fun validateRefreshToken(token: String): Boolean {
        try {
            val claims = getClaims(token)
            val tokenType = claims["type"] as? String ?: return false
            return claims.expiration.after(Date()) && tokenType == "refresh"
        } catch (ex: JwtException) {
            return false
        }
    }

    fun storeRefreshToken(user: User, refreshToken: String) {
        val hashed = hashToken(refreshToken)
        val expiryMs = jwtConfig.refreshTokenExpiration!!
        val expiresAt = Instant.now().plusMillis(expiryMs)


        val refreshEntity = RefreshToken(
            user = user,
            hashedToken = hashed,
            expiresAt = expiresAt
        )

        refreshTokenRepository.save(refreshEntity)
    }

    fun getUserIdFromToken(token: String): Long {
        return getClaims(token).subject.toLong()
    }

    fun getRoleFromToken(token: String): Role {
        val role = getClaims(token).get("role", String::class.java)
        return Role.valueOf(role)
    }


    private fun generateToken(
        user: User,
        type: String,
        tokenExpiration: Long
    ): String {
        val now = Date()
        val expiryDate = Date(now.time + tokenExpiration)

        return Jwts.builder()
            .subject(user.id.toString()) //userId,email,...
            .claim("email", user.email)
            .claim("name", user.name)
            .claim("role", user.role)
            .claim("type", type)
            .issuedAt(now)
            .expiration(expiryDate)
            .signWith(jwtConfig.getSecretKey())
            .compact()
    }

    private fun getClaims(token: String): Claims {
        val claims = Jwts.parser()
            .verifyWith(jwtConfig.getSecretKey())
            .build()
            .parseSignedClaims(token)
            .payload
        return claims
    }

    private fun hashToken(token: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val hashBytes = digest.digest(token.encodeToByteArray())
        return Base64.getEncoder().encodeToString(hashBytes)
    }

    fun deleteToken(refreshToken: String) {
        val hashed = hashToken(refreshToken)
        val refreshTokenObj = refreshTokenRepository.findByHashedToken(hashed) ?: throw Exception()
        refreshTokenRepository.delete(refreshTokenObj)
    }

}