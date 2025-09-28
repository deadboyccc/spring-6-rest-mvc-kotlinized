package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.dto.BeerDTO
import guru.springframework.spring6restmvc.dto.BeerStyle
import org.springframework.data.domain.Page
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
interface BeerService {
    fun listBeers(beerName: String?, beerStyle: BeerStyle?, showInventory: Boolean?, pageNumber: Int?, pageSize: Int?): Page<BeerDTO>
    fun getBeerById(id: UUID): Optional<BeerDTO>
    fun saveNewBeer(beer: BeerDTO): BeerDTO
    fun updateBeerById(beerId: UUID, beer: BeerDTO): Optional<BeerDTO>
    fun deleteById(beerId: UUID): Boolean
    fun patchBeerById(beerId: UUID, beer: BeerDTO): Optional<BeerDTO>
}
