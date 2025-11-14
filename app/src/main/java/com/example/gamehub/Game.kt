package com.example.gamehub

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Game(
    val name: String,
    val description: String,
    val imageResId: Int,
    val url: String
) : Parcelable