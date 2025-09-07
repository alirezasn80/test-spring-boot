package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "profiles")
data class Profile(

    @Id
    @Column(name = "id")
    var id: Long? = null,

    @Column(name = "bio")
    var bio: String? = null,

    @Column(name = "phone_number")
    var phoneNumber: String? = null,

    @Column(name = "date_of_birth")
    var dateOfBirth: LocalDate? = null,

    @Column(name = "loyalty_points")
    var loyaltyPoints: Int? = null,

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id")
    @MapsId
    var user: User? = null
)
