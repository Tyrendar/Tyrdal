package com.tyrdal.ordercheck.domain

import org.junit.Assert.*
import org.junit.Test

class OrderSearchTest {
    @Test fun invoiceUsesOnlyExactReference() {
        val q = OrderSearch(Barcode.clean("]C0RJOQMZR8\r\n"), invoice = true)
        assertTrue(q.matches("rjoqmzr8", ""))
        assertFalse(q.matches("RJOQMZR80", "RJOQMZR8"))
        assertFalse(OrderSearch("123456789012", true).matches("00123456789012", ""))
    }

    @Test fun typedSearchSupportsPartialNamesAndReferences() {
        assertTrue(OrderSearch("جعفري").matches("1", "جعفری احسان"))
        assertTrue(OrderSearch("كالا ۲").matches("1", "کالا‌2"))
        assertTrue(OrderSearch("zr۸").matches("RJOQMZR8", ""))
        assertFalse(OrderSearch("abc").matches("1", "جعفری"))
    }
}
