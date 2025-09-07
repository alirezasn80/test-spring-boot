package com.alirezasn80.Todo.dtos

import com.alirezasn80.Todo.entity.Cart
import java.math.BigDecimal
import java.util.UUID

data class CartDto(
    val id: UUID,
    val items: List<CartItemDto>,
    val totalPrice: BigDecimal
)

fun Cart.toCartDto() = CartDto(
    id = id!!,
    items = this.cartItems.map { it.toCartItemDto() },
    totalPrice = this.cartItems.map { it.toCartItemDto().totalPrice }.sumOf { it }
)
