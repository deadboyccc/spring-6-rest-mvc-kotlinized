package guru.springframework.spring6restmvc.services

import com.opencsv.bean.CsvToBeanBuilder
import guru.springframework.spring6restmvc.model.BeerCSVRecord
import org.springframework.stereotype.Service
import java.io.File
import java.io.FileNotFoundException
import java.io.FileReader

/**
 * Created by jt, Spring Framework Guru.
 */
@Service
class BeerCsvServiceImpl : BeerCsvService {
    
    override fun convertCSV(csvFile: File): List<BeerCSVRecord> {
        return try {
            CsvToBeanBuilder<BeerCSVRecord>(FileReader(csvFile))
                .withType(BeerCSVRecord::class.java)
                .build()
                .parse()
        } catch (e: FileNotFoundException) {
            throw RuntimeException(e)
        }
    }
}
