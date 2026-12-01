package com.example.reviewsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.reviewsapp.ui.theme.ReviewsAppTheme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.reviewsapp.ui.navigation.ReviewNavHost


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ReviewsAppTheme  {
                ReviewNavHost()
            }
        }
    }
}




