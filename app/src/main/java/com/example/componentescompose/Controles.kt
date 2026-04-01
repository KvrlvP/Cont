package com.example.componentescompose

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.tooling.preview.Preview
import com.example.componentescompose.ui.theme.ComponentesComposeTheme


@Composable
fun ExplorarControles() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item { SectionTitle("Controles Jetpack Compose") }
        item { DemoAlertDialog() }
        item { DemoCard() }
        item { DemoCheckbox() }
        item { DemoFloatingActionButton() }
        item { DemoIcon() }
        item { DemoImage() }
        item { DemoProgressBar() }
        item { DemoRadioButton() }
        item { DemoSlider() }
        item { DemoSpacer() }
        item { DemoSwitch() }
        item { DemoTopAppBar() }
        item { DemoBottomNavigation() }
        item { DemoDialog() }
        item { DemoDivider() }
        item { DemoDropDownMenu() }
        item { DemoNavigationRail() }
        item { DemoOutlinedTextField() }
        item { DemoPager() }
        item { DemoSnackbar() }
        item { DemoTabRow() }
        item { DemoTooltip() }
    }
}


@Composable
fun DemoAlertDialog() {
    var showDialog by remember { mutableStateOf(false) }
    ComponentCard(title = "AlertDialog", description = "Diálogo modal Material3. Atributos: title, text, confirmButton, dismissButton, icon.") {
        Button(onClick = { showDialog = true }) {
            Text("Mostrar AlertDialog")
        }
        if (showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                icon = { Icon(Icons.Default.Warning, null) },
                title = { Text("¿Eliminar elemento?") },
                text = { Text("Esta acción no se puede deshacer.") },
                confirmButton = {
                    TextButton(onClick = { showDialog = false }) { Text("Confirmar") }
                },
                dismissButton = {
                    TextButton(onClick = { showDialog = false }) { Text("Cancelar") }
                }
            )
        }
    }
}


@Composable
fun DemoCard() {
    ComponentCard(title = "Card", description = "Superficie elevada para agrupar contenido relacionado. Puede ser clickeable.") {
        Card(
            onClick = {},
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(Icons.Default.Person, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(40.dp))
                Column {
                    Text("Jennifer Doe", fontWeight = FontWeight.Bold)
                    Text("Android Developer", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}


@Composable
fun DemoCheckbox() {
    ComponentCard(title = "Checkbox", description = "Casilla de verificación. Soporta estado indeterminado (tristate). Atributos: checked, enabled, colors.") {
        var checked1 by remember { mutableStateOf(false) }
        var checked2 by remember { mutableStateOf(true) }
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked1, onCheckedChange = { checked1 = it })
                Text("Opción desactivada", modifier = Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked2, onCheckedChange = { checked2 = it })
                Text("Opción activada", modifier = Modifier.padding(start = 8.dp))
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = false, onCheckedChange = {}, enabled = false)
                Text("Deshabilitado", modifier = Modifier.padding(start = 8.dp), color = MaterialTheme.colorScheme.outline)
            }
        }
    }
}


@Composable
fun DemoFloatingActionButton() {
    ComponentCard(title = "FloatingActionButton", description = "Botón de acción prominente. Variantes: Small, Regular, Large y Extended.") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            SmallFloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, "Pequeño")
            }
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, "Regular")
            }
            LargeFloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, "Grande")
            }
            ExtendedFloatingActionButton(
                onClick = {},
                icon = { Icon(Icons.Default.Edit, null) },
                text = { Text("Crear") }
            )
        }
    }
}


@Composable
fun DemoIcon() {
    ComponentCard(title = "Icon", description = "Ícono vectorial. Se colorea con tint. Usa Icons.Default, Icons.Outlined, Icons.Rounded.") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            listOf(
                Icons.Default.Home to "Home",
                Icons.Default.Favorite to "Favorito",
                Icons.Default.Search to "Buscar",
                Icons.Default.Settings to "Config",
                Icons.Default.Notifications to "Notif"
            ).forEach { (icon, desc) ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(icon, desc, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
                    Text(desc, fontSize = 9.sp)
                }
            }
        }
    }
}


