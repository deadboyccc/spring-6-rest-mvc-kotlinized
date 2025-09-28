package guru.springframework.spring6restmvc.dto

import java.time.LocalDateTime
import java.util.*

data class CustomerDTO(
    var id: UUID? = null,
    var version: Int? = null,
    var name: String? = null,
    var createdDate: LocalDateTime? = null,
    var updateDate: LocalDateTime? = null
) {
    companion object {
        fun builder(): CustomerDTOBuilder = CustomerDTOBuilder()
    }
}

class CustomerDTOBuilder {
    private var customerDTO = CustomerDTO()

    fun id(id: UUID): CustomerDTOBuilder {
        customerDTO.id = id
        return this
    }

    fun version(version: Int): CustomerDTOBuilder {
        customerDTO.version = version
        return this
    }

    fun name(name: String?): CustomerDTOBuilder {
        customerDTO.name = name
        return this
    }

    fun createdDate(createdDate: LocalDateTime?): CustomerDTOBuilder {
        customerDTO.createdDate = createdDate
        return this
    }

    fun updateDate(updateDate: LocalDateTime?): CustomerDTOBuilder {
        customerDTO.updateDate = updateDate
        return this
    }

    fun build(): CustomerDTO = customerDTO
}
