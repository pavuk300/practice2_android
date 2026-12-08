package com.example.prac2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.prac2.ui.theme.Prac2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Prac2Theme {
                LazyList()
            }
        }
    }
}

data class LazyItem(
    val title: String,
    val description: String,
    val imageRes: Int
)


val itemListInf = mutableListOf<LazyItem>(
    LazyItem("Галактика", "Это галактика", R.drawable.cosmos_1),
    LazyItem("Лес", "Это Лес", R.drawable.stadtwald),
    LazyItem("Река", "Это река", R.drawable.nature),
    LazyItem("Гора", "Это гора", R.drawable.mountain)
)

@Composable
fun LazyListItem(itm: LazyItem) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(6.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = itm.imageRes),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Column(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp)) {
                Text(
                    text = itm.title,
                    fontWeight = FontWeight.Bold
                )
                Text(text = itm.description)
            }
        }
    }
}


@Composable
fun LazyList() {
    LazyColumn { items(itemListInf) { it ->
            LazyListItem(it)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Prac2Theme {
        LazyList()
    }
}