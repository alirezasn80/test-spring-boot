package com.alirezasn80.Todo.entity

import jakarta.persistence.*

@Entity
@Table(name = "addresses")
data class Address(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long? = null,

    @Column(name = "street")
    var street: String? = null,

    @Column(name = "city")
    var city: String? = null,

    @Column(name = "zip")
    var zip: String? = null,

    @Column(name = "state")
    var state: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    var user: User? = null
)
