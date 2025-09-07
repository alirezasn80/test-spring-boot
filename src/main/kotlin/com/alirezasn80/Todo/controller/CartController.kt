package com.alirezasn80.Todo.controller

import com.alirezasn80.Todo.dtos.CartDto
import com.alirezasn80.Todo.dtos.toCartDto
import com.alirezasn80.Todo.dtos.toCartItemDto
import com.alirezasn80.Todo.entity.Cart
import com.alirezasn80.Todo.entity.CartItem
import com.alirezasn80.Todo.exceptions.NotFoundException
import com.alirezasn80.Todo.repository.CartRepository
import com.alirezasn80.Todo.repository.ProductRepository
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotNull
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

@RestController
@RequestMapping("/carts")
@Tag(name = "Carts")
class CartController(
    private val cartRepository: CartRepository,
    private val productRepository: ProductRepository
) {

    @PostMapping
    fun createCart(): ResponseEntity<CartDto> {
        val cart = Cart()
        cartRepository.save(cart)
        val cartDto = cart.toCartDto()
        return ResponseEntity(cartDto, HttpStatus.CREATED)
    }

    @Operation(summary = "Adds a product to cart")
    @PostMapping("/{cartId}/items")
    fun addToCart(
        @Parameter(description = "The ID of the cart")
        @PathVariable cartId: UUID,
        @RequestBody request: AddItemToCartRequest
    ): ResponseEntity<Any> {
        val cart = cartRepository.findById(cartId).orElse(null)
            ?: throw NotFoundException()

        val product = productRepository.findById(request.productId).orElse(null)
            ?: throw NotFoundException()

        var cartItem = cart.cartItems.firstOrNull { it.product?.id == product.id }

        if (cartItem != null) {
            cartItem.quantity = cartItem.quantity!! + 1
        } else {
            cartItem = CartItem(
                cart = cart,
                product = product,
                quantity = 1
            )
            cart.cartItems.add(cartItem)
        }

        cartRepository.save(cart)

        return ResponseEntity.ok(cartItem.toCartItemDto())

    }

    @GetMapping("/{cartId}")
    fun getCart(
        @PathVariable cartId: UUID
    ): ResponseEntity<CartDto> {
        val cart = cartRepository.findById(cartId).orElse(null)
            ?: throw NotFoundException("Cart id not found!")

        return ResponseEntity.ok(cart.toCartDto())
    }

    @PutMapping("/{cartId}/items/{productId}")
    fun updateCartItem(
        @PathVariable cartId: UUID,
        @PathVariable productId: Long,
        @Valid @RequestBody request: UpdateCartItemRequest
    ): ResponseEntity<Any> {
        val cart = cartRepository.findById(cartId).orElse(null)
            ?: return ResponseEntity.notFound().build()

        val product = productRepository.findById(productId).orElse(null)
            ?: return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mapOf("error" to "product not found!"))

        val cartItem = cart.cartItems.firstOrNull { it.product!!.id == productId }
            ?: return ResponseEntity.notFound().build()

        cartItem.quantity = request.quantity

        cartRepository.save(cart)

        return ResponseEntity.ok(cartItem.toCartItemDto())
    }

    @DeleteMapping("/{cartId}/items/{productId}")
    fun removeItem(
        @PathVariable cartId: UUID,
        @PathVariable productId: Long
    ): ResponseEntity<Any> {
        val cart = cartRepository.findById(cartId).orElse(null)
            ?: return ResponseEntity.notFound().build()

        val product = productRepository.findById(productId).orElse(null)
            ?: return ResponseEntity.notFound().build()

        val cartItem = cart.cartItems.firstOrNull { it.product!!.id == product.id }
            ?: return ResponseEntity.notFound().build()

        cart.cartItems.remove(cartItem)
        cartRepository.save(cart)

        return ResponseEntity.noContent().build()
    }

    @DeleteMapping("/{cartId}/items")
    fun deleteCart(@PathVariable cartId: UUID): ResponseEntity<Any> {
        val cart = cartRepository.findById(cartId).orElse(null)
            ?: return ResponseEntity.notFound().build()

        cartRepository.delete(cart)
        return ResponseEntity.noContent().build()
    }


}

//-------------------
data class AddItemToCartRequest(val productId: Long)


data class UpdateCartItemRequest(
    @field:NotNull(message = "can't be null")
    @field:Min(value = 1, message = "min is 1")
    @field:Max(value = 1000, message = "max is 1000")
    val quantity: Int
)