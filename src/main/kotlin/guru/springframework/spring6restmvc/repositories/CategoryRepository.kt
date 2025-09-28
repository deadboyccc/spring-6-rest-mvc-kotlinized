package guru.springframework.spring6restmvc.repositories

import guru.springframework.spring6restmvc.entities.Category
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

/**
 * Created by jt, Spring Framework Guru.
 */
interface CategoryRepository : JpaRepository<Category, UUID>
