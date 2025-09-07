package com.alirezasn80.Todo.repository

import com.alirezasn80.Todo.entity.Cart
import com.alirezasn80.Todo.entity.CartItem
import com.alirezasn80.Todo.entity.Category
import com.alirezasn80.Todo.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface CartItemRepository : JpaRepository<CartItem, Long> {

}