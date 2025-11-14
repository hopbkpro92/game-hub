package com.example.gamehub

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.gamehub.databinding.ItemGameBinding

class GameAdapter(
    private val gameList: List<Game>,
    private val onGameClicked: (Game) -> Unit
) : RecyclerView.Adapter<GameAdapter.GameViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GameViewHolder {
        val binding = ItemGameBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return GameViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GameViewHolder, position: Int) {
        val game = gameList[position]
        holder.bind(game)
        holder.itemView.setOnClickListener {
            onGameClicked(game)
        }
    }

    override fun getItemCount(): Int = gameList.size

    class GameViewHolder(private val binding: ItemGameBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(game: Game) {
            binding.gameTitleTextView.text = game.name
            binding.gameDescriptionTextView.text = game.description
            Glide.with(itemView.context)
                .load(game.imageResId)
                .into(binding.gameImageView)
        }
    }
}