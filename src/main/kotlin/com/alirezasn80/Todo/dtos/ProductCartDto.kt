package com.alirezasn80.Todo.dtos

import java.math.BigDecimal

data class ProductCartDto(
    val id:Long,
    val name:String,
    val price:BigDecimal
)
