package com.swiggyclone.core.security.validation

import com.swiggyclone.core.security.validation.InputValidator.PhoneValidity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InputValidatorTest {
    @Test fun `normalizes a pasted number with country code and spaces`() {
        assertEquals("9876543210", InputValidator.normalizePhone("+91 98765 43210"))
    }

    @Test fun `phone validity follows the Indian mobile rules`() {
        assertEquals(PhoneValidity.Incomplete, InputValidator.validatePhone("98765"))
        assertEquals(PhoneValidity.Invalid, InputValidator.validatePhone("5876543210"))
        assertEquals(PhoneValidity.Invalid, InputValidator.validatePhone("9999999999"))
        assertEquals(PhoneValidity.Valid, InputValidator.validatePhone("9876543210"))
    }

    @Test fun `otp must be six digits`() {
        assertEquals("123456", InputValidator.normalizeOtp("12a3 4567"))
        assertTrue(InputValidator.isOtpComplete("123456"))
        assertFalse(InputValidator.isOtpComplete("12345"))
    }
}