@Composable
fun DemoImage() {
    ComponentCard(title = "Image", description = "Muestra imágenes. Con Coil: AsyncImage(model=url). Atributos: contentScale (Crop, Fit, FillBounds).") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Simulación de imagen con Box (en proyecto real usar painterResource o AsyncImage)
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .then(Modifier.padding(0.dp)),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier.fillMaxSize()
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(Icons.Default.Image, null, modifier = Modifier.size(32.dp))
                        Text("ContentScale", fontSize = 8.sp)
                        Text(".Crop", fontSize = 8.sp)
                    }
                }
            }
            Text(
                "Usa Image(painter = painterResource(R.drawable.foto), contentScale = ContentScale.Crop)",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


@Composable
fun DemoProgressBar() {
    ComponentCard(title = "ProgressBar", description = "Indicadores de progreso. LinearProgressIndicator y CircularProgressIndicator. Determinado e indeterminado.") {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Linear - Determinado (60%)", fontSize = 12.sp)
            LinearProgressIndicator(progress = { 0.6f }, modifier = Modifier.fillMaxWidth())
            Text("Linear - Indeterminado", fontSize = 12.sp)
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            Row(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 4.dp)
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(progress = { 0.75f })
                    Text("75%", fontSize = 11.sp)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator()
                    Text("Indefinido", fontSize = 11.sp)
                }
            }
        }
    }
}


@Composable
fun DemoRadioButton() {
    ComponentCard(title = "RadioButton", description = "Selector de opción única. Siempre se usa en grupo. Atributos: selected, onClick, enabled, colors.") {
        var selectedOption by remember { mutableStateOf("Opción A") }
        val options = listOf("Opción A", "Opción B", "Opción C")
        Column {
            options.forEach { option ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 2.dp)
                ) {
                    RadioButton(
                        selected = selectedOption == option,
                        onClick = { selectedOption = option }
                    )
                    Text(option, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    }
}


@Composable
fun DemoSlider() {
    ComponentCard(title = "Slider", description = "Control deslizante para seleccionar valores. Atributos: value, valueRange, steps, enabled.") {
        var sliderValue by remember { mutableStateOf(0.5f) }
        var rangeValues by remember { mutableStateOf(0.2f..0.8f) }
        Column {
            Text("Volumen: ${(sliderValue * 100).toInt()}%", fontSize = 12.sp)
            Slider(
                value = sliderValue,
                onValueChange = { sliderValue = it },
                valueRange = 0f..1f
            )
            Text("RangeSlider: ${(rangeValues.start * 100).toInt()}% – ${(rangeValues.endInclusive * 100).toInt()}%", fontSize = 12.sp)
            RangeSlider(
                value = rangeValues,
                onValueChange = { rangeValues = it },
                valueRange = 0f..1f
            )
        }
    }
}


@Composable
fun DemoSpacer() {
    ComponentCard(title = "Spacer", description = "Elemento invisible para agregar espacio. Más semántico que usar padding. Atributos: Modifier.width/height.") {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(color = MaterialTheme.colorScheme.primaryContainer, shape = RoundedCornerShape(4.dp)) {
                    Box(modifier = Modifier.size(40.dp), contentAlignment = Alignment.Center) { Text("A") }
                }
            }
            Spacer(Modifier.width(32.dp))
            Box(
                modifier = Modifier.size(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Surface(color = MaterialTheme.colorScheme.secondaryContainer, shape = RoundedCornerShape(4.dp)) {
                    Box(modifier = Modifier.size(40.dp), contentAlignment = Alignment.Center) { Text("B") }
                }
            }
            Text(" ← Spacer(32.dp) →", fontSize = 11.sp, color = MaterialTheme.colorScheme.outline)
        }
    }
}

@Composable
fun DemoSwitch() {
    ComponentCard(title = "Switch", description = "Interruptor on/off. Soporta thumbContent personalizado. Atributos: checked, enabled, colors.") {
        var sw1 by remember { mutableStateOf(false) }
        var sw2 by remember { mutableStateOf(true) }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Switch(checked = sw1, onCheckedChange = { sw1 = it })
                Text(if (sw1) "Activado" else "Desactivado")
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Switch(
                    checked = sw2,
                    onCheckedChange = { sw2 = it },
                    thumbContent = {
                        if (sw2) Icon(Icons.Default.Check, null, modifier = Modifier.size(14.dp))
                    }
                )
                Text("Con ícono en thumb")
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoTopAppBar() {
    ComponentCard(title = "TopAppBar", description = "Barra superior Material3. Variantes: Small, Medium, Large, CenterAligned. Soporta scroll.") {
        TopAppBar(
            title = { Text("Mi Aplicación", fontSize = 16.sp) },
            navigationIcon = {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Menu, "Menú")
                }
            },
            actions = {
                IconButton(onClick = {}) { Icon(Icons.Default.Search, "Buscar") }
                IconButton(onClick = {}) { Icon(Icons.Default.MoreVert, "Más") }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
    }
}


@Composable
fun DemoBottomNavigation() {
    ComponentCard(title = "BottomNavigation (NavigationBar)", description = "Barra inferior de navegación. Atributos: selectedContentColor, unselectedContentColor, indicator.") {
        var selectedItem by remember { mutableStateOf(0) }
        val items = listOf("Inicio" to Icons.Default.Home, "Buscar" to Icons.Default.Search, "Perfil" to Icons.Default.Person)
        NavigationBar {
            items.forEachIndexed { index, (label, icon) ->
                NavigationBarItem(
                    selected = selectedItem == index,
                    onClick = { selectedItem = index },
                    icon = { Icon(icon, label) },
                    label = { Text(label, fontSize = 11.sp) }
                )
            }
        }
    }
}


@Composable
fun DemoDialog() {
    var showDialog by remember { mutableStateOf(false) }
    ComponentCard(title = "Dialog", description = "Ventana modal completamente personalizable. Más flexible que AlertDialog. Contenido libre.") {
        OutlinedButton(onClick = { showDialog = true }) {
            Text("Abrir Dialog personalizado")
        }
        if (showDialog) {
            androidx.compose.ui.window.Dialog(onDismissRequest = { showDialog = false }) {
                Card(shape = RoundedCornerShape(20.dp)) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.CheckCircle, null, modifier = Modifier.size(48.dp), tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(16.dp))
                        Text("¡Éxito!", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text("Operación completada correctamente.", fontSize = 14.sp, modifier = Modifier.padding(vertical = 8.dp))
                        Button(onClick = { showDialog = false }) { Text("Cerrar") }
                    }
                }
            }
        }
    }
}


@Composable
fun DemoDivider() {
    ComponentCard(title = "Divider", description = "Línea separadora. HorizontalDivider y VerticalDivider. Atributos: thickness, color, modifier.") {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Elemento arriba", fontSize = 13.sp)
            HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outline)
            Text("Elemento abajo", fontSize = 13.sp)
            Row(
                modifier = Modifier.height(40.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Izquierda")
                VerticalDivider(thickness = 1.dp)
                Text("Derecha")
            }
        }
    }
}


