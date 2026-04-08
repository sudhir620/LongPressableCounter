package com.example.longpressablecounter

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private var counter: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupOnClickListener()
    }
    private fun setupOnClickListener() {
        val increaseBtn = findViewById<LongPressableButton>(R.id.increaseCounter)
        val decreaseBtn = findViewById<LongPressableButton>(R.id.decreaseCounter)

        increaseBtn.setOnClickListener { updateCounter(true) }
        decreaseBtn.setOnClickListener { updateCounter(false) }

        increaseBtn.setInvokeAction { updateCounter(true) }
        decreaseBtn.setInvokeAction { updateCounter(false) }
    }

    private fun updateCounter(isIncrease: Boolean) {
        if (!isIncrease && counter == 0) return
        counter = if (isIncrease) counter + 1 else counter - 1

        findViewById<TextView>(R.id.counterTextView).text = counter.toString()
    }
}

