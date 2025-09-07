package com.alirezasn80.Todo.dtos

data class ChangePasswordRequest(
    val oldPassword: String,
    val newPassword: String
)