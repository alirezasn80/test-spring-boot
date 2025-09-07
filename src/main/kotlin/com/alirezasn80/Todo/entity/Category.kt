package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import java.util.*

@Entity
@Table(name = "categories")
data class Category(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long,

    @Column(name = "name")
    var name: String,

    @OneToMany(mappedBy = "category")
    var products: MutableSet<Product> = HashSet()

) {
    // constructor(name: String) : this(null, name, HashSet())
    //  constructor(id: Byte) : this(id, null, HashSet())
}
