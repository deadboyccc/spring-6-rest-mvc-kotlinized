package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.entities.BeerOrder
import guru.springframework.spring6restmvc.dto.BeerOrderCreateDTO
import guru.springframework.spring6restmvc.dto.BeerOrderDTO
import guru.springframework.spring6restmvc.dto.BeerOrderUpdateDTO
import org.springframework.data.domain.Page
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
interface BeerOrderService {
    fun getById(beerOrderId: UUID): Optional<BeerOrderDTO>
    fun listOrders(pageNumber: Int?, pageSize: Int?): Page<BeerOrderDTO>
    fun createOrder(beerOrderCreateDTO: BeerOrderCreateDTO): BeerOrder
    fun updateOrder(beerOrderId: UUID, beerOrderUpdateDTO: BeerOrderUpdateDTO): BeerOrderDTO
    fun deleteOrder(beerOrderId: UUID)
}
