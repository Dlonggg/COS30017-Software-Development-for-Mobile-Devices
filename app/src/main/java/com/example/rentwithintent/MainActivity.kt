package com.example.rentwithintent

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.rentwithintent.model.Instrument

class MainActivity : AppCompatActivity() {

    // Ảnh bạn tự thêm: drawable/guitar.png, drawable/piano.png, drawable/drum.png
    private val instruments = arrayListOf(
        Instrument("Guitar", 50, 4.5f, "String", R.drawable.guitar),
        Instrument("Piano", 100, 5.0f, "Keyboard", R.drawable.piano),
        Instrument("Drum", 80, 4.0f, "Percussion", R.drawable.drum)
    )

    private var currentIndex = 0
    private val creditLimit = 200 // ví dụ hạn mức tín dụng

    private lateinit var nameText: TextView
    private lateinit var priceText: TextView
    private lateinit var ratingBar: RatingBar
    private lateinit var imageView: ImageView
    private lateinit var statusText: TextView
    private lateinit var nextBtn: Button
    private lateinit var borrowBtn: Button

    private val borrowLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val updated = result.data?.getParcelableExtra<Instrument>("updatedInstrument")
                val months = result.data?.getIntExtra("months", 0) ?: 0
                val insurance = result.data?.getBooleanExtra("insurance", false) ?: false

                updated?.let { u ->
                    // cập nhật danh sách (bộ nhớ tạm)
                    instruments[currentIndex] = u
                    statusText.text = "Booked: ${u.name} • ${months}m • Insurance: ${if (insurance) "Yes" else "No"}"
                    Toast.makeText(this, "${u.name} booked successfully!", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Booking cancelled", Toast.LENGTH_SHORT).show()
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        nameText   = findViewById(R.id.nameText)
        priceText  = findViewById(R.id.priceText)
        ratingBar  = findViewById(R.id.ratingBar)
        imageView  = findViewById(R.id.imageView)
        statusText = findViewById(R.id.statusText)
        nextBtn    = findViewById(R.id.nextBtn)
        borrowBtn  = findViewById(R.id.borrowBtn)

        updateUI()

        nextBtn.setOnClickListener {
            currentIndex = (currentIndex + 1) % instruments.size
            updateUI()
        }

        borrowBtn.setOnClickListener {
            val intent = Intent(this, BorrowActivity::class.java).apply {
                putExtra("instrument", instruments[currentIndex])
                putExtra("creditLimit", creditLimit) // truyền hạn mức để activity 2 kiểm tra
            }
            borrowLauncher.launch(intent)
        }
    }

    private fun updateUI() {
        val item = instruments[currentIndex]
        nameText.text = "${item.name} (${item.category})"
        priceText.text = "Price: ${item.price} credits/month"
        ratingBar.rating = item.rating
        imageView.setImageResource(item.imageRes)
        statusText.text = if (item.isRented) "Status: Already booked" else "Status: Available"
    }
}
