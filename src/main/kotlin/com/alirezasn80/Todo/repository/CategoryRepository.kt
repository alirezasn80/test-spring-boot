package com.alirezasn80.Todo.repository

import com.alirezasn80.Todo.entity.Category
import com.alirezasn80.Todo.entity.User
import org.springframework.data.jpa.repository.JpaRepository

interface CategoryRepository : JpaRepository<Category, Long> {

}