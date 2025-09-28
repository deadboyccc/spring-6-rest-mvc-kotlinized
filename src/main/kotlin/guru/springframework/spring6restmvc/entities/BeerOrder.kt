package guru.springframework.spring6restmvc.entities

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.math.BigDecimal
import java.sql.Timestamp
import java.util.*

@Entity
class BeerOrder(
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

    val customerRef: String? = null,

    @ManyToOne
    var customer: Customer? = null,

    val paymentAmount: BigDecimal? = null,

    @OneToMany(mappedBy = "beerOrder", cascade = [CascadeType.ALL])
    val beerOrderLines: MutableSet<BeerOrderLine> = mutableSetOf(),

    @OneToOne(cascade = [CascadeType.PERSIST])
    var beerOrderShipment: BeerOrderShipment? = null
) {
    fun isNew(): Boolean = this.id == null

    fun assignCustomer(customer: Customer?) {
        if (customer != null) {
            this.customer = customer
            customer.beerOrders.add(this)
        }
    }

    fun assignBeerOrderShipment(beerOrderShipment: BeerOrderShipment?) {
        if (beerOrderShipment != null) {
            this.beerOrderShipment = beerOrderShipment
        }
    }

    fun setBeerOrderLines(beerOrderLines: MutableSet<BeerOrderLine>?) {
        if (beerOrderLines != null) {
            beerOrderLines.forEach { beerOrderLine ->
                // Handle relationship setting if needed
            }
        }
    }
}
