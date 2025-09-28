package guru.springframework.spring6restmvc

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.cache.annotation.EnableCaching

@EnableCaching
@SpringBootApplication
class Spring6RestMvcApplication

fun main(args: Array<String>) {
    runApplication<Spring6RestMvcApplication>(*args)
}
