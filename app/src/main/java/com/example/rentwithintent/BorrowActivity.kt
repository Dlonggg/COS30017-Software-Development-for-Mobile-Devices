package com.example.rentwithintent

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.rentwithintent.model.Instrument

class BorrowActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_borrow)

        val instrument = intent.getParcelableExtra<Instrument>("instrument")
        val creditLimit = intent.getIntExtra("creditLimit", 200)

        val nameView     = findViewById<TextView>(R.id.nameBorrow)
        val imageView    = findViewById<ImageView>(R.id.imageBorrow)
        val monthsInput  = findViewById<EditText>(R.id.durationInput)
        val insuranceSw  = findViewById<Switch>(R.id.insuranceSwitch)
        val saveBtn      = findViewById<Button>(R.id.saveBtn)
        val cancelBtn    = findViewById<Button>(R.id.cancelBtn)
        val priceHint    = findViewById<TextView>(R.id.priceHint)

        instrument?.let {
            nameView.text = it.name
            imageView.setImageResource(it.imageRes)
            priceHint.text = "Price: ${it.price}/month • Credit limit: $creditLimit"
        }

        saveBtn.setOnClickListener {
            val monthsStr = monthsInput.text.toString().trim()
            if (monthsStr.isEmpty()) {
                monthsInput.error = "Required"
                return@setOnClickListener
            }
            val months = monthsStr.toIntOrNull() ?: 0
            if (months <= 0 || months > 12) {
                monthsInput.error = "Enter months 1..12"
                return@setOnClickListener
            }

            val insurance = insuranceSw.isChecked
            val insuranceCostPerMonth = 10
            val total = months * (instrument?.price ?: 0) + (if (insurance) months * insuranceCostPerMonth else 0)

            if (total > creditLimit) {
                Toast.makeText(this, "Total $total exceeds credit $creditLimit", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // đánh dấu đã book (chỉ trong bộ nhớ)
            val updated = instrument?.copy(isRented = true)

            val result = Intent().apply {
                putExtra("updatedInstrument", updated)
                putExtra("months", months)
                putExtra("insurance", insurance)
            }
            setResult(Activity.RESULT_OK, result)
            finish()
        }

        cancelBtn.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }
}