@Composable
fun DemoDropDownMenu() {
    ComponentCard(title = "DropDownMenu", description = "Menú contextual desplegable. Atributos: expanded, onDismissRequest, offset. Ítems: DropdownMenuItem.") {
        var expanded by remember { mutableStateOf(false) }
        var selectedText by remember { mutableStateOf("Seleccionar") }
        Box {
            OutlinedButton(onClick = { expanded = true }) {
                Text(selectedText)
                Icon(Icons.Default.ArrowDropDown, null)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                listOf("Opción 1", "Opción 2", "Opción 3", "Eliminar").forEachIndexed { index, option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = { selectedText = option; expanded = false },
                        leadingIcon = {
                            Icon(
                                if (index == 3) Icons.Default.Delete else Icons.Default.List,
                                null
                            )
                        }
                    )
                    if (index == 2) HorizontalDivider()
                }
            }
        }
    }
}


@Composable
fun DemoNavigationRail() {
    ComponentCard(title = "NavigationRail", description = "Barra lateral de navegación para tablets. Atributos: header, containerColor, NavigationRailItem.") {
        var selected by remember { mutableStateOf(0) }
        Row(modifier = Modifier.height(200.dp)) {
            NavigationRail(
                header = {
                    FloatingActionButton(onClick = {}, modifier = Modifier.padding(8.dp)) {
                        Icon(Icons.Default.Add, null)
                    }
                }
            ) {
                listOf(Icons.Default.Home to "Inicio", Icons.Default.Favorite to "Favs", Icons.Default.Settings to "Config").forEachIndexed { index, (icon, label) ->
                    NavigationRailItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(icon, label) },
                        label = { Text(label, fontSize = 10.sp) }
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Contenido principal", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}


@Composable
fun DemoOutlinedTextField() {
    ComponentCard(title = "OutlinedTextField", description = "Campo de texto con borde. Atributos: label, placeholder, leadingIcon, isError, singleLine, keyboardOptions.") {
        var text1 by remember { mutableStateOf("") }
        var text2 by remember { mutableStateOf("") }
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = text1,
                onValueChange = { text1 = it },
                label = { Text("Nombre") },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = text2,
                onValueChange = { text2 = it },
                label = { Text("Email") },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                isError = text2.isNotEmpty() && !text2.contains("@"),
                supportingText = {
                    if (text2.isNotEmpty() && !text2.contains("@")) Text("Email inválido")
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}


@OptIn(androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun DemoPager() {
    ComponentCard(title = "Pager (HorizontalPager)", description = "Paginador deslizable. Atributos: state, pageSpacing, beyondBoundsPageCount. Usa PagerState.") {
        val pagerState = androidx.compose.foundation.pager.rememberPagerState(pageCount = { 4 })
        Column {
            androidx.compose.foundation.pager.HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            ) { page ->
                val colors = listOf(
                    MaterialTheme.colorScheme.primaryContainer,
                    MaterialTheme.colorScheme.secondaryContainer,
                    MaterialTheme.colorScheme.tertiaryContainer,
                    MaterialTheme.colorScheme.errorContainer
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Card(colors = CardDefaults.cardColors(containerColor = colors[page]), modifier = Modifier.fillMaxSize()) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text("Página ${page + 1}", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                        }
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                repeat(4) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .padding(4.dp)
                            .size(if (isSelected) 10.dp else 8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                            modifier = Modifier.fillMaxSize()
                        ) {}
                    }
                }
            }
        }
    }
}


@Composable
fun DemoSnackbar() {
    ComponentCard(title = "Snackbar", description = "Notificación temporal. Se usa con SnackbarHostState y LaunchedEffect. Atributos: actionLabel, duration.") {
        val snackbarHostState = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                scope.launch { snackbarHostState.showSnackbar("¡Archivo guardado!", actionLabel = "Deshacer") }
            }) {
                Text("Mostrar Snackbar")
            }
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    snackbarData = data,
                    containerColor = MaterialTheme.colorScheme.inverseSurface,
                    contentColor = MaterialTheme.colorScheme.inverseOnSurface,
                    actionColor = MaterialTheme.colorScheme.inversePrimary
                )
            }
        }
    }
}


