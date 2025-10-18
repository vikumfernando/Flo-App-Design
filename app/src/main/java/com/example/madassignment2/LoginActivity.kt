package com.example.madassignment2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val signinBtn = findViewById<Button>(R.id.signinBtn)
        val signupBtn = findViewById<Button>(R.id.signupBtn)
        val appleBtn = findViewById<ImageView>(R.id.applesign)
        val googleBtn = findViewById<ImageView>(R.id.googlesign)

        signinBtn.setOnClickListener {
            startActivity(Intent(this, PostFeedActivity::class.java))
        }

        appleBtn.setOnClickListener {
            startActivity(Intent(this, PostFeedActivity::class.java))
        }

        googleBtn.setOnClickListener {
            startActivity(Intent(this, PostFeedActivity::class.java))
        }

        signupBtn.setOnClickListener {
            // Handle sign-up button click
        }

    }
}