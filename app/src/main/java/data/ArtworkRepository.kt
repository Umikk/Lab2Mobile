package com.example.laba2.data

import com.example.laba2.R
import com.example.laba2.model.Artwork

object ArtworkRepository {

    val artworks = listOf(
        Artwork(
            imageResId = R.drawable.art_1,
            titleResId = R.string.art1_title,
            yearResId = R.string.art1_year
        ),
        Artwork(
            imageResId = R.drawable.art_2,
            titleResId = R.string.art2_title,
            yearResId = R.string.art2_year
        ),
        Artwork(
            imageResId = R.drawable.art_3,
            titleResId = R.string.art3_title,
            yearResId = R.string.art3_year
        )
    )
}


