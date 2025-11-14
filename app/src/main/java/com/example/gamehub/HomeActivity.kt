package com.example.gamehub

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.gamehub.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val games = getGameData()
        val adapter = GameAdapter(games) { selectedGame ->
            val intent = Intent(this, GameActivity::class.java).apply {
                putExtra(GameActivity.EXTRA_GAME_URL, selectedGame.url)
                putExtra(GameActivity.EXTRA_GAME_NAME, selectedGame.name)
            }
            startActivity(intent)
        }
        binding.gameRecyclerView.adapter = adapter
    }

    private fun getGameData(): List<Game> {
        return listOf(
            Game("Space Invaders", "Classic arcade shooter.", R.drawable.space_invaders, "https://www.free-space-invaders.com/"),
            Game("Pac-Man", "Navigate mazes, eat dots.", R.drawable.pac_man, "https://freepacman.org/"),
            Game("Tetris", "Fit the falling blocks.", R.drawable.tetris, "https://tetris.com/play-tetris"),
            Game("Snake", "Grow your snake longer.", R.drawable.snake, "https://playsnake.org/"),
            Game("Minesweeper", "Avoid the hidden mines.", R.drawable.minesweeper, "https://minesweeperonline.com/"),
            Game("2048", "Slide tiles to get 2048.", R.drawable.tile_2048, "https://play2048.co/")
        )
    }
}