package com.example.coursally.screens

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coursally.components.Banner
import com.example.coursally.components.BottomBar
import com.example.coursally.components.SearchRow
import com.example.coursally.viewmodel.HomeViewModel

@Composable
fun HomeScreen(viewModel: HomeViewModel) {
    val popularCourses = viewModel.popularCourses.observeAsState(emptyList())

    Scaffold(
        modifier = Modifier
            .fillMaxSize(),
        bottomBar = { BottomBar() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            SearchRow()
            Banner()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    val viewModel: HomeViewModel = viewModel()
    HomeScreen(viewModel)
}