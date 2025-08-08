package com.example.coursally.components

import androidx.compose.foundation.Image
import com.example.coursally.R
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import coil.compose.rememberAsyncImagePainter
import com.example.coursally.model.Items

@Composable
fun ItemList(items: List<Items>) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items) { item ->
            ItemCard(item = item)
        }
    }
}
@Composable
fun ItemCard(item: Items) {
    ConstraintLayout(
        modifier = Modifier
            .height(250.dp)
            .width(250.dp)
            .shadow(3.dp, shape = RoundedCornerShape(10.dp))
            .clickable { println("Clicado: ${item.title}") }
    ) {
        val (topImg, title, ownerIcon, price, score, scoreIcon, name) = createRefs()

        val painter = rememberAsyncImagePainter(model = item.imageUrl.firstOrNull() ?: "")

        Image(
            painter = painter,
            contentDescription = null,
            modifier = Modifier
                .height(150.dp)
                .fillMaxWidth()
                .constrainAs(topImg) {
                    top.linkTo(parent.top)
                },
            contentScale = ContentScale.Crop,
        )
        Text(
            text = item.title,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            color = Color.Black,
            modifier = Modifier
                .background(Color(android.graphics.Color.parseColor("#0e0e0e0e")))
                .fillMaxWidth()
                .padding(6.dp)
                .constrainAs(title) {
                    bottom.linkTo(topImg.bottom)
                }
        )
        Image(
            painter = painterResource(id = R.drawable.outline_account_circle_24),
            contentDescription = null,
            modifier = Modifier
                .size(34.dp)
                .constrainAs(ownerIcon) {
                    top.linkTo(topImg.bottom)
                    start.linkTo(parent.start)
                }
                .padding(start = 16.dp, top = 16.dp)
        )
        Text(
            text = "R$ ${item.name}",
            color = Color.DarkGray,
            modifier = Modifier
                .constrainAs(name) {
                    top.linkTo(ownerIcon.top)
                    bottom.linkTo(ownerIcon.bottom)
                    start.linkTo(ownerIcon.end)
                }
                .padding(start = 8.dp, top = 16.dp)
        )
        Text(
            text = "R$ ${item.price}",
            fontWeight = FontWeight.Bold,
            color = Color.DarkGray,
            modifier = Modifier
                .constrainAs(price) {
                    top.linkTo(ownerIcon.bottom)
                    start.linkTo(ownerIcon.start)
                }
                .padding(start = 16.dp, top = 16.dp)
        )
        Text(
            text = item.score.toString(),
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .constrainAs(score) {
                    end.linkTo(parent.end)
                    top.linkTo(price.top)
                }
                .padding(top = 16.dp, end = 16.dp)
        )
        Image(
            painter = painterResource(id = R.drawable.outline_add_2_24),
            contentDescription = null,
            modifier = Modifier
                .constrainAs(scoreIcon){
                    end.linkTo(score.start)
                    top.linkTo(score.top)
                }
                .padding(end = 8.dp, top = 16.dp)
        )
    }
}