package com.example.myapplication.ui.fragment.onboard

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.model.OnBoardModel
import com.example.myapplication.databinding.ItemOnBoardBinding


class OnBoardAdapter(
    private val onBoardList: List<OnBoardModel>,
    val onStart: () -> Unit,
    val onSkip: () -> Unit
) : RecyclerView.Adapter<OnBoardAdapter.OnBoardViewHolder>() {



    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnBoardViewHolder {
        val binding = ItemOnBoardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return OnBoardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OnBoardViewHolder, position: Int) {
        holder.bind(onBoardList[position])
    }

    override fun getItemCount(): Int = onBoardList.size

    inner class OnBoardViewHolder(
        private val binding: ItemOnBoardBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(onBoardModel: OnBoardModel) = with(binding) {
            lottieAnimationView.setAnimation(onBoardModel.gif)

            // Тексты
            tvDescriptionTitle.text = onBoardModel.title
            tvDescription.text = onBoardModel.desc


            if (adapterPosition == onBoardList.size - 1) {
                btnStart.visibility = View.VISIBLE
                tvSkip.visibility = View.GONE
                btnStart.setOnClickListener { onStart() }
            } else {
                btnStart.visibility = View.GONE
                tvSkip.visibility = View.VISIBLE
                tvSkip.setOnClickListener { onSkip() }
            }
        }
    }
}
