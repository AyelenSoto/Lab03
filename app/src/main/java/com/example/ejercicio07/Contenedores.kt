package com.example.ejercicio07

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.ui.Alignment
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Componentes") }) },
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {
            LazyColumnExample()
            Spacer(modifier = Modifier.height(24.dp))
            LazyRowExample()
            Spacer(modifier = Modifier.height(24.dp))
            GridExample()
            Spacer(modifier = Modifier.height(24.dp))
            ScaffoldExample()
            Spacer(modifier = Modifier.height(24.dp))
            SurfaceExample()
            Spacer(modifier = Modifier.height(24.dp))
            ChipExample()
            Spacer(modifier = Modifier.height(24.dp))
            FlowRowExample()
            Spacer(modifier = Modifier.height(24.dp))
            FlowColumnExample()
            Spacer(modifier = Modifier.height(24.dp))
            AlertDialogExample()
            Spacer(modifier = Modifier.height(24.dp))
            CardExample()
            Spacer(modifier = Modifier.height(24.dp))
            CheckboxExample()
            Spacer(modifier = Modifier.height(24.dp))
            FloatingActionButtonExample()
            Spacer(modifier = Modifier.height(24.dp))
            IconExample()
            Spacer(modifier = Modifier.height(24.dp))
            ImageExample()
            Spacer(modifier = Modifier.height(24.dp))
            ProgressBarExample()
            Spacer(modifier = Modifier.height(24.dp))
            RadioButtonExample()
            Spacer(modifier = Modifier.height(24.dp))
            SliderExample()
            Spacer(modifier = Modifier.height(24.dp))
            SpacerExample()
            Spacer(modifier = Modifier.height(24.dp))
            SwitchExample()
            Spacer(modifier = Modifier.height(24.dp))
            TopAppBarExample()
            Spacer(modifier = Modifier.height(24.dp))
            BottomNavigationExample()
            Spacer(modifier = Modifier.height(24.dp))
            DialogExample()
            Spacer(modifier = Modifier.height(24.dp))
            DividerExample()
            Spacer(modifier = Modifier.height(24.dp))
            DropDownMenuExample()
            Spacer(modifier = Modifier.height(24.dp))
            LazyVerticalGridExample()
            Spacer(modifier = Modifier.height(24.dp))
            NavigationRailExample()
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedTextFieldExample()
            Spacer(modifier = Modifier.height(24.dp))
            PagerExample()
            Spacer(modifier = Modifier.height(24.dp))
            SnackbarExample()
            Spacer(modifier = Modifier.height(24.dp))
            TabRowExample()
            Spacer(modifier = Modifier.height(24.dp))
            TooltipExample()

        }
    }
}

// ── CONTENEDORES ──────────────────────────────────────────

@Composable
fun LazyColumnExample(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("LazyColumn Example", style = MaterialTheme.typography.headlineSmall)
        repeat(3) { index ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("LazyColumn Item $index", style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer)
                }
            }
        }
    }
}

@Composable
fun LazyRowExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("LazyRow Example", style = MaterialTheme.typography.headlineSmall)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            repeat(2) { index ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
                ) {
                    Box(modifier = Modifier.padding(24.dp), contentAlignment = Alignment.Center) {
                        Text("LazyRow Item $index", style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer)
                    }
                }
            }
        }
    }
}

@Composable
fun GridExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Grid Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier.fillMaxWidth().height(180.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(6) { index ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                ) {
                    Box(modifier = Modifier.fillMaxWidth().padding(16.dp),
                        contentAlignment = Alignment.Center) {
                        Text("$index", style = MaterialTheme.typography.titleMedium)
                    }
                }
            }
        }
    }
}

@Composable
fun SurfaceExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Surface Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.tertiaryContainer,
            tonalElevation = 8.dp
        ) {
            Box(modifier = Modifier.padding(24.dp), contentAlignment = Alignment.Center) {
                Text("Soy un Surface", style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onTertiaryContainer)
            }
        }
    }
}

