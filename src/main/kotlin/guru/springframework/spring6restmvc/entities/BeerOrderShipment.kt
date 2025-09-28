package guru.springframework.spring6restmvc.entities

import jakarta.persistence.*
import jakarta.validation.constraints.NotBlank
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.sql.Timestamp
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Entity
data class BeerOrderShipment(
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36, columnDefinition = "varchar(36)", updatable = false, nullable = false)
    val id: UUID? = null,

    @Version
    val version: Long? = null,

    @OneToOne
    val beerOrder: BeerOrder? = null,

    @field:NotBlank
    val trackingNumber: String? = null,

    @CreationTimestamp
    @Column(updatable = false)
    val createdDate: Timestamp? = null,

    @UpdateTimestamp
    val lastModifiedDate: Timestamp? = null
)
