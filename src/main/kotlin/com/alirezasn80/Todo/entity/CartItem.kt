package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import org.hibernate.annotations.ColumnDefault
import org.hibernate.proxy.HibernateProxy

@Entity
@Table(name = "cart_items")
data class CartItem (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    open var id: Long? = null,


    @ManyToOne
    @JoinColumn(name = "cart_id")
    open var cart: Cart? = null,


    @ManyToOne
    @JoinColumn(name = "product_id")
    open var product: Product? = null,


    @ColumnDefault("1")
    @Column(name = "quantity")
    open var quantity: Int? = null
    ) {
    final override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other == null) return false
        val oEffectiveClass =
            if (other is HibernateProxy) other.hibernateLazyInitializer.persistentClass else other.javaClass
        val thisEffectiveClass =
            if (this is HibernateProxy) this.hibernateLazyInitializer.persistentClass else this.javaClass
        if (thisEffectiveClass != oEffectiveClass) return false
        other as CartItem

        return id != null && id == other.id
    }

    final override fun hashCode(): Int =
        if (this is HibernateProxy) this.hibernateLazyInitializer.persistentClass.hashCode() else javaClass.hashCode()
}