package com.example.tugasjunit

import org.junit.Test
import org.junit.Assert.*

/* * PENJELASAN UNIT TEST CASE (LOCAL TEST):
 * 1. emailValidator_CorrectEmail_ReturnsTrue: Menguji fungsi validateEmail dengan input string 
 * yang mengandung karakter '@'. Ekspektasi: return true.
 * 2. passwordValidator_TooShort_ReturnsFalse: Menguji fungsi validatePassword dengan input 
 * kurang dari 6 karakter. Ekspektasi: return false.
 */
class ValidatorTest {
    private val validator = Validator()

    @Test
    fun emailValidator_CorrectEmail_ReturnsTrue() {
        val result = validator.validateEmail("atha@gmail.com")
        assertTrue(result)
    }

    @Test
    fun passwordValidator_TooShort_ReturnsFalse() {
        val result = validator.validatePassword("123")
        assertFalse(result)
    }
}