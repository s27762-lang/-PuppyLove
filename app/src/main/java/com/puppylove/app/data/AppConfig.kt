package com.puppylove.app.data

import com.puppylove.app.R
import com.puppylove.app.model.*

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                  KONFIGURACJA TWOJEGO PROFILU                        ║
 * ║                                                                      ║
 * ║  To jest główny plik konfiguracyjny aplikacji.                       ║
 * ║  Edytuj poniższe sekcje (1–5), żeby ustawić swoje konto.            ║
 * ║  Nie zmieniaj funkcji buildMyProfile() na dole.                     ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 */
object AppConfig {

    // ════════════════════════════════════════════════════════════════════
    //  1. TWOJE DANE OSOBOWE
    // ════════════════════════════════════════════════════════════════════

    /** Imię wyświetlane w aplikacji */
    const val MY_NAME = "Szczepan"

    /** Twój wiek */
    const val MY_AGE = 26

    /** Twoja płeć: Gender.FEMALE / Gender.MALE / Gender.OTHER */
    val MY_GENDER = Gender.MALE

    /** Krótki opis o Tobie (bio) */
    const val MY_BIO =
        "Miłośniczk zwierząt, żeglarstwa, wędrówek i dobrej kawy ☕ " +
        "Kryspin jest moim najlepszym przyjacielem i towarzyszem przygód!"

    /** Twoje miasto */
    const val MY_CITY = "Warszawa"

    // ════════════════════════════════════════════════════════════════════
    //  2. TWOJE ZDJĘCIE PROFILOWE (widoczne po matchu)
    //     Wybierz JEDNĄ opcję: drawable (lokalne) LUB URL
    // ════════════════════════════════════════════════════════════════════

    /**
     * OPCJA A – plik lokalny
     * Umieść zdjęcie jako: app/src/main/res/drawable/my_photo.jpg
     * Zmień R.drawable.placeholder_user na R.drawable.my_photo
     */
    val MY_PHOTO_DRAWABLE: Int? = R.drawable.my_photo
    //  ↑ Gdy masz swoje zdjęcie: zmień na R.drawable.my_photo

    /**
     * OPCJA B – URL zdjęcia z internetu
     * Musi być publicznie dostępny (np. link z Google Drive, CDN)
     * Gdy nie pusty → URL ma wyższy priorytet niż drawable powyżej
     */
    const val MY_PHOTO_URL = ""
    // Przykład: const val MY_PHOTO_URL = "https://drive.google.com/uc?id=TWOJE_ID"

    // ════════════════════════════════════════════════════════════════════
    //  3. TWÓJ PUPIL
    // ════════════════════════════════════════════════════════════════════

    /** Imię pupila */
    const val MY_PET_NAME = "Kryspin"

    /** Gatunek: "Pies" / "Kot" / "Królik" / "Papuga" / inny */
    const val MY_PET_SPECIES = "Gekon"

    /** Rasa */
    const val MY_PET_BREED = "Czerownoplam mniejszy"

    /** Wiek w latach */
    const val MY_PET_AGE = 2

    /** Krótki opis pupila */
    const val MY_PET_BIO = "Energiczny i przyjazny – uwielbia leniuchować jak ja! 🐾"

    /**
     * Zdjęcie pupila – OPCJA A: plik lokalny
     * Umieść jako: app/src/main/res/drawable/my_pet.jpg
     * Zmień R.drawable.placeholder_pet na R.drawable.my_pet
     */
    val MY_PET_PHOTO_DRAWABLE: Int? = R.drawable.my_pet
    //  ↑ Gdy masz zdjęcie: zmień na R.drawable.my_pet

    /**
     * Zdjęcie pupila – OPCJA B: URL z internetu
     */
    const val MY_PET_PHOTO_URL = ""
    // Przykład: const val MY_PET_PHOTO_URL = "https://example.com/burek.jpg"

    // ════════════════════════════════════════════════════════════════════
    //  4. ZAINTERESOWANIA
    //     Wybierz z listy poniżej (min. 1, maks. 8 wygląda najlepiej)
    //     Pełna lista wartości → patrz: model/Interest.kt
    // ════════════════════════════════════════════════════════════════════
    val MY_INTERESTS = listOf(
        Interest.HIKING,
        Interest.PHOTOGRAPHY,
        Interest.COOKING,
        Interest.TRAVEL,
        Interest.YOGA
        // Możesz dodać lub usunąć, np.:
        // Interest.MUSIC,
        // Interest.READING,
        // Interest.CYCLING,
        // Interest.RUNNING
    )

    // ════════════════════════════════════════════════════════════════════
    //  5. PREFERENCJE DOPASOWAŃ
    // ════════════════════════════════════════════════════════════════════
    val MY_PREFERENCES = UserPreferences(
        /** Płeć: Gender.MALE / Gender.FEMALE / Gender.OTHER / Gender.ANY */
        preferredGender = Gender.MALE,

        /** Przedział wiekowy kandydata */
        minAge = 22,
        maxAge = 35,

        /** Maksymalna odległość w km */
        maxDistanceKm = 50,

        /** Preferowane gatunki zwierząt (pusta lista = wszystkie) */
        preferredPetSpecies = listOf("Pies", "Kot")
    )

    // ════════════════════════════════════════════════════════════════════
    //  BUDOWANIE PROFILU – nie edytuj tej funkcji
    // ════════════════════════════════════════════════════════════════════
    fun buildMyProfile(): UserProfile = UserProfile(
        id = "user_me",
        name = MY_NAME,
        age = MY_AGE,
        gender = MY_GENDER,
        bio = MY_BIO,
        photoDrawableRes = MY_PHOTO_DRAWABLE,
        photoUrl = MY_PHOTO_URL,
        city = MY_CITY,
        distanceKm = 0,
        interests = MY_INTERESTS,
        preferences = MY_PREFERENCES,
        pet = PetProfile(
            name = MY_PET_NAME,
            species = MY_PET_SPECIES,
            breed = MY_PET_BREED,
            age = MY_PET_AGE,
            photoDrawableRes = MY_PET_PHOTO_DRAWABLE,
            photoUrl = MY_PET_PHOTO_URL,
            description = MY_PET_BIO
        )
    )
}
