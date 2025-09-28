package guru.springframework.spring6restmvc.controller

import org.springframework.http.ResponseEntity
import org.springframework.transaction.TransactionSystemException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler

/**
 * Created by jt, Spring Framework Guru.
 */
@ControllerAdvice
class CustomErrorController {

    @ExceptionHandler
    fun handleJPAViolations(exception: TransactionSystemException): ResponseEntity<Void> {
        return ResponseEntity.badRequest().build()
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleBindErrors(exception: MethodArgumentNotValidException): ResponseEntity<List<Map<String, String>>> {
        val errorList = exception.fieldErrors.map { fieldError ->
            mapOf(fieldError.field to (fieldError.defaultMessage ?: ""))
        }
        return ResponseEntity.badRequest().body(errorList)
    }
}
