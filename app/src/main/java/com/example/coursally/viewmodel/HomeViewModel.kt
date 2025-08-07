package com.example.coursally.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.coursally.model.Items
import com.example.coursally.repository.Repository

class HomeViewModel: ViewModel() {
    private val repository = Repository()
    private val _popularCourses = MutableLiveData<List<Items>>()
    val popularCourses: LiveData<List<Items>> = _popularCourses

    init {
        repository.getPopularCourses { items ->
            _popularCourses.value = items
        }
    }
}