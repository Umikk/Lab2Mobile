package com.example.laba2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.laba2.data.ArtworkRepository

class MainActivity : AppCompatActivity() {

    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Восстанавливаем индекс после поворота экрана
        currentIndex = savedInstanceState?.getInt(KEY_INDEX) ?: 0

        val imageView: ImageView = findViewById(R.id.artImage)
        val titleView: TextView = findViewById(R.id.artTitle)
        val yearView: TextView = findViewById(R.id.artYear)
        val prevButton: Button = findViewById(R.id.buttonPrevious)
        val nextButton: Button = findViewById(R.id.buttonNext)

        val artworks = ArtworkRepository.artworks

        fun updateUI() {
            val artwork = artworks[currentIndex]

            imageView.setImageResource(artwork.imageResId)
            titleView.setText(artwork.titleResId)

            // "Год постройки: 2023"
            yearView.text = getString(
                R.string.year_format,
                getString(artwork.yearResId)
            )

            prevButton.isEnabled = currentIndex > 0
            nextButton.isEnabled = currentIndex < artworks.lastIndex
        }

        prevButton.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                updateUI()
            }
        }

        nextButton.setOnClickListener {
            if (currentIndex < artworks.lastIndex) {
                currentIndex++
                updateUI()
            }
        }

        updateUI()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, currentIndex)
    }

    companion object {
        private const val KEY_INDEX = "current_index"
    }
}


