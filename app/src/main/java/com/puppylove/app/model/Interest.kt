package com.puppylove.app.model

import com.puppylove.app.data.ImageAssets

/**
 * Zainteresowania użytkownika.
 *
 * Każde zainteresowanie ma:
 *  - [displayName]  – polska nazwa wyświetlana w UI
 *  - [emoji]        – emoji fallback gdy brak ikony
 *  - [iconUrl]      – URL do ikony PNG/SVG (z ImageAssets)
 *                     Zostaw "" → wyświetli się samo emoji
 *
 * Jak dodać własną ikonę:
 *   1. Wgraj PNG/SVG do CDN lub serwera statycznego
 *   2. Wklej URL do odpowiedniej stałej w ImageAssets.kt
 *   (np. ImageAssets.ICON_HIKING = "https://cdn.../hiking.png")
 */
enum class Interest(
    val displayName: String,
    val emoji: String,
    val iconUrl: String = ""
) {
    HIKING(
        displayName = "Wędrówki",
        emoji = "🥾",
        iconUrl = ImageAssets.ICON_HIKING
    ),
    PHOTOGRAPHY(
        displayName = "Fotografia",
        emoji = "📷",
        iconUrl = ImageAssets.ICON_PHOTOGRAPHY
    ),
    COOKING(
        displayName = "Gotowanie",
        emoji = "🍳",
        iconUrl = ImageAssets.ICON_COOKING
    ),
    TRAVEL(
        displayName = "Podróże",
        emoji = "✈️",
        iconUrl = ImageAssets.ICON_TRAVEL
    ),
    YOGA(
        displayName = "Yoga",
        emoji = "🧘",
        iconUrl = ImageAssets.ICON_YOGA
    ),
    MUSIC(
        displayName = "Muzyka",
        emoji = "🎵",
        iconUrl = ImageAssets.ICON_MUSIC
    ),
    SPORTS(
        displayName = "Sport",
        emoji = "⚽",
        iconUrl = ImageAssets.ICON_SPORTS
    ),
    READING(
        displayName = "Czytanie",
        emoji = "📚",
        iconUrl = ImageAssets.ICON_READING
    ),
    GAMING(
        displayName = "Gaming",
        emoji = "🎮",
        iconUrl = ImageAssets.ICON_GAMING
    ),
    ART(
        displayName = "Sztuka",
        emoji = "🎨",
        iconUrl = ImageAssets.ICON_ART
    ),
    CYCLING(
        displayName = "Kolarstwo",
        emoji = "🚴",
        iconUrl = ImageAssets.ICON_CYCLING
    ),
    RUNNING(
        displayName = "Bieganie",
        emoji = "🏃",
        iconUrl = ImageAssets.ICON_RUNNING
    ),
    SWIMMING(
        displayName = "Pływanie",
        emoji = "🏊",
        iconUrl = ImageAssets.ICON_SWIMMING
    ),
    MOVIES(
        displayName = "Filmy",
        emoji = "🎬",
        iconUrl = ImageAssets.ICON_MOVIES
    ),
    PET_TRAINING(
        displayName = "Tresura",
        emoji = "🐾",
        iconUrl = ImageAssets.ICON_PET_TRAINING
    ),
    VOLUNTEERING(
        displayName = "Wolontariat",
        emoji = "🤝",
        iconUrl = ImageAssets.ICON_VOLUNTEERING
    );

    /** Zwraca etykietę chipu: emoji + nazwa, np. "🥾 Wędrówki" */
    fun chipLabel(): String = "$emoji $displayName"
}
