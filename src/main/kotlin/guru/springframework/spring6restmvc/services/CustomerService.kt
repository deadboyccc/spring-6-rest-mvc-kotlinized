package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.dto.CustomerDTO
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
interface CustomerService {
    fun getCustomerById(uuid: UUID): Optional<CustomerDTO>
    fun getAllCustomers(): List<CustomerDTO>
    fun saveNewCustomer(customer: CustomerDTO): CustomerDTO
    fun updateCustomerById(customerId: UUID, customer: CustomerDTO): Optional<CustomerDTO>
    fun deleteCustomerById(customerId: UUID): Boolean
    fun patchCustomerById(customerId: UUID, customer: CustomerDTO): Optional<CustomerDTO>
}
