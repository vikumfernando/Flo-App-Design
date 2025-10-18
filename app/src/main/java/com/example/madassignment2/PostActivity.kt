package com.example.madassignment2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PostActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Handling the navigation bar clicks
        val homeBtn = findViewById<ImageView>(R.id.housebtn)
        val trophyBtn = findViewById<ImageView>(R.id.trophybtn)
        val addPostBtn = findViewById<ImageView>(R.id.addpostbtn)
        val userBtn = findViewById<ImageView>(R.id.userbtn)
        val shopBtn = findViewById<ImageView>(R.id.shopbtn)


        shopBtn.setOnClickListener {
            startActivity(Intent(this, ShopActivity::class.java))
        }

        homeBtn.setOnClickListener {
            startActivity(Intent(this, PostFeedActivity::class.java))
        }

        addPostBtn.setOnClickListener {
            startActivity(Intent(this, PostActivity::class.java))
        }

        trophyBtn.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }


        val nextBtn = findViewById<ImageView>(R.id.postBtn)
        val closeBtn = findViewById<ImageView>(R.id.crossBtn)

        nextBtn.setOnClickListener{
            startActivity(Intent(this, PostFeedActivity::class.java))
        }
        closeBtn.setOnClickListener{
            startActivity(Intent(this, PostFeedActivity::class.java))
        }


    }
}