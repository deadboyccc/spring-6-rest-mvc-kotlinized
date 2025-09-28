package guru.springframework.spring6restmvc.controller

import guru.springframework.spring6restmvc.services.BeerService
import guru.springframework.spring6restmvc.dto.BeerDTO
import guru.springframework.spring6restmvc.dto.BeerStyle
import org.slf4j.LoggerFactory
import org.springframework.data.domain.Page
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.validation.annotation.Validated
import org.springframework.web.bind.annotation.*
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@RestController
class BeerController(private val beerService: BeerService) {

    private val log = LoggerFactory.getLogger(BeerController::class.java)

    companion object {
        const val BEER_PATH = "/api/v1/beer"
        const val BEER_PATH_ID = "$BEER_PATH/{beerId}"
    }

    @PatchMapping(BEER_PATH_ID)
    fun updateBeerPatchById(@PathVariable("beerId") beerId: UUID, @RequestBody beer: BeerDTO): ResponseEntity<Void> {
        beerService.patchBeerById(beerId, beer)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @DeleteMapping(BEER_PATH_ID)
    fun deleteById(@PathVariable("beerId") beerId: UUID): ResponseEntity<Void> {
        if (!beerService.deleteById(beerId)) {
            throw NotFoundException()
        }
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @PutMapping(BEER_PATH_ID)
    fun updateById(@PathVariable("beerId") beerId: UUID, @Validated @RequestBody beer: BeerDTO): ResponseEntity<Void> {
        if (beerService.updateBeerById(beerId, beer).isEmpty) {
            throw NotFoundException()
        }
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @PostMapping(BEER_PATH)
    fun handlePost(@Validated @RequestBody beer: BeerDTO): ResponseEntity<Void> {
        val savedBeer = beerService.saveNewBeer(beer)
        val headers = HttpHeaders()
        headers.add("Location", "$BEER_PATH/${savedBeer.id}")
        return ResponseEntity(headers, HttpStatus.CREATED)
    }

    @GetMapping(BEER_PATH)
    fun listBeers(
        @RequestParam(required = false) beerName: String?,
        @RequestParam(required = false) beerStyle: BeerStyle?,
        @RequestParam(required = false) showInventory: Boolean?,
        @RequestParam(required = false) pageNumber: Int?,
        @RequestParam(required = false) pageSize: Int?
    ): Page<BeerDTO> {
        return beerService.listBeers(beerName, beerStyle, showInventory, pageNumber, pageSize)
    }

    @GetMapping(BEER_PATH_ID)
    fun getBeerById(@PathVariable("beerId") beerId: UUID): BeerDTO {
        log.debug("Get Beer by Id - in controller")
        return beerService.getBeerById(beerId).orElseThrow { NotFoundException() }
    }
}
