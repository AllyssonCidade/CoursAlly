package com.example.coursally.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import com.example.coursally.R

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursally.model.Category

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun Categpries() {
    val categories = listOf(
        Category("Negocios", R.drawable.next),
        Category("Arte", R.drawable.next),
        Category("Tecnologia", R.drawable.next),
        Category("Negocios", R.drawable.next),
    )
    val selectedCategory by remember { mutableStateOf<Category?>(null) }
    Column(
        modifier = Modifier.padding(top = 24.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Categorias",
                color = Color(0xFF521C98),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Ver tudo",
                color = Color(0xFF521C98),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

    }

}
