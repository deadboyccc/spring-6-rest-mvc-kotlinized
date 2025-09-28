package guru.springframework.spring6restmvc.entities

import jakarta.persistence.*
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.annotations.UpdateTimestamp
import org.hibernate.annotations.UuidGenerator
import org.hibernate.type.SqlTypes
import java.sql.Timestamp
import java.util.*

@Entity
data class Category(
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

    val description: String? = null,

    @ManyToMany
    @JoinTable(
        name = "beer_category",
        joinColumns = [JoinColumn(name = "category_id")],
        inverseJoinColumns = [JoinColumn(name = "beer_id")]
    )
    val beers: MutableSet<Beer> = mutableSetOf()
)
