package com.alirezasn80.Todo.dtos

import com.alirezasn80.Todo.entity.Category
import com.alirezasn80.Todo.entity.Product
import java.math.BigDecimal

data class ProductDto(
    val id: Long?,
    val name: String?,
    val price: BigDecimal?,
    val description: String?,
    val categoryId: Long,
)

fun Product.toProductDto() = ProductDto(
    id = id,
    name = name,
    price = price,
    description = description,
    categoryId = category!!.id
)

fun ProductDto.toProduct(category: Category) = Product(
    name = name,
    price = price,
    description = description,
    category = category
)