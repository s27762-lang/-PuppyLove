package com.puppylove.app.model

/**
 * Pełny profil użytkownika.
 *
 * @param photoDrawableRes  Zdjęcie właściciela – drawable (widoczne tylko po match)
 * @param photoUrl          Zdjęcie właściciela – URL (widoczne tylko po match)
 * @param distanceKm        Odległość od Twojej lokalizacji (dla profili innych użytkowników)
 */
data class UserProfile(
    val id: String,
    val name: String,
    val age: Int,
    val gender: Gender,
    val bio: String,
    val photoDrawableRes: Int? = null,
    val photoUrl: String = "",
    val city: String,
    val distanceKm: Int = 0,
    val interests: List<Interest>,
    val preferences: UserPreferences,
    val pet: PetProfile
) {
    /** Skrócony opis właściciela wyświetlany na karcie swipe */
    fun ownerCardLabel(): String {
        val dist = if (distanceKm > 0) " · $distanceKm km" else ""
        return "$name, $age · $city$dist"
    }

    /** Opis pupila wyświetlany na karcie */
    fun petCardLabel(): String {
        return "${pet.name}, ${pet.age} l."
    }
}

/**
 * Preferencje dopasowań – konfigurowane w AppConfig.
 */
data class UserPreferences(
    val preferredGender: Gender = Gender.ANY,
    val minAge: Int = 18,
    val maxAge: Int = 99,
    val maxDistanceKm: Int = 100,
    val preferredPetSpecies: List<String> = emptyList()
) {
    /** Czytelny opis preferowanych gatunków, np. "Pies, Kot" */
    fun speciesDisplay(): String =
        if (preferredPetSpecies.isEmpty()) "Wszystkie gatunki"
        else preferredPetSpecies.joinToString(", ")
}
