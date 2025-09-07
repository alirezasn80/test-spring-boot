package com.alirezasn80.Todo.validation

import jakarta.validation.Constraint
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext
import jakarta.validation.Payload
import kotlin.annotation.AnnotationRetention.RUNTIME
import kotlin.annotation.AnnotationTarget.FIELD
import kotlin.reflect.KClass

@Target(FIELD)
@Retention(RUNTIME)
@Constraint(validatedBy = [LowercaseValidator::class])
annotation class Lowercase(
    val message: String = "must be lowercase",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)

class LowercaseValidator:ConstraintValidator<Lowercase,String> {

    override fun isValid(p0: String?, p1: ConstraintValidatorContext?): Boolean {
      if (p0==null)return true
        return p0 == p0.lowercase()
    }
}