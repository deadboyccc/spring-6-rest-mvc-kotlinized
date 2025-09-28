package guru.springframework.spring6restmvc.entities

import jakarta.persistence.*
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.time.LocalDateTime
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Entity
data class Customer(
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    @Column(length = 36, columnDefinition = "varchar", updatable = false, nullable = false)
    @JdbcTypeCode(SqlTypes.CHAR)
    val id: UUID? = null,
    
    val name: String? = null,

    @Column(length = 255)
    val email: String? = null,

    @Version
    val version: Int? = null,
    
    val createdDate: LocalDateTime? = null,
    val updateDate: LocalDateTime? = null,

    @OneToMany(mappedBy = "customer")
    val beerOrders: MutableSet<BeerOrder> = mutableSetOf()
)