@Composable
fun ScaffoldExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Scaffold Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(
            modifier = Modifier.fillMaxWidth().height(120.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            Box(contentAlignment = Alignment.Center) {
                Text("Scaffold estructura la pantalla\n(TopBar + Content + FAB)",
                    style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChipExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Chip Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Kotlin", "Compose", "Android").forEach { label ->
                AssistChip(onClick = {}, label = { Text(label) })
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowRowExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("FlowRow Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Chip 1","Chip 2","Chip 3","Chip 4","Chip 5","Chip 6").forEach {
                SuggestionChip(onClick = {}, label = { Text(it) })
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlowColumnExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("FlowColumn Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        FlowColumn(verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.height(120.dp)) {
            listOf("Item A","Item B","Item C","Item D","Item E").forEach {
                SuggestionChip(onClick = {}, label = { Text(it) })
            }
        }
    }
}
// ── CONTROLES 1 ───────────────────────────────────────────

@Composable
fun AlertDialogExample(modifier: Modifier = Modifier) {
    var show by remember { mutableStateOf(false) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("AlertDialog Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { show = true }) { Text("Abrir Dialog") }
        if (show) {
            AlertDialog(
                onDismissRequest = { show = false },
                title = { Text("¿Confirmar?") },
                text = { Text("Esta acción no se puede deshacer.") },
                confirmButton = { TextButton(onClick = { show = false }) { Text("Aceptar") } },
                dismissButton = { TextButton(onClick = { show = false }) { Text("Cancelar") } }
            )
        }
    }
}

@Composable
fun CardExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Card Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Título de la Card", style = MaterialTheme.typography.titleMedium)
                Text("Contenido de la card con descripción.", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
fun CheckboxExample(modifier: Modifier = Modifier) {
    var checked by remember { mutableStateOf(false) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Checkbox Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it })
            Text(if (checked) "Marcado ✅" else "Sin marcar")
        }
    }
}

@Composable
fun FloatingActionButtonExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("FloatingActionButton Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        FloatingActionButton(onClick = {}) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }
    }
}

@Composable
fun IconExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Icon Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Icon(Icons.Default.Home, contentDescription = "Home", tint = MaterialTheme.colorScheme.primary)
            Icon(Icons.Default.Favorite, contentDescription = "Fav", tint = Color.Red)
            Icon(Icons.Default.Settings, contentDescription = "Settings")
        }
    }
}

@Composable
fun ImageExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Image Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Image(
            painter = painterResource(id = R.drawable.toro),
            contentDescription = "Toro",
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(16.dp)),
            contentScale = ContentScale.Crop
        )
    }
}

@Composable
fun ProgressBarExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("ProgressBar Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(modifier = Modifier.fillMaxWidth(), progress = { 0.7f })
        Spacer(modifier = Modifier.height(12.dp))
        CircularProgressIndicator()
    }
}

@Composable
fun RadioButtonExample(modifier: Modifier = Modifier) {
    var selected by remember { mutableStateOf("Opción A") }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("RadioButton Example", style = MaterialTheme.typography.headlineSmall)
        listOf("Opción A", "Opción B", "Opción C").forEach { option ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = selected == option, onClick = { selected = option })
                Text(option)
            }
        }
    }
}

@Composable
fun SliderExample(modifier: Modifier = Modifier) {
    var value by remember { mutableStateOf(0.5f) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Slider Example", style = MaterialTheme.typography.headlineSmall)
        Slider(value = value, onValueChange = { value = it }, modifier = Modifier.fillMaxWidth())
        Text("Valor: ${"%.2f".format(value)}", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun SpacerExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Spacer Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth().height(20.dp), shape = RoundedCornerShape(4.dp)) {}
        Spacer(modifier = Modifier.height(32.dp))
        Surface(color = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.fillMaxWidth().height(20.dp), shape = RoundedCornerShape(4.dp)) {}
        Text("↑ Spacer de 32.dp entre las barras", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun SwitchExample(modifier: Modifier = Modifier) {
    var checked by remember { mutableStateOf(false) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Switch Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Switch(checked = checked, onCheckedChange = { checked = it })
            Text(if (checked) "Activado" else "Desactivado")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("TopAppBar Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(shape = RoundedCornerShape(12.dp), tonalElevation = 4.dp) {
            TopAppBar(
                title = { Text("Mi App") },
                navigationIcon = { IconButton(onClick = {}) {
                    Icon(Icons.Default.Menu, contentDescription = null) } },
                actions = { IconButton(onClick = {}) {
                    Icon(Icons.Default.Search, contentDescription = null) } }
            )
        }
    }
}
// ── CONTROLES 2 ───────────────────────────────────────────

@Composable
fun BottomNavigationExample(modifier: Modifier = Modifier) {
    var selected by remember { mutableStateOf(0) }
    val items = listOf("Home" to Icons.Default.Home, "Fav" to Icons.Default.Favorite,
        "Config" to Icons.Default.Settings)
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("BottomNavigation Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(shape = RoundedCornerShape(16.dp), tonalElevation = 4.dp) {
            NavigationBar {
                items.forEachIndexed { index, (label, icon) ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(icon, contentDescription = label) },
                        label = { Text(label) }
                    )
                }
            }
        }
    }
}

