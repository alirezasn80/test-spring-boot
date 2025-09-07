package com.alirezasn80.Todo.dtos

import com.alirezasn80.Todo.entity.Role
import com.alirezasn80.Todo.entity.User

data class UserDto(
    //  @JsonIgnore
    val id: Long?,

    // @JsonProperty(value = "username")
    val name: String?,

    val email: String?,

    //  @JsonInclude(JsonInclude.Include.NON_NULL)
    //   val phoneNumber:String? = null,

    // @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
    //  val createdAt: LocalDateTime = LocalDateTime.now(),
)

fun User.toUserDto(): UserDto = UserDto(
    id = id,
    name = name,
    email = email,
)

fun RegisterUserRequest.toUser() = User(
    name = name,
    email = email,
    password = password,
    role = Role.USER
)