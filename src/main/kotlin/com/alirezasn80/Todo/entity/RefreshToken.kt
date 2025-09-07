package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import java.time.Instant


@Entity
@Table(name = "refresh_tokens")
data class RefreshToken(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    val user: User,

    @Column(nullable = false, unique = true)
    val hashedToken: String,

    @Column(nullable = false)
    val expiresAt: Instant
)
