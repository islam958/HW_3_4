package com.example.myapplication.ui.fragment.onboard

import SharedPreference
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.OnBoardModel
import com.example.myapplication.databinding.FragmentOnBoardBinding

class OnBoardFragment : Fragment() {

    private val binding by lazy {
        FragmentOnBoardBinding.inflate(layoutInflater)
    }

    companion object {
        val sharedPref = SharedPreference()
    }

    private lateinit var adapter: OnBoardAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        checkFirstTime()
        adapter =
            OnBoardAdapter(onBoardList = load(), onSkip = { onSkip() }, onStart = { onStarting() })
        binding.vpOnBoard.adapter = adapter
    }

    private fun onSkip() {
        binding.vpOnBoard.currentItem = 3
    }

    private fun onStarting() {
        findNavController().navigate(OnBoardFragmentDirections.actionOnBoardFragmentToNoteFragment())
    }

    private fun checkFirstTime() {
        sharedPref.init(requireContext())
        if (!sharedPref.isFirstTime) {

            sharedPref.isFirstTime = false

            findNavController().navigate(
                OnBoardFragmentDirections.actionOnBoardFragmentToNoteFragment()
            )
        }
    }

    private fun load(): List<OnBoardModel> =
        listOf(
            OnBoardModel(
                title = "Удобство",
                desc = "Создавайте заметки в два клика! Записывайте мысли, идеи и важные задачи мгновенно.",
                gif = R.raw.first_anim
            ),
            OnBoardModel(
                title = "Организация",
                desc = "Организуйте заметки по папкам и тегам. Легко находите нужную информацию в любое время.",
                gif = R.raw.second_anim
            ),
            OnBoardModel(
                title = "Синхронизация",
                desc = "Синхронизация на всех устройствах. Доступ к записям в любое время и в любом месте.",
                gif = R.raw.third_anim
            )
        )
}