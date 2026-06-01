package com.puppylove.app.data

import com.puppylove.app.R
import com.puppylove.app.model.*

/**
 * 10 fikcyjnych profili do swipowania.
 *
 * ══════════════════════════════════════════════════════════════════════
 *  JAK DODAĆ ZDJĘCIA PUPILI:
 *
 *  OPCJA A – lokalne drawable (zalecane na demo):
 *    1. Skopiuj zdjęcia do: app/src/main/res/drawable/
 *    2. Nazwij je: pet_1.jpg, pet_2.jpg, ..., pet_10.jpg
 *    (odwołania do R.drawable.pet_1 itd. są już gotowe poniżej)
 *
 *  OPCJA B – URL zewnętrzny:
 *    Wklej linki do ImageAssets.PET_PHOTO_URLS (indeksy 1..10)
 *    URL ma wyższy priorytet niż lokalne drawable.
 * ══════════════════════════════════════════════════════════════════════
 */
object MockData {

    /**
     * Zwraca drawable ID dla zdjęcia pupila (pet_1..pet_10).
     * Jeśli plik nie istnieje w drawable, Glide użyje placeholder_pet.
     */
    private fun petDrawable(index: Int): Int = when (index) {
        1  -> R.drawable.pet_1
        2  -> R.drawable.pet_2
        3  -> R.drawable.pet_3
        4  -> R.drawable.pet_4
        5  -> R.drawable.pet_5
        6  -> R.drawable.pet_6
        7  -> R.drawable.pet_7
        8  -> R.drawable.pet_8
        9  -> R.drawable.pet_9
        10 -> R.drawable.pet_10
        else -> R.drawable.placeholder_pet
    }

    /** Zwraca URL z ImageAssets (pusty string = brak URL → użyj drawable) */
    private fun petUrl(index: Int): String = ImageAssets.PET_PHOTO_URLS[index] ?: ""

    // ════════════════════════════════════════════════════════════════════
    //  LISTA 10 PROFILI
    // ════════════════════════════════════════════════════════════════════
    val profiles: List<UserProfile> = listOf(

        // ─── PROFIL 1 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_1",
            name = "Ania",
            age = 28,
            gender = Gender.FEMALE,
            bio = "Każdy poranek zaczynam od 5 km biegu z Reksiem. " +
                  "Szukam kogoś, kto rozumie psią miłość 🐾",
            city = "Kraków",
            distanceKm = 12,
            interests = listOf(Interest.RUNNING, Interest.HIKING, Interest.PHOTOGRAPHY),
            preferences = UserPreferences(preferredGender = Gender.FEMALE, minAge = 22, maxAge = 32),
            pet = PetProfile(
                name = "Reks",
                species = "Pies",
                breed = "Kundelek",
                age = 4,
                photoDrawableRes = petDrawable(1),
                photoUrl = petUrl(1),
                description = "Energiczny mistrz frisbee. IQ wyższe niż u połowy znajomych."
            )
        ),

