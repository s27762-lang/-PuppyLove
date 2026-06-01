package com.puppylove.app.ui.discover

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.AccelerateInterpolator
import android.view.animation.LinearInterpolator
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.DefaultItemAnimator
import com.yuyakaido.android.cardstackview.*
import com.puppylove.app.R
import com.puppylove.app.data.MockData
import com.puppylove.app.databinding.FragmentDiscoverBinding
import com.puppylove.app.model.UserProfile

class DiscoverFragment : Fragment(), CardStackListener {

    private var _binding: FragmentDiscoverBinding? = null
    private val binding get() = _binding!!

    private lateinit var cardStackManager: CardStackLayoutManager
    private lateinit var adapter: ProfileCardAdapter

    private val removedCards = ArrayDeque<UserProfile>()
    private var currentIndex = 0

    /** Aktualnie widoczny profil (ustawiany w onCardAppeared) */
    private var currentProfile: UserProfile? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDiscoverBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCardStack()
        setupButtons()
        updateCounter()
    }

    // ════════════════════════════════════════════════════════════════════
    //  KONFIGURACJA CARDSTACKVIEW
    // ════════════════════════════════════════════════════════════════════

    private fun setupCardStack() {
        val profiles = MockData.profiles.toMutableList()
        adapter = ProfileCardAdapter(requireContext(), profiles)

        cardStackManager = CardStackLayoutManager(requireContext(), this).apply {
            setStackFrom(StackFrom.None)
            setVisibleCount(3)
            setTranslationInterval(8.0f)
            setScaleInterval(0.95f)
            setSwipeThreshold(0.3f)
            setMaxDegree(20.0f)
            setDirections(Direction.FREEDOM)
            setCanScrollHorizontal(true)
            setCanScrollVertical(false)
            setSwipeableMethod(SwipeableMethod.AutomaticAndManual)
            setOverlayInterpolator(LinearInterpolator())
        }

        binding.cardStackView.apply {
            layoutManager = cardStackManager
            adapter = this@DiscoverFragment.adapter
            (itemAnimator as? DefaultItemAnimator)?.supportsChangeAnimations = false
        }

        // Ustaw pierwszy profil
        currentProfile = MockData.profiles.firstOrNull()
    }

    // ════════════════════════════════════════════════════════════════════
    //  PRZYCISKI AKCJI
    // ════════════════════════════════════════════════════════════════════

    private fun setupButtons() {
        binding.btnLike.setOnClickListener {
            if (adapter.itemCount == 0) return@setOnClickListener
            val setting = SwipeAnimationSetting.Builder()
                .setDirection(Direction.Right)
                .setDuration(Duration.Normal.duration)
                .setInterpolator(AccelerateInterpolator())
                .build()
            cardStackManager.setSwipeAnimationSetting(setting)
            binding.cardStackView.swipe()
        }

        binding.btnNope.setOnClickListener {
            if (adapter.itemCount == 0) return@setOnClickListener
            val setting = SwipeAnimationSetting.Builder()
                .setDirection(Direction.Left)
                .setDuration(Duration.Normal.duration)
                .setInterpolator(AccelerateInterpolator())
                .build()
            cardStackManager.setSwipeAnimationSetting(setting)
            binding.cardStackView.swipe()
        }

        binding.btnRewind.setOnClickListener {
            if (removedCards.isEmpty()) {
                Toast.makeText(context, "Brak kart do cofnięcia", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val setting = RewindAnimationSetting.Builder()
                .setDirection(Direction.Bottom)
                .setDuration(Duration.Normal.duration)
                .setInterpolator(AccelerateInterpolator())
                .build()
            cardStackManager.setRewindAnimationSetting(setting)

            val restored = removedCards.removeLast()
            adapter.restoreTop(restored)
            binding.cardStackView.rewind()
            currentIndex = maxOf(0, currentIndex - 1)
            currentProfile = restored
            updateCounter()
            showCards()
        }
    }

    // ════════════════════════════════════════════════════════════════════
    //  CARDSTACKLISTENER
    // ════════════════════════════════════════════════════════════════════

    override fun onCardDragging(direction: Direction, ratio: Float) {
        val topView = binding.cardStackView.layoutManager
            ?.findViewByPosition(currentIndex) ?: return
        val likeStamp = topView.findViewById<View>(R.id.tvStampLike)
        val nopeStamp = topView.findViewById<View>(R.id.tvStampNope)
        when (direction) {
            Direction.Right -> { likeStamp?.alpha = ratio;  nopeStamp?.alpha = 0f }
            Direction.Left  -> { nopeStamp?.alpha = ratio;  likeStamp?.alpha = 0f }
            else            -> { likeStamp?.alpha = 0f;     nopeStamp?.alpha = 0f }
        }
    }

    override fun onCardSwiped(direction: Direction) {
        val swipedProfile = adapter.getProfiles().firstOrNull()

        // Zachowaj do ewentualnego cofnięcia
        swipedProfile?.let { removedCards.addLast(it) }

        // Toast
        val petName = swipedProfile?.pet?.name ?: "pupila"
        when (direction) {
            Direction.Right -> Toast.makeText(
                context, getString(R.string.toast_liked, petName), Toast.LENGTH_SHORT
            ).show()
            Direction.Left  -> Toast.makeText(
                context, getString(R.string.toast_noped, petName), Toast.LENGTH_SHORT
            ).show()
            else -> {}
        }

        adapter.removeTop()
        currentIndex++
        updateCounter()

        if (adapter.itemCount == 0) showEmptyState()

        // ════════════════════════════════════════════════════════════════
        //  MATCH Z PROFILEM 3 (Tomasz + Filemon)
        //  Zmień "profile_3" na dowolne inne id żeby matchować inny profil
        // ════════════════════════════════════════════════════════════════
        if (direction == Direction.Right && swipedProfile?.id == "profile_3") {
            val bundle = Bundle().apply { putString("profileId", swipedProfile.id) }
            findNavController().navigate(R.id.action_discover_to_match, bundle)
        }
    }

    override fun onCardRewound() {
        updateCounter()
    }

    override fun onCardCanceled() {
        val topView = binding.cardStackView.layoutManager
            ?.findViewByPosition(currentIndex) ?: return
        topView.findViewById<View>(R.id.tvStampLike)?.alpha = 0f
        topView.findViewById<View>(R.id.tvStampNope)?.alpha = 0f
    }

	override fun onCardAppeared(view: View, position: Int) {
    currentIndex = position
    currentProfile = adapter.getProfiles().firstOrNull()
    updateCounter()
}

    override fun onCardDisappeared(view: View, position: Int) {}

    // ════════════════════════════════════════════════════════════════════
    //  HELPERS
    // ════════════════════════════════════════════════════════════════════

    private fun updateCounter() {
        val total   = MockData.profiles.size
        val current = minOf(currentIndex + 1, total)
        binding.tvCounter.text = if (adapter.itemCount > 0) "$current / $total" else ""
    }

    private fun showEmptyState() {
        binding.cardStackView.visibility     = View.GONE
        binding.emptyStateLayout.visibility  = View.VISIBLE
        binding.actionButtonsLayout.visibility = View.GONE
        binding.tvCounter.visibility         = View.GONE
    }

    private fun showCards() {
        binding.cardStackView.visibility     = View.VISIBLE
        binding.emptyStateLayout.visibility  = View.GONE
        binding.actionButtonsLayout.visibility = View.VISIBLE
        binding.tvCounter.visibility         = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
