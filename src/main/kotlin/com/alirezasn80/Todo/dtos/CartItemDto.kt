package com.alirezasn80.Todo.dtos

import com.alirezasn80.Todo.entity.CartItem
import com.alirezasn80.Todo.entity.Product
import java.math.BigDecimal
import kotlin.time.times

data class CartItemDto(
    val product: ProductCartDto,
    val quantity: Int,
    val totalPrice: BigDecimal
)

fun CartItem.toCartItemDto() = CartItemDto(
    product = this.product!!.toCartProductDto(),
    quantity = this.quantity!!,
    totalPrice = quantity!!.toBigDecimal() * this.product!!.price!!
)

fun Product.toCartProductDto() = ProductCartDto(
    id = this.id!!,
    name = this.name!!,
    price = this.price!!
)
