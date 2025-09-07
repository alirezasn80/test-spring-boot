package com.alirezasn80.Todo.controller

import com.alirezasn80.Todo.dtos.toCartDto
import com.alirezasn80.Todo.dtos.toCartItemDto
import com.alirezasn80.Todo.entity.Order
import com.alirezasn80.Todo.entity.OrderItem
import com.alirezasn80.Todo.entity.OrderRepository
import com.alirezasn80.Todo.entity.OrderStatus
import com.alirezasn80.Todo.exceptions.NotFoundException
import com.alirezasn80.Todo.repository.CartRepository
import com.alirezasn80.Todo.service.AuthService
import com.alirezasn80.Todo.service.JwtService
import com.alirezasn80.Todo.service.UserService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID


@RestController
@RequestMapping("/checkout")
class CheckoutController(
    private val cartRepository: CartRepository,
    private val userService: UserService,
    private val jwtService: JwtService,
    private val authService: AuthService, private val orderRepository: OrderRepository
) {


    @PostMapping
    fun checkout(
        @RequestBody request: CheckoutRequest,
    ): ResponseEntity<Any> {

        val cart = cartRepository.findById(request.cartId).orElse(null)
            ?: throw NotFoundException("Cart not found!")

        val cartItems = cart.cartItems
        if (cartItems.isEmpty())
            return ResponseEntity.badRequest().body(mapOf("Error" to "Cart is Empty"))

        val order = Order(
            customer = authService.getCurrentUser(),
            status = OrderStatus.PENDING,
            totalPrice = cart.toCartDto().totalPrice
        )

        cartItems.forEach {
            val orderItems = OrderItem(
                order = order,
                product = it.product,
                quantity = it.quantity,
                unitPrice = it.product?.price,
                totalPrice = it.toCartItemDto().totalPrice
            )
            order.items.add(orderItems)
        }

      val result =   orderRepository.save(order)

        cartRepository.delete(cart)

        return ResponseEntity.ok(mapOf("orderId" to result.id))
    }


    //requests and responses---------------------
    data class CheckoutRequest(
        val cartId: UUID
    )


}