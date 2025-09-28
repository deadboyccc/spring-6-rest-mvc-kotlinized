package guru.springframework.spring6restmvc.dto

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

data class BeerOrderDTO(
    var id: UUID? = null,
    var version: Int? = null,
    var createdDate: LocalDateTime? = null,
    var updateDate: LocalDateTime? = null,
    var customerRef: String? = null,
    var customerId: UUID? = null,
    var orderStatus: String? = null,
    var orderStatusCallbackUrl: String? = null
)

data class BeerOrderCreateDTO(
    var customerRef: String? = null,
    var beerOrderLines: List<BeerOrderLineDTO>? = null
)

data class BeerOrderUpdateDTO(
    var customerRef: String? = null,
    var orderStatus: String? = null
)

data class BeerOrderLineDTO(
    var id: UUID? = null,
    var version: Int? = null,
    var beerId: UUID? = null,
    var orderQuantity: Int? = null,
    var quantityAllocated: Int? = null
)
