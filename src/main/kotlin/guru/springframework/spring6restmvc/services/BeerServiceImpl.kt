package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.dto.BeerDTO
import guru.springframework.spring6restmvc.dto.BeerStyle
import org.slf4j.LoggerFactory
import org.springframework.data.domain.Page
import org.springframework.data.domain.PageImpl
import org.springframework.stereotype.Service
import org.springframework.util.StringUtils
import java.math.BigDecimal
import java.time.LocalDateTime
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Service
class BeerServiceImpl : BeerService {

    private val log = LoggerFactory.getLogger(BeerServiceImpl::class.java)
    private val beerMap: MutableMap<UUID, BeerDTO>

    init {
        this.beerMap = mutableMapOf()

        val beer1 = BeerDTO.builder()
            .id(UUID.randomUUID())
            .version(1)
            .beerName("Galaxy Cat")
            .beerStyle(BeerStyle.PALE_ALE)
            .upc("12356")
            .price(BigDecimal("12.99"))
            .quantityOnHand(122)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        val beer2 = BeerDTO.builder()
            .id(UUID.randomUUID())
            .version(1)
            .beerName("Crank")
            .beerStyle(BeerStyle.PALE_ALE)
            .upc("12356222")
            .price(BigDecimal("11.99"))
            .quantityOnHand(392)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        val beer3 = BeerDTO.builder()
            .id(UUID.randomUUID())
            .version(1)
            .beerName("Sunshine City")
            .beerStyle(BeerStyle.IPA)
            .upc("12356")
            .price(BigDecimal("13.99"))
            .quantityOnHand(144)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        beerMap[beer1.id!!] = beer1
        beerMap[beer2.id!!] = beer2
        beerMap[beer3.id!!] = beer3
    }

    override fun patchBeerById(beerId: UUID, beer: BeerDTO): Optional<BeerDTO> {
        val existing = beerMap[beerId] ?: return Optional.empty()

        if (StringUtils.hasText(beer.beerName)) {
            existing.beerName = beer.beerName
        }

        if (beer.beerStyle != null) {
            existing.beerStyle = beer.beerStyle
        }

        if (beer.price != null) {
            existing.price = beer.price
        }

        if (beer.quantityOnHand != null) {
            existing.quantityOnHand = beer.quantityOnHand
        }

        if (StringUtils.hasText(beer.upc)) {
            existing.upc = beer.upc
        }

        return Optional.of(existing)
    }

    override fun deleteById(beerId: UUID): Boolean {
        beerMap.remove(beerId)
        return true
    }

    override fun updateBeerById(beerId: UUID, beer: BeerDTO): Optional<BeerDTO> {
        val existing = beerMap[beerId] ?: return Optional.empty()
        
        existing.beerName = beer.beerName
        existing.price = beer.price
        existing.upc = beer.upc
        existing.quantityOnHand = beer.quantityOnHand
        
        return Optional.of(existing)
    }

    override fun listBeers(beerName: String?, beerStyle: BeerStyle?, showInventory: Boolean?, pageNumber: Int?, pageSize: Int?): Page<BeerDTO> {
        return PageImpl(beerMap.values.toList())
    }

    override fun getBeerById(id: UUID): Optional<BeerDTO> {
        log.debug("Get Beer by Id - in service. Id: ${id}")
        return Optional.ofNullable(beerMap[id])
    }

    override fun saveNewBeer(beer: BeerDTO): BeerDTO {
        val savedBeer = BeerDTO.builder()
            .id(UUID.randomUUID())
            .version(1)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .beerName(beer.beerName)
            .beerStyle(beer.beerStyle)
            .quantityOnHand(beer.quantityOnHand)
            .upc(beer.upc)
            .price(beer.price)
            .build()

        beerMap[savedBeer.id!!] = savedBeer
        return savedBeer
    }
}
