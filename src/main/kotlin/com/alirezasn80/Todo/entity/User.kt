package com.alirezasn80.Todo.entity

import com.alirezasn80.Todo.dtos.ChangePasswordRequest
import com.alirezasn80.Todo.dtos.UpdateUserRequest
import jakarta.persistence.*

@Entity
@Table(name = "users")
data class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long? = null,

    @Column(name = "name")
    var name: String? = null,

    @Column(name = "email")
    var email: String? = null,

    @Column(name = "password")
    var password: String? = null,

    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    var role: Role,

    @OneToMany(mappedBy = "user", cascade = [CascadeType.PERSIST, CascadeType.REMOVE], orphanRemoval = true)
    var addresses: MutableList<Address> = mutableListOf(),

    @OneToOne(mappedBy = "user", cascade = [CascadeType.REMOVE])
    var profile: Profile? = null,

    @OneToMany(mappedBy = "user", cascade = [CascadeType.ALL], orphanRemoval = true)
    var refreshTokens: MutableList<RefreshToken> = mutableListOf(),


    @ManyToMany
    @JoinTable(
        name = "wishlist",
        joinColumns = [JoinColumn(name = "user_id")],
        inverseJoinColumns = [JoinColumn(name = "product_id")]
    )
    var favoriteProducts: MutableSet<Product> = mutableSetOf()
) {
    fun update(userRequest: UpdateUserRequest) {
        this.name = userRequest.name
        this.email = userRequest.email
    }

    fun changePassword(request: ChangePasswordRequest) {
        this.password = request.newPassword
    }

}