@Composable
fun DialogExample(modifier: Modifier = Modifier) {
    var show by remember { mutableStateOf(false) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Dialog Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { show = true }) { Text("Abrir Dialog simple") }
        if (show) {
            Dialog(onDismissRequest = { show = false }) {
                Surface(shape = RoundedCornerShape(16.dp), tonalElevation = 8.dp) {
                    Column(modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Dialog", style = MaterialTheme.typography.titleLarge)
                        Text("Soy un Dialog básico de Compose.")
                        Button(onClick = { show = false }, modifier = Modifier.align(Alignment.End)) {
                            Text("Cerrar") }
                    }
                }
            }
        }
    }
}

@Composable
fun DividerExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Divider Example", style = MaterialTheme.typography.headlineSmall)
        Text("Elemento arriba", style = MaterialTheme.typography.bodyMedium)
        HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outlineVariant)
        Text("Elemento abajo", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
fun DropDownMenuExample(modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Seleccionar") }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("DropDownMenu Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Box {
            Button(onClick = { expanded = true }) { Text(selected) }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                listOf("Opción 1", "Opción 2", "Opción 3").forEach { option ->
                    DropdownMenuItem(text = { Text(option) }, onClick = {
                        selected = option; expanded = false })
                }
            }
        }
    }
}

@Composable
fun LazyVerticalGridExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("LazyVerticalGrid Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        LazyVerticalGrid(columns = GridCells.Fixed(4),
            modifier = Modifier.fillMaxWidth().height(100.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(8) { i ->
                Surface(shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer) {
                    Box(modifier = Modifier.padding(12.dp), contentAlignment = Alignment.Center) {
                        Text("$i", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@Composable
fun NavigationRailExample(modifier: Modifier = Modifier) {
    var selected by remember { mutableStateOf(0) }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("NavigationRail Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Surface(shape = RoundedCornerShape(16.dp), tonalElevation = 4.dp) {
            NavigationRail {
                listOf("Home" to Icons.Default.Home, "Fav" to Icons.Default.Favorite,
                    "Config" to Icons.Default.Settings).forEachIndexed { index, (label, icon) ->
                    NavigationRailItem(selected = selected == index, onClick = { selected = index },
                        icon = { Icon(icon, contentDescription = label) }, label = { Text(label) })
                }
            }
        }
    }
}

@Composable
fun OutlinedTextFieldExample(modifier: Modifier = Modifier) {
    var text by remember { mutableStateOf("") }
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("OutlinedTextField Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = text, onValueChange = { text = it },
            label = { Text("Escribe algo") }, modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp))
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PagerExample(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Pager Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxWidth().height(100.dp)) { page ->
            Card(modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text("Página $page", style = MaterialTheme.typography.titleMedium)
                }
            }
        }
    }
}

@Composable
fun SnackbarExample(modifier: Modifier = Modifier) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Snackbar Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { scope.launch { snackbarHostState.showSnackbar("¡Hola desde Snackbar!") } }) {
            Text("Mostrar Snackbar")
        }
        SnackbarHost(hostState = snackbarHostState)
    }
}

@Composable
fun TabRowExample(modifier: Modifier = Modifier) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Tab 1", "Tab 2", "Tab 3")
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("TabRow Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(selected = selectedTab == index, onClick = { selectedTab = index },
                    text = { Text(title) })
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
            Text("Contenido de ${tabs[selectedTab]}")
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TooltipExample(modifier: Modifier = Modifier) {
    Column(modifier = modifier.padding(horizontal = 16.dp)) {
        Text("Tooltip Example", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        TooltipBox(
            positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
            tooltip = { PlainTooltip { Text("Soy un Tooltip") } },
            state = rememberTooltipState()
        ) {
            IconButton(onClick = {}) {
                Icon(Icons.Default.Info, contentDescription = "Info")
            }
        }
    }
}

