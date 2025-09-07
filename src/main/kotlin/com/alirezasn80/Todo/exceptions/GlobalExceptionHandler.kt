package com.alirezasn80.Todo.exceptions

import com.alirezasn80.Todo.dtos.ErrorDto
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.security.authentication.BadCredentialsException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationErrors(
        exception: MethodArgumentNotValidException
    ): ResponseEntity<MutableMap<String, String>> {
        val errors = mutableMapOf<String, String>()

        exception.bindingResult.fieldErrors.forEach {
            errors[it.field] = it.defaultMessage ?: ""
        }
        return ResponseEntity.badRequest().body(errors)
    }

    @ExceptionHandler(NotFoundException::class)
    fun handleNotfound(ex: NotFoundException): ResponseEntity<Map<String, String>> {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            mapOf("error" to ex.message!!)
        )
    }

    @ExceptionHandler(BadCredentialsException::class)
    fun handleBadCredentialsException(): ResponseEntity<Any> {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleUnreadableMessage(): ResponseEntity<Map<String,String>> {
        return ResponseEntity.badRequest().body(
            mapOf("error" to "Bad Request Body")
        )

    }


}