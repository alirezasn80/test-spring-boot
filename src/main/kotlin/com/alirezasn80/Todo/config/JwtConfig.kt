package com.alirezasn80.Todo.config

import io.jsonwebtoken.security.Keys
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.stereotype.Component
import java.security.Key
import javax.crypto.SecretKey


@Component
@ConfigurationProperties(prefix = "spring.jwt")
data class JwtConfig(
    var secret: String? = null,
    var accessTokenExpiration: Long? = null,
    var refreshTokenExpiration: Long? = null
) {
    fun getSecretKey(): SecretKey = Keys.hmacShaKeyFor(secret!!.toByteArray())

}
