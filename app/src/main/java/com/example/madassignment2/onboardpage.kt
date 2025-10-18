package com.example.madassignment2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class onboardpage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboardpage1)

        //Onboard page 1
        val nextBtn1 = findViewById<ImageButton>(R.id.nextBtn1)
        val skipBtn1 = findViewById<Button>(R.id.skipBtn1)

        skipBtn1.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        nextBtn1.setOnClickListener {
            setContentView(R.layout.activity_onboardpage2)
            val nextBtn2 = findViewById<ImageButton>(R.id.nextBtn2)
            val skipBtn2 = findViewById<Button>(R.id.skipBtn2)

            skipBtn2.setOnClickListener {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            }

            nextBtn2.setOnClickListener {
                setContentView(R.layout.activity_onboardpage3)
                val nextBtn3 = findViewById<ImageButton>(R.id.nextBtn3)
                val skipBtn3 = findViewById<Button>(R.id.skipBtn3)

                skipBtn3.setOnClickListener {
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }

                nextBtn3.setOnClickListener {
                    val intent = Intent(this, LoginActivity::class.java)
                    startActivity(intent)
                }
            }

        }
    }
}