        // ─── PROFIL 2 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_2",
            name = "Marta",
            age = 24,
            gender = Gender.FEMALE,
            bio = "Klops rządzi moim sercem i połową mieszkania. " +
                  "Szukam kogoś z podobnym poczuciem humoru 🐱",
            city = "Warszawa",
            distanceKm = 8,
            interests = listOf(Interest.ART, Interest.READING, Interest.COOKING),
            preferences = UserPreferences(preferredGender = Gender.MALE, minAge = 23, maxAge = 33),
            pet = PetProfile(
                name = "Klops",
                species = "Pies",
                breed = "Mops",
                age = 2,
                photoDrawableRes = petDrawable(2),
                photoUrl = petUrl(2),
                description = "Wielki, puszysty i doskonale o tym wie."
            )
        ),

        // ─── PROFIL 3 ────────────────────────────────────────────────
        UserProfile(
    id = "profile_3",
    name = "Eliza",
    age = 29,
    gender = Gender.FEMALE,
    bio = "Chata nad jeziorem, dwa koty i gitara. " +
          "Może brakuje tylko jednej osoby do kompletu.",
    city = "Warszawa",
    distanceKm = 14,
    photoDrawableRes = R.drawable.owner_3,  // ← TUTAJ zdjęcie właścicielki
    interests = listOf(Interest.TRAVEL, Interest.MUSIC, Interest.CYCLING),
    preferences = UserPreferences(preferredGender = Gender.ANY, minAge = 25, maxAge = 38),
    pet = PetProfile(
        name = "Filemon",
        species = "Kot",
        breed = "Brytol",
        age = 5,
        photoDrawableRes = petDrawable(3),  // ← TUTAJ zdjęcie kota (pet_3.jpg)
        photoUrl = petUrl(3),
        description = "Dostojny i niezależny, ale przytulasy – pod warunkiem dobrego humoru – akceptuje."
    )
),

        // ─── PROFIL 4 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_4",
            name = "Zofia",
            age = 27,
            gender = Gender.FEMALE,
            bio = "Weganka, joginka, mama kici. " +
                  "Tak, Marchewka też je sałatki 🥬",
            city = "Warszawa",
            distanceKm = 3,
            interests = listOf(Interest.YOGA, Interest.COOKING, Interest.VOLUNTEERING),
            preferences = UserPreferences(preferredGender = Gender.FEMALE, minAge = 24, maxAge = 34),
            pet = PetProfile(
                name = "Marchewka",
                species = "Kot",
                breed = "Dachowiec",
                age = 1,
                photoDrawableRes = petDrawable(4),
                photoUrl = petUrl(4),
                description = "Miłośniczka marchewki i wolności. Uszy jak skrzydła."
            )
        ),

        // ─── PROFIL 5 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_5",
            name = "Olga",
            age = 30,
            gender = Gender.FEMALE,
            bio = "Programista + kot = jeden szczęśliwy człowiek. " +
                  "Tris recenzuje mój kod: 4/5 gwiazdek.",
            city = "Warszawa",
            distanceKm = 6,
            interests = listOf(Interest.GAMING, Interest.HIKING, Interest.MOVIES),
            preferences = UserPreferences(preferredGender = Gender.FEMALE, minAge = 24, maxAge = 35),
            pet = PetProfile(
                name = "Tris",
                species = "Kot",
                breed = "Mieszaniec",
                age = 6,
                photoDrawableRes = petDrawable(5),
                photoUrl = petUrl(5),
                description = "Senior developer w firmie Piotr & Azor Sp. z o.o."
            )
        ),

        // ─── PROFIL 6 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_6",
            name = "Agnieszka",
            age = 25,
            gender = Gender.FEMALE,
            bio = "Studentka weterynarii. Tybalt to mój pacjent nr 1 – i najlepszy 🐾",
            city = "Warszawa",
            distanceKm = 18,
            interests = listOf(Interest.PET_TRAINING, Interest.SWIMMING, Interest.PHOTOGRAPHY),
            preferences = UserPreferences(preferredGender = Gender.MALE, minAge = 21, maxAge = 30),
            pet = PetProfile(
                name = "Tybalt",
                species = "Pies",
                breed = "Kundel",
                age = 2,
                photoDrawableRes = petDrawable(6),
                photoUrl = petUrl(6),
                description = "Mały pies, wielkie plany. Tresuje Agnieszkę od 2 lat."
            )
        ),

        // ─── PROFIL 7 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_7",
            name = "Janka",
            age = 35,
            gender = Gender.FEMALE,
            bio = "Trenerka personalna. Luna biega ze mną... prawie. " +
                  "Zdrowy styl życia > wszystko.",
            city = "Warszawa",
            distanceKm = 5,
            interests = listOf(Interest.SPORTS, Interest.RUNNING, Interest.CYCLING),
            preferences = UserPreferences(preferredGender = Gender.FEMALE, minAge = 26, maxAge = 38),
            pet = PetProfile(
                name = "Luna",
                species = "Królik",
                breed = "Biały Marchewkator",
                age = 3,
                photoDrawableRes = petDrawable(7),
                photoUrl = petUrl(7),
                description = "Kocha śnieg i bieg. W mieszkaniu daje radę – po swojemu."
            )
        ),

        // ─── PROFIL 8 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_8",
            name = "Karolina",
            age = 29,
            gender = Gender.FEMALE,
            bio = "Fotografka i podróżniczka. Kruszynka była ze mną w 5 krajach 🌍",
            city = "Warszawa",
            distanceKm = 11,
            interests = listOf(Interest.TRAVEL, Interest.PHOTOGRAPHY, Interest.ART),
            preferences = UserPreferences(preferredGender = Gender.ANY, minAge = 25, maxAge = 40),
            pet = PetProfile(
                name = "Kruszynka",
                species = "Pies",
                breed = "Brak",
                age = 4,
                photoDrawableRes = petDrawable(8),
                photoUrl = petUrl(8),
                description = "Torba podróżna? Mieści się. Jest dosłownie wszędzie."
            )
        ),

        // ─── PROFIL 9 ────────────────────────────────────────────────
        UserProfile(
            id = "profile_9",
            name = "Kaja",
            age = 26,
            gender = Gender.FEMALE,
            bio = "Muzyk, gitarzystka. Whiskers to jedyny krytyk, którego słucham 🎸",
            city = "Warszawa",
            distanceKm = 15,
            interests = listOf(Interest.MUSIC, Interest.ART, Interest.MOVIES),
            preferences = UserPreferences(preferredGender = Gender.FEMALE, minAge = 20, maxAge = 30),
            pet = PetProfile(
                name = "Whiskers",
                species = "Szynszyla",
                breed = "Szara",
                age = 3,
                photoDrawableRes = petDrawable(9),
                photoUrl = petUrl(9),
                description = "Wąsy i spojrzenie z wyższością. Klasyk."
            )
        ),

        // ─── PROFIL 10 ───────────────────────────────────────────────
        UserProfile(
            id = "profile_10",
            name = "Natalia",
            age = 31,
            gender = Gender.FEMALE,
            bio = "Architektka wnętrz. Orzeszek jest moją muzą i współlokatorem. " +
                  "Razem tworzymy piękne przestrzenie 🏡",
            city = "Gdynia",
            distanceKm = 9,
            interests = listOf(Interest.ART, Interest.COOKING, Interest.READING),
            preferences = UserPreferences(preferredGender = Gender.MALE, minAge = 28, maxAge = 40),
            pet = PetProfile(
                name = "Orzeszek",
                species = "Rybka",
                breed = "Welon Bojownik",
                age = 1,
                photoDrawableRes = petDrawable(10),
                photoUrl = petUrl(10),
                description = "Puszysty jak marzenie. Konsultant ds. wnętrz."
            )
        )
    )
}
