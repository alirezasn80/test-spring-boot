package com.alirezasn80.Todo.controller

import com.alirezasn80.Todo.dtos.ProductDto
import com.alirezasn80.Todo.dtos.toProduct
import com.alirezasn80.Todo.dtos.toProductDto
import com.alirezasn80.Todo.repository.CategoryRepository
import com.alirezasn80.Todo.repository.ProductRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/products")
class ProductController(
    private val productRepository: ProductRepository,
    private val categoryRepository: CategoryRepository
) {

    @GetMapping
    fun getAllProducts(@RequestParam categoryId: Byte?): List<ProductDto> {
        return if (categoryId != null)
            productRepository.findByCategoryId(categoryId).map { it.toProductDto() }
        else
            productRepository.findAllWithCategory().map { it.toProductDto() }
    }

    @GetMapping("/{id}")
    fun getProduct(@PathVariable("id") id: Long): ProductDto {
        return productRepository.findById(id).orElse(null).toProductDto()
    }

    @PostMapping
    fun createProduct(
        @RequestBody request: ProductDto
    ): ResponseEntity<ProductDto> {
        val category =
            categoryRepository.findById(request.categoryId).orElse(null) ?: return ResponseEntity.badRequest().build()
        val product = request.toProduct(category)
        productRepository.save(product)
        return ResponseEntity.ok(product.toProductDto())
    }

    @PutMapping("/{id}")
    fun updateProduct(
        @PathVariable id: Long,
        @RequestBody request: ProductDto
    ): ResponseEntity<ProductDto> {
        val product = productRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        val category =
            categoryRepository.findById(request.categoryId).orElse(null) ?: return ResponseEntity.notFound().build()
        product.update(request, category)
        productRepository.save(product)
        return ResponseEntity.ok(product.toProductDto())
    }

    @DeleteMapping("/{id}")
    fun deleteProduct(
        @PathVariable id: Long
    ): ResponseEntity<Void> {
        val product = productRepository.findById(id).orElse(null) ?: return ResponseEntity.notFound().build()
        productRepository.delete(product)
        return ResponseEntity.noContent().build()
    }

}