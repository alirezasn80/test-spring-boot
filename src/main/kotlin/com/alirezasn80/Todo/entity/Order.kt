package com.alirezasn80.Todo.entity

import jakarta.persistence.*
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import org.hibernate.annotations.ColumnDefault
import java.math.BigDecimal
import java.time.LocalDateTime

@Entity
@Table(name = "orders")
data class Order(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    open var id: Long? = null,


    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    open var customer: User? = null,


    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    open var status: OrderStatus? = null,


    @Column(name = "created_at", insertable = false, updatable = false)
    open var createdAt: LocalDateTime? = null,

    @Column(name = "total_price")
    open var totalPrice: BigDecimal? = null,

    @OneToMany(mappedBy = "order", cascade = [CascadeType.PERSIST])
    open var items: MutableSet<OrderItem> = mutableSetOf()
)