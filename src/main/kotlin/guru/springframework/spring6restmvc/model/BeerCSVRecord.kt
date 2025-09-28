package guru.springframework.spring6restmvc.model

import com.opencsv.bean.CsvBindByName

/**
 * Created by jt, Spring Framework Guru.
 */
data class BeerCSVRecord(
    @CsvBindByName
    val row: Int? = null,

    @CsvBindByName(column = "count.x")
    val count: Int? = null,

    @CsvBindByName
    val abv: String? = null,

    @CsvBindByName
    val ibu: String? = null,

    @CsvBindByName
    val id: Int? = null,

    @CsvBindByName
    val beer: String? = null,

    @CsvBindByName
    val style: String? = null,

    @CsvBindByName(column = "brewery_id")
    val breweryId: Int? = null,

    @CsvBindByName
    val ounces: Float? = null,

    @CsvBindByName
    val style2: String? = null,

    @CsvBindByName(column = "count.y")
    val count_y: String? = null,

    @CsvBindByName
    val city: String? = null,

    @CsvBindByName
    val state: String? = null,

    @CsvBindByName
    val label: String? = null
)
