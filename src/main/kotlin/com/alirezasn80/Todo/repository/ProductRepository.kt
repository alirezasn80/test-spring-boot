package com.alirezasn80.Todo.repository

import com.alirezasn80.Todo.entity.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query

interface ProductRepository : JpaRepository<Product, Long> {

    fun findByCategoryId(categoryId: Byte): List<Product>

    @Query("select p from Product p join fetch p.category")
    fun findAllWithCategory(): List<Product>
}