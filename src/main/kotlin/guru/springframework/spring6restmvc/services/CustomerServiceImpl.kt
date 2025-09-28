package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.dto.CustomerDTO
import org.springframework.stereotype.Service
import org.springframework.util.StringUtils
import java.time.LocalDateTime
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
@Service
class CustomerServiceImpl : CustomerService {

    private val customerMap: MutableMap<UUID, CustomerDTO>

    init {
        val customer1 = CustomerDTO.builder()
            .id(UUID.randomUUID())
            .name("Customer 1")
            .version(1)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        val customer2 = CustomerDTO.builder()
            .id(UUID.randomUUID())
            .name("Customer 2")
            .version(1)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        val customer3 = CustomerDTO.builder()
            .id(UUID.randomUUID())
            .name("Customer 3")
            .version(1)
            .createdDate(LocalDateTime.now())
            .updateDate(LocalDateTime.now())
            .build()

        customerMap = mutableMapOf()
        customerMap[customer1.id!!] = customer1
        customerMap[customer2.id!!] = customer2
        customerMap[customer3.id!!] = customer3
    }

    override fun patchCustomerById(customerId: UUID, customer: CustomerDTO): Optional<CustomerDTO> {
        val existing = customerMap[customerId] ?: return Optional.empty()

        if (StringUtils.hasText(customer.name)) {
            existing.name = customer.name
        }

        return Optional.of(existing)
    }

    override fun deleteCustomerById(customerId: UUID): Boolean {
        customerMap.remove(customerId)
        return true
    }

    override fun updateCustomerById(customerId: UUID, customer: CustomerDTO): Optional<CustomerDTO> {
        val existing = customerMap[customerId] ?: return Optional.empty()
        existing.name = customer.name
        return Optional.of(existing)
    }

    override fun saveNewCustomer(customer: CustomerDTO): CustomerDTO {
        val savedCustomer = CustomerDTO.builder()
            .id(UUID.randomUUID())
            .version(1)
            .updateDate(LocalDateTime.now())
            .createdDate(LocalDateTime.now())
            .name(customer.name)
            .build()

        customerMap[savedCustomer.id!!] = savedCustomer
        return savedCustomer
    }

    override fun getCustomerById(uuid: UUID): Optional<CustomerDTO> {
        return Optional.ofNullable(customerMap[uuid])
    }

    override fun getAllCustomers(): List<CustomerDTO> {
        return customerMap.values.toList()
    }
}
