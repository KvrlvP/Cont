package com.example.componentescompose

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.compose.ui.tooling.preview.Preview
import com.example.componentescompose.ui.theme.ComponentesComposeTheme

@Composable
fun ExplorarContenedores() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        item { SectionTitle("Contenedores Jetpack Compose") }
        item { DemoLazyColumn() }
        item { DemoLazyRow() }
        item { DemoGrid() }
        item { DemoConstraintLayout() }
        item { DemoScaffold() }
        item { DemoSurface() }
        item { DemoChip() }
        item { DemoBackdropScaffold() }
        item { DemoFlowRow() }
        item { DemoFlowColumn() }
    }
}

// ─────────────────────────────────────────────
// 1. LAZY COLUMN
// Lista vertical que solo renderiza los ítems visibles en pantalla.
// Atributos: verticalArrangement, contentPadding, reverseLayout, state
// ─────────────────────────────────────────────
@Composable
fun DemoLazyColumn() {
    ComponentCard(title = "LazyColumn", description = "Lista vertical perezosa. Solo renderiza elementos visibles. Ideal para listas largas.") {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            contentPadding = PaddingValues(8.dp)
        ) {
            items((1..8).toList()) { index ->
                Text(
                    text = "Ítem #$index",
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primaryContainer, RoundedCornerShape(8.dp))
                        .padding(8.dp)
                )
            }
        }
    }
}


@Composable
fun DemoLazyRow() {
    ComponentCard(title = "LazyRow", description = "Lista horizontal perezosa. Útil para carruseles y colecciones horizontales.") {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(8.dp)
        ) {
            items((1..10).toList()) { index ->
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(MaterialTheme.colorScheme.secondaryContainer, RoundedCornerShape(12.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$index", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun DemoGrid() {
    ComponentCard(title = "Grid (LazyVerticalGrid)", description = "Cuadrícula vertical con columnas fijas o adaptativas.") {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            contentPadding = PaddingValues(4.dp)
        ) {
            items((1..9).toList()) { index ->
                Box(
                    modifier = Modifier
                        .aspectRatio(1f)
                        .background(MaterialTheme.colorScheme.tertiaryContainer, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$index", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun DemoConstraintLayout() {
    ComponentCard(title = "ConstraintLayout", description = "Posiciona elementos usando restricciones relativas. Similar a XML ConstraintLayout.") {
        ConstraintLayout(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
        ) {
            val (titulo, subtitulo, icono) = createRefs()

            Icon(
                imageVector = Icons.Default.Star,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.constrainAs(icono) {
                    top.linkTo(parent.top, margin = 16.dp)
                    end.linkTo(parent.end, margin = 16.dp)
                }
            )

            Text(
                text = "Título",
                fontWeight = FontWeight.Bold,
                modifier = Modifier.constrainAs(titulo) {
                    top.linkTo(parent.top, margin = 16.dp)
                    start.linkTo(parent.start, margin = 16.dp)
                }
            )

            Text(
                text = "Subtítulo con restricción",
                fontSize = 12.sp,
                modifier = Modifier.constrainAs(subtitulo) {
                    top.linkTo(titulo.bottom, margin = 8.dp)
                    start.linkTo(titulo.start)
                }
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoScaffold() {
    ComponentCard(title = "Scaffold", description = "Estructura base Material Design: TopAppBar, BottomBar, FAB y SnackbarHost integrados.") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(8.dp))
        ) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                topBar = {
                    TopAppBar(
                        title = { Text("Mi App", fontSize = 14.sp) },
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            titleContentColor = Color.White
                        )
                    )
                },
                floatingActionButton = {
                    FloatingActionButton(onClick = {}) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar")
                    }
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Contenido del Scaffold", fontSize = 12.sp)
                }
            }
        }
    }
}


@Composable
fun DemoSurface() {
    ComponentCard(title = "Surface", description = "Contenedor Material con elevación, sombra, forma y color de fondo personalizable.") {
        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                tonalElevation = 2.dp,
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("2dp", fontSize = 12.sp)
                }
            }
            Surface(
                shape = RoundedCornerShape(16.dp),
                tonalElevation = 8.dp,
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("8dp", fontSize = 12.sp)
                }
            }
            Surface(
                shape = RoundedCornerShape(24.dp),
                tonalElevation = 16.dp,
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text("16dp", fontSize = 12.sp)
                }
            }
        }
    }
}


@Composable
fun DemoChip() {
    ComponentCard(title = "Chip", description = "Elemento compacto para filtros o etiquetas. Variantes: Assist, Filter, Input, Suggestion.") {
        var selected by remember { mutableStateOf(false) }
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            AssistChip(
                onClick = {},
                label = { Text("Assist", fontSize = 12.sp) },
                leadingIcon = { Icon(Icons.Default.Info, null, Modifier.size(16.dp)) }
            )
            FilterChip(
                selected = selected,
                onClick = { selected = !selected },
                label = { Text("Filter", fontSize = 12.sp) }
            )
            SuggestionChip(
                onClick = {},
                label = { Text("Suggestion", fontSize = 12.sp) }
            )
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DemoBackdropScaffold() {
    ComponentCard(title = "BackdropScaffold", description = "Capa frontal y trasera. El backLayer se revela al bajar el frontLayer. Requiere material3 experimental.") {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp)),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Default.Layers, null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(4.dp))
                Text(
                    "BackdropScaffold",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    "Usa BackdropScaffold en pantalla completa",
                    fontSize = 10.sp,
                    color = MaterialTheme.colorScheme.outline
                )
            }
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoFlowRow() {
    ComponentCard(title = "FlowRow", description = "Fila que hace wrap automático cuando los elementos no caben. Ideal para etiquetas y chips.") {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(8.dp)
        ) {
            listOf("Kotlin", "Compose", "Android", "Material3", "UI", "ViewModel", "Coroutines", "Flow").forEach { tag ->
                Surface(
                    shape = RoundedCornerShape(50),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = tag,
                        fontSize = 11.sp,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoFlowColumn() {
    ComponentCard(title = "FlowColumn", description = "Columna con wrap automático. Cuando los elementos no caben, crea una nueva columna.") {
        FlowColumn(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            maxItemsInEachColumn = 3,
            modifier = Modifier
                .padding(8.dp)
                .height(120.dp)
        ) {
            (1..9).forEach { index ->
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .background(MaterialTheme.colorScheme.tertiaryContainer, RoundedCornerShape(6.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$index", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}


@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        fontSize = 22.sp,
        fontWeight = FontWeight.ExtraBold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Composable
fun ComponentCard(title: String, description: String, content: @Composable () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = description,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(bottom = 12.dp, top = 2.dp)
            )
            HorizontalDivider(modifier = Modifier.padding(bottom = 12.dp))
            content()
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewContenedores() {
    ComponentesComposeTheme {
        ExplorarContenedores()
    }
}