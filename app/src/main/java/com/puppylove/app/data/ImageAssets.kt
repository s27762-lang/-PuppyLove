package com.puppylove.app.data

/**
 * ╔══════════════════════════════════════════════════════════════════════╗
 * ║                    IMAGE ASSETS – PUPPY LOVE                         ║
 * ║                                                                      ║
 * ║  Centralne miejsce na WSZYSTKIE linki do grafik zewnętrznych.        ║
 * ║                                                                      ║
 * ║  JAK UŻYWAĆ:                                                         ║
 * ║  • Wklej URL do odpowiedniej stałej (musi być publicznie dostępny)   ║
 * ║  • Zostaw "" → Glide użyje lokalnego drawable lub pokaże placeholder ║
 * ║  • Formaty obsługiwane: JPEG, PNG, WebP, GIF, SVG (przez Glide)     ║
 * ║                                                                      ║
 * ║  Glide ładuje URL gdy nie jest pusty, w przeciwnym razie drawable.   ║
 * ╚══════════════════════════════════════════════════════════════════════╝
 */
object ImageAssets {

    // ════════════════════════════════════════════════════════════════════
    //  BRANDING I ELEMENTY UX
    // ════════════════════════════════════════════════════════════════════

    /**
     * Logo aplikacji (wysokiej rozdzielczości, min. 512x512px)
     * Używane: nagłówek ekranu Discover, splash screen
     * Lokalny fallback: @drawable/ic_app_logo
     */
    const val LOGO_URL = ""
    // Przykład: const val LOGO_URL = "https://cdn.puppylove.app/logo_hires.png"

    /**
     * Wzór tła (np. łapki/serca) – kafelkowany pattern
     * Używane: tło ekranów aplikacji
     * Lokalny fallback: kolor @color/colorBackground
     */
    const val BG_PATTERN_URL = ""

    /**
     * Grafika ekranu powitalnego (splash screen)
     * Rozmiar: fullscreen, np. 1080x1920px
     */
    const val SPLASH_IMAGE_URL = ""

    /**
     * Animacja/grafika "It's a Match!" po wzajemnym polubieniu
     * Format: GIF lub PNG
     */
    const val MATCH_ANIMATION_URL = ""

    /**
     * Nakładka LIKE na karcie (zielona łapka/serce)
     * Wyświetlana przy swipe w prawo
     * Rozmiar: 120x120dp PNG z przezroczystym tłem
     */
    const val OVERLAY_LIKE_ICON_URL = ""

    /**
     * Nakładka NOPE na karcie (czerwone X)
     * Wyświetlana przy swipe w lewo
     */
    const val OVERLAY_NOPE_ICON_URL = ""

    // ════════════════════════════════════════════════════════════════════
    //  IKONY ZAINTERESOWAŃ
    //  Zalecany format: PNG/SVG, rozmiar 48x48dp, tło transparentne
    //  Styl: kolorowy, przyjazny, spójny (np. flat design, Material)
    // ════════════════════════════════════════════════════════════════════

    /** 🥾 Wędrówki / Trekking */
    const val ICON_HIKING = ""

    /** 📷 Fotografia */
    const val ICON_PHOTOGRAPHY = ""

    /** 🍳 Gotowanie */
    const val ICON_COOKING = ""

    /** ✈️ Podróże */
    const val ICON_TRAVEL = ""

    /** 🧘 Yoga */
    const val ICON_YOGA = ""

    /** 🎵 Muzyka */
    const val ICON_MUSIC = ""

    /** ⚽ Sport */
    const val ICON_SPORTS = ""

    /** 📚 Czytanie */
    const val ICON_READING = ""

    /** 🎮 Gaming */
    const val ICON_GAMING = ""

    /** 🎨 Sztuka */
    const val ICON_ART = ""

    /** 🚴 Kolarstwo */
    const val ICON_CYCLING = ""

    /** 🏃 Bieganie */
    const val ICON_RUNNING = ""

    /** 🏊 Pływanie */
    const val ICON_SWIMMING = ""

    /** 🎬 Filmy */
    const val ICON_MOVIES = ""

