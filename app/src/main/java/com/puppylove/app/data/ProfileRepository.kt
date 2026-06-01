package com.puppylove.app.data

import android.content.Context
import com.puppylove.app.model.*

/**
 * Zapisuje i wczytuje edytowalny profil użytkownika z SharedPreferences.
 * Dane przeżywają zamknięcie aplikacji.
 * Fallback: jeśli brak zapisanych danych → wartości z AppConfig.kt
 */
object ProfileRepository {

    private const val PREFS = "puppy_love_profile"

    fun save(context: Context, profile: UserProfile) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().apply {
            putString("name",        profile.name)
            putInt("age",            profile.age)
            putString("city",        profile.city)
            putString("bio",         profile.bio)
            putString("pet_name",    profile.pet.name)
            putString("pet_species", profile.pet.species)
            putString("pet_breed",   profile.pet.breed)
            putInt("pet_age",        profile.pet.age)
            putString("pet_bio",     profile.pet.description)
            apply()
        }
    }

    fun load(context: Context): UserProfile {
        val p    = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val base = AppConfig.buildMyProfile()
        return base.copy(
            name = p.getString("name", base.name) ?: base.name,
            age  = p.getInt("age", base.age),
            city = p.getString("city", base.city) ?: base.city,
            bio  = p.getString("bio", base.bio)   ?: base.bio,
            pet  = base.pet.copy(
                name        = p.getString("pet_name",    base.pet.name)        ?: base.pet.name,
                species     = p.getString("pet_species", base.pet.species)     ?: base.pet.species,
                breed       = p.getString("pet_breed",   base.pet.breed)       ?: base.pet.breed,
                age         = p.getInt("pet_age",        base.pet.age),
                description = p.getString("pet_bio",     base.pet.description) ?: base.pet.description
            )
        )
    }
}
