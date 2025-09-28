package guru.springframework.spring6restmvc.entities

import guru.springframework.spring6restmvc.dto.BeerOrderLineStatus
import jakarta.persistence.*
import jakarta.validation.constraints.Min
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.sql.Timestamp
import java.util.*

/**
 * Created by jt on 2019-01-26.
 */
@Entity
data class BeerOrderLine(
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36, columnDefinition = "varchar(36)", updatable = false, nullable = false)
    val id: UUID? = null,

    @Version
    val version: Long? = null,

    @CreationTimestamp
    @Column(updatable = false)
    val createdDate: Timestamp? = null,

    @UpdateTimestamp
    val lastModifiedDate: Timestamp? = null,

    @ManyToOne
    val beerOrder: BeerOrder? = null,

    @ManyToOne
    val beer: Beer? = null,

    @field:Min(value = 1, message = "Quantity On Hand must be greater than 0")
    val orderQuantity: Int = 1,
    
    val quantityAllocated: Int = 0,

    @Enumerated(EnumType.STRING)
    val orderLineStatus: BeerOrderLineStatus = BeerOrderLineStatus.NEW
) {
    fun isNew(): Boolean = this.id == null
}
