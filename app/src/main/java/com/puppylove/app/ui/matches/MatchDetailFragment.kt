package com.puppylove.app.ui.matches

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.google.android.material.chip.Chip
import com.puppylove.app.R
import com.puppylove.app.data.MockData
import com.puppylove.app.databinding.FragmentMatchDetailBinding
import com.puppylove.app.model.UserProfile

/**
 * Ekran "Match!" – odsłania profil właściciela po wzajemnym polubieniu.
 *
 * Aby dodać zdjęcie właściciela profilu 3:
 *   1. Wgraj plik: res/drawable/owner_3.jpg
 *   2. W MockData.kt dla profile_3 ustaw: photoDrawableRes = R.drawable.owner_3
 */
class MatchDetailFragment : Fragment() {

    private var _binding: FragmentMatchDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMatchDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val profileId = arguments?.getString("profileId") ?: run {
            findNavController().navigateUp()
            return
        }
        val profile = MockData.profiles.find { it.id == profileId } ?: run {
            findNavController().navigateUp()
            return
        }

        bindMatchProfile(profile)

        binding.btnContinue.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun bindMatchProfile(profile: UserProfile) {

        // ── Dane właściciela ──────────────────────────────────────────
        binding.tvMatchOwnerName.text = "${profile.name}, ${profile.age}"
        binding.tvMatchCity.text      = "📍 ${profile.city}"
        binding.tvMatchBio.text       = profile.bio

        // ── Zdjęcie właściciela ───────────────────────────────────────
        when {
            profile.photoUrl.isNotEmpty() ->
                Glide.with(this)
                    .load(profile.photoUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_user)
                    .error(R.drawable.placeholder_user)
                    .circleCrop()
                    .into(binding.ivMatchOwnerPhoto)

            profile.photoDrawableRes != null ->
                Glide.with(this)
                    .load(profile.photoDrawableRes)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_user)
                    .circleCrop()
                    .into(binding.ivMatchOwnerPhoto)

            else ->
                binding.ivMatchOwnerPhoto.setImageResource(R.drawable.placeholder_user)
        }

        // ── Dane pupila ───────────────────────────────────────────────
        binding.tvMatchPetName.text  = "${profile.pet.name} 🐾"
        binding.tvMatchPetBreed.text = "${profile.pet.breed} · ${profile.pet.age} l."
        binding.tvMatchPetBio.text   = profile.pet.description

        // ── Zdjęcie pupila ────────────────────────────────────────────
        when {
            profile.pet.photoUrl.isNotEmpty() ->
                Glide.with(this)
                    .load(profile.pet.photoUrl)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_pet)
                    .centerCrop()
                    .into(binding.ivMatchPetPhoto)

            profile.pet.photoDrawableRes != null ->
                Glide.with(this)
                    .load(profile.pet.photoDrawableRes)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_pet)
                    .centerCrop()
                    .into(binding.ivMatchPetPhoto)

            else ->
                binding.ivMatchPetPhoto.setImageResource(R.drawable.placeholder_pet)
        }

        // ── Zainteresowania ───────────────────────────────────────────
        binding.chipGroupMatchInterests.removeAllViews()
        profile.interests.forEach { interest ->
            val chip = Chip(requireContext()).apply {
                text = interest.chipLabel()
                isClickable = false
                setTextColor(requireContext().getColor(R.color.colorInterestTagText))
                chipBackgroundColor =
                    requireContext().getColorStateList(R.color.colorInterestTagBg)
                chipStrokeWidth = 0f
            }
            binding.chipGroupMatchInterests.addView(chip)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
