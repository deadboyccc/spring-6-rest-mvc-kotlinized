package guru.springframework.spring6restmvc.entities

import guru.springframework.spring6restmvc.dto.BeerStyle
import jakarta.persistence.*
import jakarta.validation.constraints.Size
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Entity
data class BeerAudit(
    @Id
    @GeneratedValue(generator = "UUID")
    @UuidGenerator(style = UuidGenerator.Style.TIME)
    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36, columnDefinition = "varchar(36)", updatable = false, nullable = false)
    val auditId: UUID? = null,

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(length = 36, columnDefinition = "varchar(36)", updatable = false, nullable = false)
    val id: UUID? = null,

    val version: Int? = null,

    @field:Size(max = 50)
    @Column(length = 50)
    val beerName: String? = null,

    @Column(columnDefinition = "smallint")
    val beerStyle: BeerStyle? = null,

    @field:Size(max = 255)
    val upc: String? = null,
    
    val quantityOnHand: Int? = null,
    val price: BigDecimal? = null,
    val createdDate: LocalDateTime? = null,
    val updateDate: LocalDateTime? = null,

    @CreationTimestamp
    val createdDateAudit: LocalDateTime? = null,
    val principalName: String? = null,
    val auditEventType: String? = null
)
