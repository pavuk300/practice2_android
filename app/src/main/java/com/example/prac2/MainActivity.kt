package com.example.prac2

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.prac2.navigation.AppNavigation
import com.example.prac2.ui.theme.AppTheme
import com.example.prac2.ui.theme.Shapes


class MainActivity : ComponentActivity() {
    override fun onStart() {
        super.onStart()
        Log.d("CheckStates", "!!onStart!!")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("CheckStates", "!!onRestart!!")
    }

    override fun onStop() {
        super.onStop()
        Log.d("CheckStates", "!!onStop!!")
    }

    override fun onPause() {
        super.onPause()
        Log.d("CheckStates", "!!onPause!!")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("CheckStates", "!!onDestroy!!")
    }

    override fun onResume() {
        super.onResume()
        Log.d("CheckStates", "!!onResume!")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("CheckStates", "!!onCreate!!")
        enableEdgeToEdge()
        setContent {
            AppTheme {
                AppNavigation()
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
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 3.dp, horizontal = 3.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        shape = Shapes.medium) {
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
            Column(modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 6.dp)) {
                Text(text = itm.title,
                    style = MaterialTheme.typography.titleLarge
                )
                Text(text = itm.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}


@Composable
fun LazyList(onNavigate : () -> Unit) {
    Column() {
        LazyColumn { items(itemListInf) { it ->
                LazyListItem(it)
            }
        }
        Box (modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.BottomCenter){
            Button(onClick = onNavigate, Modifier.padding(0.dp, 30.dp)
                .size(150.dp, 60.dp),
                ) {
                Text (text = "Простой счетчик",
                    textAlign = TextAlign.Center)
            }
        }
    }
}

class RememberCounter() : ViewModel() {

    private var viewCount: MutableState<Int> = mutableIntStateOf(0)

    fun inc() {
        viewCount.value += 1
    }

    fun getNum() : Int {
        return viewCount.value
    }

}


@Composable
fun SimpleCounter(tipViewModel: RememberCounter = viewModel(), onNavigate : () -> Unit) {
    val default: Int = tipViewModel.getNum()

    Column (modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier
            .fillMaxHeight(0.5f)
            .fillMaxWidth(),
            contentAlignment = Alignment.Center) {
                Text(text = default.toString(),
                    autoSize = TextAutoSize.StepBased(minFontSize = 8.sp,
                        maxFontSize = 300.sp))
        }
        Box(modifier = Modifier
            .fillMaxHeight(0.7f)
            .fillMaxWidth(),
            contentAlignment = Alignment.Center){
            Button(onClick = { tipViewModel.inc() }, modifier = Modifier.size(200.dp)) {
                Text (text = "tap", fontSize = 80.sp)
            }
        }
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center) {
            Button(onClick = onNavigate, modifier = Modifier.size(150.dp, 60.dp)) {
                Text(text = "Ленивый список", textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxSize())
            }
        }
    }

}


@Preview(showBackground = true)
@Composable
fun Preview() {
    AppTheme(dynamicColor = false) {
        SimpleCounter(onNavigate = {})
    }
}



@Preview(showBackground = true)
@Composable
fun Preview2() {
    AppTheme(dynamicColor = false) {
        LazyList(onNavigate = {})
    }
}