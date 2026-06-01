package com.puppylove.app.model

/**
 * Płeć użytkownika i preferencje dopasowań.
 * Używana w AppConfig i MockData.
 */
enum class Gender(val displayName: String) {
    MALE("Mężczyzna"),
    FEMALE("Kobieta"),
    OTHER("Inne"),
    ANY("Wszyscy")
}
