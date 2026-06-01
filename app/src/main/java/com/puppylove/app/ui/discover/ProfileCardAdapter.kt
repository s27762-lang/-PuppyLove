package com.puppylove.app.ui.discover

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.google.android.material.chip.Chip
import com.puppylove.app.R
import com.puppylove.app.databinding.ItemSwipeCardBinding
import com.puppylove.app.model.UserProfile

/**
 * Adapter kart swipe dla CardStackView.
 *
 * Ładowanie zdjęcia pupila (priorytet):
 *   1. URL z ImageAssets.PET_PHOTO_URLS (gdy nie pusty)
 *   2. Lokalny drawable R.drawable.pet_1..pet_10
 *   3. Placeholder @drawable/placeholder_pet
 */
class ProfileCardAdapter(
    private val context: Context,
    private val profiles: MutableList<UserProfile>
) : RecyclerView.Adapter<ProfileCardAdapter.CardViewHolder>() {

    inner class CardViewHolder(
        private val binding: ItemSwipeCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(profile: UserProfile) = with(binding) {
            // ── Załaduj zdjęcie pupila ──────────────────────────────
            loadPetPhoto(profile)

            // ── Tekst na karcie ─────────────────────────────────────
            tvPetName.text = profile.petCardLabel()          // "Reks, 4 l."
            tvPetBreed.text = profile.pet.breed              // "Border Collie"
            tvOwnerInfo.text = profile.ownerCardLabel()      // "Karol, 28 · Kraków · 12 km"

            // ── Chipy zainteresowań (max 3 na karcie) ───────────────
            chipGroupCardInterests.removeAllViews()
            profile.interests.take(3).forEach { interest ->
                val chip = Chip(context).apply {
                    text = interest.chipLabel()              // "🥾 Wędrówki"
                    textSize = 11f
                    isClickable = false
                    setTextColor(context.getColor(R.color.colorInterestTagText))
                    chipBackgroundColor =
                        context.getColorStateList(R.color.colorInterestTagBg)
                    chipStrokeWidth = 0f

                    // ═══════════════════════════════════════════════
                    //  IKONA ZAINTERESOWANIA z URL
                    //  Gdy interest.iconUrl nie jest pusty → Glide
                    //  ładuje ikonę z CDN. W przeciwnym razie chip
                    //  pokazuje samo emoji w tekście.
                    // ═══════════════════════════════════════════════
                    if (interest.iconUrl.isNotEmpty()) {
                        isChipIconVisible = true
                        Glide.with(context)
                            .load(interest.iconUrl)
                            .into(newChipIconTarget(this))
                    }
                }
                chipGroupCardInterests.addView(chip)
            }

            // ── Stemple LIKE/NOPE: zeruj przy nowej karcie ──────────
            tvStampLike.alpha = 0f
            tvStampNope.alpha = 0f
        }

        // ── Helpers ─────────────────────────────────────────────────

        private fun loadPetPhoto(profile: UserProfile) {
            val petPhoto = profile.pet
            val glideRequest = Glide.with(context)

            when {
                // Priorytet 1: URL zewnętrzny
                petPhoto.photoUrl.isNotEmpty() -> {
                    glideRequest
                        .load(petPhoto.photoUrl)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .placeholder(R.drawable.placeholder_pet)
                        .error(R.drawable.placeholder_pet)
                        .centerCrop()
                        .into(binding.ivPetPhoto)
                }
                // Priorytet 2: Lokalne drawable
                petPhoto.photoDrawableRes != null -> {
                    glideRequest
                        .load(petPhoto.photoDrawableRes)
                        .transition(DrawableTransitionOptions.withCrossFade())
                        .placeholder(R.drawable.placeholder_pet)
                        .error(R.drawable.placeholder_pet)
                        .centerCrop()
                        .into(binding.ivPetPhoto)
                }
                // Fallback: placeholder
                else -> {
                    binding.ivPetPhoto.setImageResource(R.drawable.placeholder_pet)
                }
            }
        }

        /** Cel do wczytania ikony zainteresowania do Chipa przez Glide */
        private fun newChipIconTarget(chip: Chip) =
            object : com.bumptech.glide.request.target.CustomTarget<android.graphics.drawable.Drawable>() {
                override fun onResourceReady(
                    resource: android.graphics.drawable.Drawable,
                    t: com.bumptech.glide.request.transition.Transition<in android.graphics.drawable.Drawable>?
                ) {
                    chip.chipIcon = resource
                }
                override fun onLoadCleared(p: android.graphics.drawable.Drawable?) {}
            }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemSwipeCardBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind(profiles[position])
    }

    override fun getItemCount(): Int = profiles.size

    /** Usuwa kartę z widocznego stosu (po swipe) */
    fun removeTop() {
        if (profiles.isNotEmpty()) {
            profiles.removeAt(0)
            notifyItemRemoved(0)
        }
    }

    /** Przywraca ostatnio usuniętą kartę (rewind) */
    fun restoreTop(profile: UserProfile) {
        profiles.add(0, profile)
        notifyItemInserted(0)
    }

    fun getProfiles(): List<UserProfile> = profiles.toList()
}