    /** 🐾 Tresura zwierząt */
    const val ICON_PET_TRAINING = ""

    /** 🤝 Wolontariat */
    const val ICON_VOLUNTEERING = ""

    // ════════════════════════════════════════════════════════════════════
    //  IKONY GATUNKÓW ZWIERZĄT
    //  Wyświetlane przy nazwie gatunku (na karcie i profilu)
    //  Rozmiar: 24x24dp, tło transparentne
    // ════════════════════════════════════════════════════════════════════

    /** Ikona psa 🐕 */
    const val SPECIES_ICON_DOG = ""

    /** Ikona kota 🐈 */
    const val SPECIES_ICON_CAT = ""

    /** Ikona królika 🐇 */
    const val SPECIES_ICON_RABBIT = ""

    /** Ikona ogólna dla innych gatunków 🐾 */
    const val SPECIES_ICON_OTHER = ""

    // ════════════════════════════════════════════════════════════════════
    //  IKONY DOLNEJ NAWIGACJI (opcjonalne – zastępują wektory XML)
    //  Jeśli zostawisz "", używane są ikony z res/drawable/ic_paw.xml itp.
    //  Rozmiar: 24x24dp, kolor biały lub dostosowany
    // ════════════════════════════════════════════════════════════════════

    /** Ikona zakładki "Odkrywaj" (łapka) */
    const val NAV_ICON_DISCOVER = ""

    /** Ikona zakładki "Dopasowania" (serce) */
    const val NAV_ICON_MATCHES = ""

    /** Ikona zakładki "Profil" (sylwetka) */
    const val NAV_ICON_PROFILE = ""

    // ════════════════════════════════════════════════════════════════════
    //  ZDJĘCIA PUPILI – PROFILE FIKCYJNE (10 profili do swipowania)
    //
    //  OPCJA A: Lokalne zdjęcia (ZALECANE)
    //  ─────────────────────────────────────────────────────────────────
    //  1. Skopiuj zdjęcia pupili do folderu:
    //     app/src/main/res/drawable/
    //  2. Nadaj nazwy: pet_1.jpg, pet_2.jpg, ..., pet_10.jpg
    //  3. W MockData.kt już są odwołania do R.drawable.pet_1 itd.
    //     (jeśli pliki istnieją, zostaną załadowane automatycznie)
    //
    //  OPCJA B: Zewnętrzne URL (wklej poniżej)
    //  ─────────────────────────────────────────────────────────────────
    //  Wklej publiczne URL do zdjęć pupili.
    //  Gdy URL nie jest pusty, ma WYŻSZY PRIORYTET niż drawable.
    //
    //  Format zdjęć: JPEG lub PNG, min. 800x800px (karta swipe jest kwadratowa)
    // ════════════════════════════════════════════════════════════════════
    val PET_PHOTO_URLS = mapOf(
        1  to "",    // Profil: Karol + Reks (Border Collie)
        2  to "",    // Profil: Marta + Mruczek (Maine Coon)
        3  to "",    // Profil: Tomasz + Filemon (Kot norweski)
        4  to "",    // Profil: Zofia + Marchewka (Królik Holland Lop)
        5  to "",    // Profil: Piotr + Azor (Golden Retriever)
        6  to "",    // Profil: Agnieszka + Tybalt (Jack Russell)
        7  to "",    // Profil: Michał + Luna (Husky)
        8  to "",    // Profil: Karolina + Kruszynka (Chihuahua)
        9  to "",    // Profil: Bartosz + Whiskers (Kot dachowiec)
        10 to ""     // Profil: Natalia + Orzeszek (Angora angielska)
    )

    // ════════════════════════════════════════════════════════════════════
    //  PLACEHOLDER – gdy brak zdjęcia
    //  Lokalny fallback: @drawable/placeholder_pet
    // ════════════════════════════════════════════════════════════════════

    /** Placeholder zdjęcia pupila */
    const val PET_PLACEHOLDER_URL = ""

    /** Placeholder zdjęcia właściciela */
    const val USER_PLACEHOLDER_URL = ""
}
