package guru.springframework.spring6restmvc.entities

import guru.springframework.spring6restmvc.dto.BeerStyle
import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Size
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Entity
data class Beer(
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    @Column(length = 36, columnDefinition = "varchar", updatable = false, nullable = false)
    @JdbcTypeCode(SqlTypes.CHAR)
    val id: UUID? = null,

    @Version
    val version: Int? = null,

    @field:NotNull
    @field:NotBlank
    @field:Size(max = 50)
    @Column(length = 50)
    val beerName: String? = null,

    @field:NotNull
    @JdbcTypeCode(value = SqlTypes.SMALLINT)
    val beerStyle: BeerStyle? = null,

    @field:NotNull
    @field:NotBlank
    @field:Size(max = 255)
    val upc: String? = null,
    
    val quantityOnHand: Int? = null,

    @field:NotNull
    val price: BigDecimal? = null,

    @OneToMany(mappedBy = "beer")
    val beerOrderLines: MutableSet<BeerOrderLine> = mutableSetOf(),

    @ManyToMany
    @JoinTable(
        name = "beer_category",
        joinColumns = [JoinColumn(name = "beer_id")],
        inverseJoinColumns = [JoinColumn(name = "category_id")]
    )
    val categories: MutableSet<Category> = mutableSetOf(),

    @CreationTimestamp
    val createdDate: LocalDateTime? = null,

    @UpdateTimestamp
    val updateDate: LocalDateTime? = null
) {
    fun addCategory(category: Category) {
        this.categories.add(category)
        category.beers.add(this)
    }

    fun removeCategory(category: Category) {
        this.categories.remove(category)
        category.beers.remove(this)
    }
}
