package guru.springframework.spring6restmvc.dto

import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

data class BeerDTO(
    var id: UUID? = null,
    var version: Int? = null,
    var beerName: String? = null,
    var beerStyle: BeerStyle? = null,
    var upc: String? = null,
    var quantityOnHand: Int? = null,
    var price: BigDecimal? = null,
    var createdDate: LocalDateTime? = null,
    var updateDate: LocalDateTime? = null
) {
    companion object {
        fun builder(): BeerDTOBuilder = BeerDTOBuilder()
    }
}

class BeerDTOBuilder {
    private var beerDTO = BeerDTO()

    fun id(id: UUID): BeerDTOBuilder {
        beerDTO.id = id
        return this
    }

    fun version(version: Int): BeerDTOBuilder {
        beerDTO.version = version
        return this
    }

    fun beerName(beerName: String?): BeerDTOBuilder {
        beerDTO.beerName = beerName
        return this
    }

    fun beerStyle(beerStyle: BeerStyle?): BeerDTOBuilder {
        beerDTO.beerStyle = beerStyle
        return this
    }

    fun upc(upc: String?): BeerDTOBuilder {
        beerDTO.upc = upc
        return this
    }

    fun quantityOnHand(quantityOnHand: Int?): BeerDTOBuilder {
        beerDTO.quantityOnHand = quantityOnHand
        return this
    }

    fun price(price: BigDecimal?): BeerDTOBuilder {
        beerDTO.price = price
        return this
    }

    fun createdDate(createdDate: LocalDateTime?): BeerDTOBuilder {
        beerDTO.createdDate = createdDate
        return this
    }

    fun updateDate(updateDate: LocalDateTime?): BeerDTOBuilder {
        beerDTO.updateDate = updateDate
        return this
    }

    fun build(): BeerDTO = beerDTO
}
