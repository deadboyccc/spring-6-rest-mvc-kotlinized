package guru.springframework.spring6restmvc.controller

import guru.springframework.spring6restmvc.services.CustomerService
import guru.springframework.spring6restmvc.dto.CustomerDTO
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@RestController
class CustomerController(private val customerService: CustomerService) {

    companion object {
        const val CUSTOMER_PATH = "/api/v1/customer"
        const val CUSTOMER_PATH_ID = "$CUSTOMER_PATH/{customerId}"
    }

    @PatchMapping(CUSTOMER_PATH_ID)
    fun patchCustomerById(
        @PathVariable("customerId") customerId: UUID,
        @RequestBody customer: CustomerDTO
    ): ResponseEntity<Void> {
        customerService.patchCustomerById(customerId, customer)
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @DeleteMapping(CUSTOMER_PATH_ID)
    fun deleteCustomerById(@PathVariable("customerId") customerId: UUID): ResponseEntity<Void> {
        if (!customerService.deleteCustomerById(customerId)) {
            throw NotFoundException()
        }
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @PutMapping(CUSTOMER_PATH_ID)
    fun updateCustomerByID(
        @PathVariable("customerId") customerId: UUID,
        @RequestBody customer: CustomerDTO
    ): ResponseEntity<Void> {
        if (customerService.updateCustomerById(customerId, customer).isEmpty) {
            throw NotFoundException()
        }
        return ResponseEntity(HttpStatus.NO_CONTENT)
    }

    @PostMapping(CUSTOMER_PATH)
    fun handlePost(@RequestBody customer: CustomerDTO): ResponseEntity<Void> {
        val savedCustomer = customerService.saveNewCustomer(customer)
        val headers = HttpHeaders()
        headers.add("Location", "$CUSTOMER_PATH/${savedCustomer.id}")
        return ResponseEntity(headers, HttpStatus.CREATED)
    }

    @GetMapping(CUSTOMER_PATH)
    fun listAllCustomers(): List<CustomerDTO> {
        return customerService.getAllCustomers()
    }

    @GetMapping(CUSTOMER_PATH_ID)
    fun getCustomerById(@PathVariable("customerId") id: UUID): CustomerDTO {
        return customerService.getCustomerById(id).orElseThrow { NotFoundException() }
    }
}
