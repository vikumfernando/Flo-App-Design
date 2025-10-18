package com.example.madassignment2

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class PostFeedActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_post_feed)

        //For the comment button
        var commentBtn = findViewById<ImageButton>(R.id.commentbtn2)

        //For the like button
        var likeBtn = findViewById<ImageButton>(R.id.likebtn2)
        var isLiked = false

        //Navigating to comment section
        commentBtn.setOnClickListener{

            val intent = Intent(this, ReactionsActivity::class.java)
            startActivity(intent)
        }

        //Changing like btn image
        likeBtn.setOnClickListener{
            if(isLiked){
                likeBtn.setImageResource(R.drawable.likebtn)
                isLiked = false
            }else{
                likeBtn.setImageResource(R.drawable.likebtn_after)
                isLiked = true
            }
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
    }
}