@Composable
fun DemoTabRow() {
    ComponentCard(title = "TabRow", description = "Pestañas de navegación. Atributos: selectedTabIndex, indicator. Variante: ScrollableTabRow para muchas pestañas.") {
        var selectedTab by remember { mutableStateOf(0) }
        val tabs = listOf("Inicio", "Noticias", "Perfil")
        Column {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) },
                        icon = {
                            Icon(
                                when (index) { 0 -> Icons.Default.Home; 1 -> Icons.Default.Newspaper; else -> Icons.Default.Person },
                                null, modifier = Modifier.size(18.dp)
                            )
                        }
                    )
                }
            }
            Box(
                modifier = Modifier.fillMaxWidth().height(60.dp),
                contentAlignment = Alignment.Center
            ) {
                Text("Contenido: ${tabs[selectedTab]}", fontSize = 14.sp)
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoTooltip() {
    ComponentCard(title = "Tooltip", description = "Información emergente al mantener presionado. Atributos: TooltipState, PlainTooltip o RichTooltip.") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            TooltipBox(
                positionProvider = TooltipDefaults.rememberPlainTooltipPositionProvider(),
                tooltip = { PlainTooltip { Text("Compartir archivo") } },
                state = rememberTooltipState()
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Share, "Compartir")
                }
            }
            TooltipBox(
                positionProvider = TooltipDefaults.rememberRichTooltipPositionProvider(),
                tooltip = {
                    RichTooltip(
                        title = { Text("Eliminar") },
                        action = { TextButton(onClick = {}) { Text("Más info") } }
                    ) {
                        Text("Esta acción eliminará permanentemente el archivo seleccionado.")
                    }
                },
                state = rememberTooltipState(isPersistent = true)
            ) {
                IconButton(onClick = {}) {
                    Icon(Icons.Default.Delete, "Eliminar")
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewControles() {
    ComponentesComposeTheme {
        ExplorarControles()
    }
}