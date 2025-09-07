package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

@Entity
@Table(name = "order_items")
data class OrderItem(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    open var id: Long? = null,


    @ManyToOne
    @JoinColumn(name = "product_id")
    open var product: Product? = null,


    @ManyToOne
    @JoinColumn(name = "order_id")
    open var order: Order? = null,


    @Column(name = "unit_price")
    open var unitPrice: BigDecimal? = null,


    @Column(name = "quantity")
    open var quantity: Int? = null,


    @Column(name = "total_price")
    open var totalPrice: BigDecimal? = null
)