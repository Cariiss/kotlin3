package ru.study.planets

import ru.study.planets.todo.navigation.TodoNavigation
import android.util.Log
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.material3.windowsizeclass.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import ru.study.planets.ui.theme.AppTheme

data class Planet(val title: String, val description: String, @DrawableRes val image: Int)

private val planets = listOf(
    Planet("Меркурий", "Ближе всех к Солнцу. Его поверхность покрыта ударными кратерами.", R.drawable.mercury),
    Planet("Венера", "Плотная атмосфера удерживает тепло под сплошным слоем облаков.", R.drawable.venus),
    Planet("Земля", "Жидкая вода покрывает большую часть поверхности планеты.", R.drawable.earth),
    Planet("Марс", "Оксиды железа придают марсианской пыли красноватый оттенок.", R.drawable.mars),
    Planet("Юпитер", "Самая большая планета системы. В её атмосфере видны цветные полосы.", R.drawable.jupiter),
    Planet("Сатурн", "Широкие кольца состоят преимущественно из частиц водяного льда.", R.drawable.saturn),
    Planet("Уран", "Ось вращения сильно наклонена к плоскости орбиты.", R.drawable.uranus),
    Planet("Нептун", "Самая далёкая от Солнца планета. В атмосфере дуют мощные ветры.", R.drawable.neptune)
)

class CounterViewModel : ViewModel() {
    var count by mutableIntStateOf(0)
        private set

    fun increment() { count++ }
}

class MainActivity : ComponentActivity() {
    private companion object { const val TAG = "PlanetLifecycle" }
    private val counter: CounterViewModel by viewModels()

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            val width = calculateWindowSizeClass(this).widthSizeClass
            MaterialTheme { AtlasNavigation(counter, width) }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}

@Composable
private fun AtlasNavigation(counter: CounterViewModel, width: WindowWidthSizeClass) {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = "Home") {
        composable("Home") {
            Surface(Modifier.fillMaxSize()) {
                Column(Modifier.safeDrawingPadding().verticalScroll(rememberScrollState()).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Атлас планет", style = MaterialTheme.typography.headlineLarge)
                    Button(onClick = { nav.navigate("Todos") }) { Text("Задачи") }
                    CounterScreen(counter)
                    AdaptiveAtlas(width)
                    Button(onClick = { nav.navigate("Details") }) { Text("Подробнее") }
                    TextButton(onClick = { nav.navigate("Catalog") }) { Text("Каталог планет") }
                }
            }
        }
        composable("Details") {
            Surface(Modifier.fillMaxSize()) {
                Column(Modifier.safeDrawingPadding().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("О Солнечной системе", style = MaterialTheme.typography.headlineMedium)
                    Text("Вокруг Солнца обращаются восемь планет. Четыре внутренние планеты имеют твёрдую поверхность.")
                    Button(onClick = { nav.popBackStack() }) { Text("На главную") }
                }
            }
        }
        composable("Todos") { TodoNavigation() }
        composable("Catalog") { CatalogScreen() }
    }
}

@Composable
private fun CounterScreen(model: CounterViewModel) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Счётчик: "+model.count, style = MaterialTheme.typography.titleLarge)
        OutlinedButton(onClick = model::increment) { Text("Увеличить") }
    }
}

@Composable
private fun AdaptiveAtlas(width: WindowWidthSizeClass) {
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val choices: @Composable () -> Unit = {
        Column {
            Text("Планеты земной группы", style = MaterialTheme.typography.titleMedium)
            planets.take(4).forEachIndexed { index, planet ->
                TextButton(onClick = { selected = index }) { Text(planet.title) }
            }
        }
    }
    when (width) {
        WindowWidthSizeClass.Compact -> Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            choices()
            PlanetCard(planets[selected])
        }
        WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(Modifier.weight(1f)) { choices() }
            Box(Modifier.weight(1f)) { PlanetCard(planets[selected]) }
        }
    }
}

@Composable
private fun CatalogScreen() {
    var custom by rememberSaveable { mutableStateOf(false) }
    val listState = rememberLazyListState()
    val catalog: @Composable () -> Unit = {
        Surface(Modifier.fillMaxSize()) {
            Column(Modifier.safeDrawingPadding().padding(horizontal = 16.dp)) {
                Text("Атлас планет", Modifier.padding(top = 12.dp), style = MaterialTheme.typography.headlineLarge)
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Тема атласа", Modifier.weight(1f))
                    Switch(checked = custom, onCheckedChange = { custom = it })
                }
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(planets, key = { it.title }) { PlanetCard(it) }
                }
            }
        }
    }
    if (custom) AppTheme(darkTheme = true, content = catalog)
    else MaterialTheme(content = catalog)
}

@Composable
private fun PlanetCard(planet: Planet) {
    Card(shape = MaterialTheme.shapes.medium) {
        Row(
            Modifier.fillMaxWidth().padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(painterResource(planet.image), null, Modifier.size(84.dp).clip(MaterialTheme.shapes.small))
            Column {
                Text(planet.title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.primary)
                Text(planet.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
