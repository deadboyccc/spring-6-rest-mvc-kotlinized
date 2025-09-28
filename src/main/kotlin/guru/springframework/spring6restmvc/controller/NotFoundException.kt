package guru.springframework.spring6restmvc.controller

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

/**
 * Created by jt, Spring Framework Guru.
 */
@ResponseStatus(value = HttpStatus.NOT_FOUND, reason = "Value Not Found")
class NotFoundException : RuntimeException {
    constructor() : super()
    constructor(message: String) : super(message)
    constructor(message: String, cause: Throwable) : super(message, cause)
    constructor(cause: Throwable) : super(cause)
    constructor(message: String, cause: Throwable, enableSuppression: Boolean, writableStackTrace: Boolean) : 
        super(message, cause, enableSuppression, writableStackTrace)
}
