package guru.springframework.spring6restmvc.services

import guru.springframework.spring6restmvc.model.BeerCSVRecord
import java.io.File

/**
 * Created by jt, Spring Framework Guru.
 */
interface BeerCsvService {
    fun convertCSV(csvFile: File): List<BeerCSVRecord>
}
