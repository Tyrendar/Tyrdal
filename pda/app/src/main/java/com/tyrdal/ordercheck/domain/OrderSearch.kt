package com.tyrdal.ordercheck.domain

class OrderSearch(val text: String, val invoice: Boolean = false) {
    private fun key(value: String) = value.trim().uppercase().map { c ->
        when (c) {
            'ي', 'ى' -> 'ی'
            'ك' -> 'ک'
            else -> c.digitToIntOrNull()?.digitToChar() ?: c
        }
    }.joinToString("")

    private fun loose(value: String) = value.filterNot { it.isWhitespace() || it == '\u200c' }
    private val reference = key(text)
    private val term = loose(reference)

    fun matches(id: String, customer: String): Boolean {
        if (invoice) return reference.isNotEmpty() && reference == key(id)
        return term.isEmpty() || term in loose(key(id)) || term in loose(key(customer))
    }
}
