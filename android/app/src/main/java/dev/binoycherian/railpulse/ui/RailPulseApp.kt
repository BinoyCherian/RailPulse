package dev.binoycherian.railpulse.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import dev.binoycherian.railpulse.data.model.NetworkType
import dev.binoycherian.railpulse.data.model.TransitLine
import dev.binoycherian.railpulse.data.sample.SampleNetwork

private enum class LineFilter { ALL, RER, METRO }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RailPulseApp() {
    var filter by remember { mutableStateOf(LineFilter.ALL) }
    val lines = remember(filter) {
        when (filter) {
            LineFilter.ALL -> SampleNetwork.lines
            LineFilter.RER -> SampleNetwork.lines.filter { it.network == NetworkType.RER }
            LineFilter.METRO -> SampleNetwork.lines.filter { it.network == NetworkType.METRO }
        }
    }
    Scaffold(topBar = {
        TopAppBar(title = {
            Column {
                Text("RailPulse", fontWeight = FontWeight.Bold)
                Text("Île-de-France · Network preview", style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        })
    }) { padding ->
        Column(
            Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)
                .padding(padding).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                shape = RoundedCornerShape(16.dp)) {
                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("Network preview", fontWeight = FontWeight.SemiBold)
                    Text("Placeholder line summaries only. Live trains and exact route geometry are not connected yet.",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
            Row(Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip("All", filter == LineFilter.ALL) { filter = LineFilter.ALL }
                FilterChip("RER", filter == LineFilter.RER) { filter = LineFilter.RER }
                FilterChip("Métro", filter == LineFilter.METRO) { filter = LineFilter.METRO }
            }
            Text(if (filter == LineFilter.ALL) "RER & Métro" else if (filter == LineFilter.RER) "RER" else "Métro",
                style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
            Text("Choose a line to explore the network.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            lines.forEach { LineCard(it) }
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun FilterChip(label: String, selected: Boolean, onClick: () -> Unit) {
    AssistChip(onClick = onClick, label = { Text(label) },
        colors = AssistChipDefaults.assistChipColors(
            containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface,
            labelColor = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface))
}

@Composable
private fun LineCard(line: TransitLine) {
    val lineColor = Color(line.colorHex)
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(Modifier.size(38.dp), shape = CircleShape, color = lineColor) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(line.name, color = if (line.id == "1" || line.id == "C") Color.Black else Color.White,
                            fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleSmall)
                    }
                }
                Spacer(Modifier.width(12.dp))
                Column(Modifier.weight(1f)) {
                    Text(if (line.network == NetworkType.RER) "RER " + line.name else "Métro " + line.name,
                        fontWeight = FontWeight.SemiBold)
                    Text(line.intermediateStops.toString() + " intermediate stops · route data pending",
                        style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Text(line.startLabel, Modifier.weight(1f), style = MaterialTheme.typography.labelSmall)
                repeat(5) { index ->
                    Surface(Modifier.padding(horizontal = 3.dp).size(if (index == 0 || index == 4) 10.dp else 7.dp),
                        shape = CircleShape, color = lineColor) {}
                }
                Text(line.endLabel, Modifier.weight(1f), style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}
