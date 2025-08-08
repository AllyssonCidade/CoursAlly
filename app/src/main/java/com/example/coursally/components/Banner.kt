package com.example.coursally.components

import com.example.coursally.R

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout

@Composable
fun Banner() {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 24.dp, start = 16.dp, end = 16.dp)
            .height(220.dp)
    ) {
        val (img, text, promoTex, button) = createRefs()

        Image(
            painter = painterResource(id = R.drawable.bg_spash),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .constrainAs(img) {
                    linkTo(parent.top, parent.bottom)
                    linkTo(parent.start, parent.end)
                },
            contentScale = ContentScale.Crop
        )
        Text(
            text = "Cursos profissionalizantes",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .padding(start = 16.dp, end = 36.dp, top = 12.dp)
                .constrainAs(text) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                }
        )
        Text(
            text = "Descontos exclusivos para Brasileiros",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier
                .padding(start = 16.dp, end = 8.dp)
                .constrainAs(promoTex) {
                    top.linkTo(text.bottom)
                    start.linkTo(parent.start)
                }
        )
        var isClicked by remember { mutableStateOf(false) }

        Text(
            text = "Ver Agora ➡",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (isClicked) Color.White else Color(0xFF400075),
            modifier = Modifier
                .padding(start = 24.dp, end = 16.dp, bottom = 16.dp)
                .constrainAs(button) {
//                    top.linkTo(promoTex.bottom)
                    bottom.linkTo(parent.bottom)
                }
                .background(
                    color = if (isClicked) Color(0xFF400075) else Color.White,
                    shape = RoundedCornerShape(12.dp)
                )
                .clickable { isClicked = !isClicked }
                .padding(8.dp)
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 250)
@Composable
fun BannerPreview() {
    Banner()
}