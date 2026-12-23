package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun BarAnalyticsChart(
    values: List<Float>,
    labels: List<String>,
    unitPrefix: String = "",
    unitSuffix: String = "",
    barColor: Color = RoyalAmethyst,
    accentColor: Color = RadiantGold,
    modifier: Modifier = Modifier
) {
    val maxVal = (values.maxOrNull() ?: 1f).coerceAtLeast(1f)
    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
        ) {
            val count = values.size.coerceAtLeast(1)
            val gap = size.width / (count * 2.6f)
            val barWidth = (size.width - gap * (count + 1)) / count
            // Grid lines
            for (i in 0..3) {
                val y = size.height * (i / 3f)
                drawLine(
                    color = OutlineSubtle,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.5f
                )
            }
            values.forEachIndexed { index, value ->
                val ratio = value / maxVal
                val barHeight = (size.height - 16.dp.toPx()) * ratio
                val x = gap + index * (barWidth + gap)
                val y = size.height - barHeight
                val isLast = index == values.lastIndex
                drawRoundRect(
                    brush = if (isLast) {
                        Brush.verticalGradient(listOf(accentColor, AntiqueGold))
                    } else {
                        Brush.verticalGradient(listOf(VibrantOrchid, barColor))
                    },
                    topLeft = Offset(x, y),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(10f, 10f)
                )
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            labels.forEachIndexed { i, label ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$unitPrefix${if (values[i] % 1f == 0f) values[i].toInt() else values[i]}$unitSuffix",
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 9.sp,
                        color = if (i == labels.lastIndex) BronzeGold else TextSecondary,
                        fontWeight = if (i == labels.lastIndex) FontWeight.Bold else FontWeight.Normal
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextTertiary
                    )
                }
            }
        }
    }
}

@Composable
fun LineAreaChart(
    values: List<Float>,
    labels: List<String>,
    lineColor: Color = RoyalAmethyst,
    fillColor: Color = VibrantOrchid,
    modifier: Modifier = Modifier
) {
    val maxVal = (values.maxOrNull() ?: 1f) * 1.12f
    val minVal = (values.minOrNull() ?: 0f) * 0.85f
    val range = (maxVal - minVal).coerceAtLeast(1f)
    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        ) {
            if (values.size < 2) return@Canvas
            val stepX = size.width / (values.size - 1)
            for (i in 0..3) {
                val y = size.height * (i / 3f)
                drawLine(OutlineSubtle, Offset(0f, y), Offset(size.width, y), 1.5f)
            }
            val linePath = Path()
            val fillPath = Path()
            values.forEachIndexed { i, v ->
                val x = i * stepX
                val y = size.height - ((v - minVal) / range) * (size.height - 20f) - 10f
                if (i == 0) {
                    linePath.moveTo(x, y)
                    fillPath.moveTo(x, size.height)
                    fillPath.lineTo(x, y)
                } else {
                    linePath.lineTo(x, y)
                    fillPath.lineTo(x, y)
                }
            }
            fillPath.lineTo(size.width, size.height)
            fillPath.close()
            drawPath(
                path = fillPath,
                brush = Brush.verticalGradient(listOf(fillColor.copy(alpha = 0.28f), Color.Transparent))
            )
            drawPath(
                path = linePath,
                color = lineColor,
                style = Stroke(width = 6f, cap = StrokeCap.Round)
            )
            values.forEachIndexed { i, v ->
                val x = i * stepX
                val y = size.height - ((v - minVal) / range) * (size.height - 20f) - 10f
                drawCircle(Color.White, radius = 9f, center = Offset(x, y))
                drawCircle(if (i == values.lastIndex) AntiqueGold else lineColor, radius = 6f, center = Offset(x, y))
            }
        }
        Spacer(Modifier.height(6.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            labels.forEach {
                Text(it, style = MaterialTheme.typography.labelSmall, color = TextTertiary)
            }
        }
    }
}

@Composable
fun NorthIndianKundliChart(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .background(Color(0xFFFAF5E8), RoundedCornerShape(16.dp))
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val stroke = Stroke(width = 4f)
            val borderCol = BronzeGold
            // Outer square
            drawRect(color = borderCol, size = Size(w, h), style = stroke)
            // Diagonals
            drawLine(borderCol, Offset(0f, 0f), Offset(w, h), 3.5f)
            drawLine(borderCol, Offset(w, 0f), Offset(0f, h), 3.5f)
            // Inner diamond
            val diamond = Path().apply {
                moveTo(w / 2f, 0f)
                lineTo(w, h / 2f)
                lineTo(w / 2f, h)
                lineTo(0f, h / 2f)
                close()
            }
            drawPath(diamond, color = RoyalAmethyst.copy(alpha = 0.08f))
            drawPath(diamond, color = borderCol, style = stroke)
        }
        // Planet labels in North-Indian houses
        val placements = listOf(
            Triple("H1 • 5\nSu Me", Alignment.TopCenter, Modifier.padding(top = 34.dp)),
            Triple("H2 • 6\nMa", Alignment.TopStart, Modifier.padding(start = 52.dp, top = 16.dp)),
            Triple("H12 • 4\nVe", Alignment.TopEnd, Modifier.padding(end = 52.dp, top = 16.dp)),
            Triple("H4 • 8\nJu", Alignment.CenterStart, Modifier.padding(start = 34.dp)),
            Triple("H10 • 2\nKe", Alignment.CenterEnd, Modifier.padding(end = 34.dp)),
            Triple("H7 • 11\nMo", Alignment.BottomCenter, Modifier.padding(bottom = 34.dp)),
            Triple("H8 • 12\nSa", Alignment.BottomEnd, Modifier.padding(end = 50.dp, bottom = 14.dp)),
            Triple("H6 • 10\nRa", Alignment.BottomStart, Modifier.padding(start = 50.dp, bottom = 14.dp)),
        )
        placements.forEach { (text, align, padMod) ->
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = DeepRoyalPurple,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.align(align).then(padMod)
            )
        }
        Text(
            text = "LAGNA",
            style = MaterialTheme.typography.labelSmall,
            color = RoyalAmethyst,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Composable
fun ScoreProgressRow(label: String, score: Int, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label, style = MaterialTheme.typography.bodyMedium, color = TextPrimary, fontWeight = FontWeight.Medium)
            Text("$score%", style = MaterialTheme.typography.labelMedium, color = color, fontWeight = FontWeight.Bold)
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(SoftLavender, RoundedCornerShape(50))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction = (score / 100f).coerceIn(0f, 1f))
                    .fillMaxHeight()
                    .background(color, RoundedCornerShape(50))
            )
        }
    }
}
