package guru.springframework.spring6restmvc.controller

import guru.springframework.spring6restmvc.entities.BeerOrder
import guru.springframework.spring6restmvc.services.BeerOrderService
import guru.springframework.spring6restmvc.dto.BeerOrderCreateDTO
import guru.springframework.spring6restmvc.dto.BeerOrderDTO
import guru.springframework.spring6restmvc.dto.BeerOrderUpdateDTO
import org.springframework.data.domain.Page
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.net.URI
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@RestController
class BeerOrderController(private val beerOrderService: BeerOrderService) {

    companion object {
        const val BEER_ORDER_PATH = "/api/v1/beerorder"
        const val BEER_ORDER_PATH_ID = "$BEER_ORDER_PATH/{beerOrderId}"
    }

    @DeleteMapping(BEER_ORDER_PATH_ID)
    fun deleteOrder(@PathVariable beerOrderId: UUID): ResponseEntity<Void> {
        beerOrderService.deleteOrder(beerOrderId)
        return ResponseEntity.noContent().build()
    }

    @PutMapping(BEER_ORDER_PATH_ID)
    fun updateOrder(
        @PathVariable beerOrderId: UUID,
        @RequestBody beerOrderUpdateDTO: BeerOrderUpdateDTO
    ): ResponseEntity<BeerOrderDTO> {
        return ResponseEntity.ok(beerOrderService.updateOrder(beerOrderId, beerOrderUpdateDTO))
    }

    @PostMapping(BEER_ORDER_PATH)
    fun createOrder(@RequestBody beerOrderCreateDTO: BeerOrderCreateDTO): ResponseEntity<Void> {
        val savedOrder = beerOrderService.createOrder(beerOrderCreateDTO)
        return ResponseEntity.created(URI.create("$BEER_ORDER_PATH/${savedOrder.id}")).build()
    }

    @GetMapping(BEER_ORDER_PATH_ID)
    fun getBeerOrderById(@PathVariable beerOrderId: UUID): BeerOrderDTO {
        return beerOrderService.getById(beerOrderId).orElseThrow { NotFoundException() }
    }

    @GetMapping(BEER_ORDER_PATH)
    fun listOrders(
        @RequestParam(value = "pageNumber", required = false) pageNumber: Int?,
        @RequestParam(value = "pageSize", required = false) pageSize: Int?
    ): Page<BeerOrderDTO> {
        return beerOrderService.listOrders(pageNumber, pageSize)
    }
}
