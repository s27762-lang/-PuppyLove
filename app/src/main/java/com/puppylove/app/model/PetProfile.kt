package com.puppylove.app.model

/**
 * Dane pupila – GŁÓWNA WIZYTÓWKA w aplikacji (Pet-First Identity).
 *
 * @param photoDrawableRes  ID zasobu drawable, np. R.drawable.pet_1
 *                          Wgraj plik pet_1.jpg do res/drawable/ i użyj R.drawable.pet_1
 * @param photoUrl          URL do zdjęcia z internetu – ma wyższy priorytet niż drawable
 *                          Wklej link w ImageAssets.PET_PHOTO_URLS lub bezpośrednio tu
 */
data class PetProfile(
    val name: String,
    val species: String,           // "Pies", "Kot", "Królik", "Papuga", ...
    val breed: String,
    val age: Int,                  // w latach
    val photoDrawableRes: Int? = null,
    val photoUrl: String = "",
    val description: String = ""
)
