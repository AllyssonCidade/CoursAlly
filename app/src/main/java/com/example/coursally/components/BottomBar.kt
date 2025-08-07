package com.example.coursally.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import com.example.coursally.R;

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.coursally.model.BottomMenuItem



@Composable
fun BottomBar() {
    val bottomMenuItems = listOf(
        BottomMenuItem("Explorar", painterResource(id = R.drawable.explorer)),
        BottomMenuItem("Lista", painterResource(id = R.drawable.hearth)),
        BottomMenuItem("Meus Cursos", painterResource(id = R.drawable.next)),
        BottomMenuItem("Biblioteca", painterResource(id = R.drawable.person_2)),
    )
    val selectedItem = remember { mutableStateOf("Explorar") }

    NavigationBar(
        tonalElevation = 0.dp,
        modifier = Modifier.height(120.dp)
    ) {
        bottomMenuItems.forEach { item ->
            NavigationBarItem(
                selected = selectedItem.value == item.label,
                onClick = { selectedItem.value = item.label },
                icon = {
                    Icon(
                        painter = item.icon,
                        contentDescription = item.label,
                        modifier = Modifier
                            .size(30.dp)
                    )
                },
                label = {
                    Text(
                        text = item.label,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 150)
@Composable
fun BottomBarPreview() {
    BottomBar()
}