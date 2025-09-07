package com.alirezasn80.Todo.entity


import com.alirezasn80.Todo.dtos.ProductDto
import jakarta.persistence.*
import java.math.BigDecimal

@Entity
@Table(name = "products")
data class Product(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    var id: Long? = null,

    @Column(name = "name")
    var name: String? = null,

    @Column(name = "description")
    var description: String? = null,

    @Column(name = "price")
    var price: BigDecimal? = null,

    @ManyToOne(cascade = [CascadeType.PERSIST])
    @JoinColumn(name = "category_id")
    var category: Category? = null
) {

    fun update(request: ProductDto,category: Category) {
        this.name = request.name
        this.description = request.description
        this.price = request.price
        this.category=category
    }

}
