package com.puppylove.app.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.google.android.material.chip.Chip
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.textfield.TextInputEditText
import com.puppylove.app.R
import com.puppylove.app.data.ProfileRepository
import com.puppylove.app.databinding.FragmentProfileBinding
import com.puppylove.app.model.Interest
import com.puppylove.app.model.UserProfile

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private var currentProfile: UserProfile? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadAndDisplay()
        binding.fabEditProfile.setOnClickListener { showEditDialog() }
    }

    // ════════════════════════════════════════════════════════════════════
    //  WCZYTAJ I WYŚWIETL PROFIL
    // ════════════════════════════════════════════════════════════════════

    private fun loadAndDisplay() {
        currentProfile = ProfileRepository.load(requireContext())
        bindProfile(currentProfile!!)
    }

    // ════════════════════════════════════════════════════════════════════
    //  DIALOG EDYCJI PROFILU
    // ════════════════════════════════════════════════════════════════════

    private fun showEditDialog() {
        val profile = currentProfile ?: return

        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_edit_profile, null)

        // Skrót do findViewByID
        fun et(id: Int): TextInputEditText = dialogView.findViewById(id)

        // Wypełnij pola aktualnymi danymi
        et(R.id.etName).setText(profile.name)
        et(R.id.etAge).setText(profile.age.toString())
        et(R.id.etCity).setText(profile.city)
        et(R.id.etBio).setText(profile.bio)
        et(R.id.etPetName).setText(profile.pet.name)
        et(R.id.etPetAge).setText(profile.pet.age.toString())
        et(R.id.etPetSpecies).setText(profile.pet.species)
        et(R.id.etPetBreed).setText(profile.pet.breed)
        et(R.id.etPetBio).setText(profile.pet.description)

        MaterialAlertDialogBuilder(requireContext())
            .setTitle("✏️  Edytuj profil")
            .setView(dialogView)
            .setPositiveButton("Zapisz") { _, _ ->

                val updated = profile.copy(
                    name = et(R.id.etName).text.toString().trim().ifEmpty { profile.name },
                    age  = et(R.id.etAge).text.toString().toIntOrNull() ?: profile.age,
                    city = et(R.id.etCity).text.toString().trim().ifEmpty { profile.city },
                    bio  = et(R.id.etBio).text.toString().trim(),
                    pet  = profile.pet.copy(
                        name        = et(R.id.etPetName).text.toString().trim().ifEmpty { profile.pet.name },
                        age         = et(R.id.etPetAge).text.toString().toIntOrNull() ?: profile.pet.age,
                        species     = et(R.id.etPetSpecies).text.toString().trim().ifEmpty { profile.pet.species },
                        breed       = et(R.id.etPetBreed).text.toString().trim().ifEmpty { profile.pet.breed },
                        description = et(R.id.etPetBio).text.toString().trim()
                    )
                )

                ProfileRepository.save(requireContext(), updated)
                currentProfile = updated
                bindProfile(updated)
            }
            .setNegativeButton("Anuluj", null)
            .show()
    }

    // ════════════════════════════════════════════════════════════════════
    //  BINDOWANIE DANYCH DO WIDOKU
    // ════════════════════════════════════════════════════════════════════

    private fun bindProfile(profile: UserProfile) {
        bindPetSection(profile)
        bindOwnerSection(profile)
        bindInterests(profile.interests)
        bindPreferences(profile)
    }

    private fun bindPetSection(profile: UserProfile) {
        val pet = profile.pet
        binding.tvMyPetNameOnPhoto.text = "${pet.name} 🐾"
        binding.tvMyPetBreedAge.text    = "${pet.breed} · ${pet.age} lata"
        binding.tvMyPetBio.text         = pet.description.ifEmpty { "" }
        binding.tvMyPetBio.visibility   = if (pet.description.isEmpty()) View.GONE else View.VISIBLE
        loadPetPhoto(pet.photoUrl, pet.photoDrawableRes)
    }

    private fun loadPetPhoto(url: String, drawableRes: Int?) {
        when {
            url.isNotEmpty() ->
                Glide.with(this).load(url)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_pet)
                    .error(R.drawable.placeholder_pet)
                    .centerCrop().into(binding.ivMyPetPhoto)

            drawableRes != null ->
                Glide.with(this).load(drawableRes)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_pet)
                    .centerCrop().into(binding.ivMyPetPhoto)

            else -> binding.ivMyPetPhoto.setImageResource(R.drawable.placeholder_pet)
        }
    }

    private fun bindOwnerSection(profile: UserProfile) {
        binding.tvMyNameAge.text = "${profile.name}, ${profile.age}"
        binding.tvMyCity.text    = profile.city
        binding.tvMyBio.text     = profile.bio
        loadOwnerPhoto(profile.photoUrl, profile.photoDrawableRes)
    }

    private fun loadOwnerPhoto(url: String, drawableRes: Int?) {
        when {
            url.isNotEmpty() ->
                Glide.with(this).load(url)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_user)
                    .circleCrop().into(binding.ivMyPhoto)

            drawableRes != null ->
                Glide.with(this).load(drawableRes)
                    .transition(DrawableTransitionOptions.withCrossFade())
                    .placeholder(R.drawable.placeholder_user)
                    .circleCrop().into(binding.ivMyPhoto)

            else -> binding.ivMyPhoto.setImageResource(R.drawable.placeholder_user)
        }
    }

    private fun bindInterests(interests: List<Interest>) {
        binding.chipGroupMyInterests.removeAllViews()
        interests.forEach { interest ->
            val chip = Chip(requireContext()).apply {
                text = interest.chipLabel()
                isClickable = false
                setTextColor(requireContext().getColor(R.color.colorInterestTagText))
                chipBackgroundColor =
                    requireContext().getColorStateList(R.color.colorInterestTagBg)
                chipStrokeWidth = 1f
                chipStrokeColor =
                    requireContext().getColorStateList(R.color.colorPrimaryLight)
                textSize = 13f
            }
            binding.chipGroupMyInterests.addView(chip)
        }
    }

    private fun bindPreferences(profile: UserProfile) {
        val prefs = profile.preferences
        binding.tvPrefGender.text   = "👤  ${getString(R.string.pref_gender,   prefs.preferredGender.displayName)}"
        binding.tvPrefAge.text      = "🎂  ${getString(R.string.pref_age_range, prefs.minAge, prefs.maxAge)}"
        binding.tvPrefDistance.text = "📍  ${getString(R.string.pref_distance,  prefs.maxDistanceKm)}"
        binding.tvPrefSpecies.text  = "🐾  ${getString(R.string.pref_species,   prefs.speciesDisplay())}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
