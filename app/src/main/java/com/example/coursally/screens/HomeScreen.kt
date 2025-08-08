package com.example.coursally.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.coursally.components.Banner
import com.example.coursally.components.BottomBar
import com.example.coursally.components.Categories
import com.example.coursally.components.ItemList
import com.example.coursally.components.PopularCourses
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
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            item {
                SearchRow()
            }
            item {
                Banner()
            }
            item {
                Categories()
            }
            item {
                PopularCourses()
            }
            item {
                ItemList(items = popularCourses.value)
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    val viewModel: HomeViewModel = viewModel()
    HomeScreen(viewModel)
}