package com.example.coursally.model

data class Items(
    val title: String,
    val name: String,
    val price: Double,
    val score: Double,
    val imageUrl: List<String> = emptyList(),
){
    constructor() : this("", "", 0.0, 0.0, emptyList())
}
