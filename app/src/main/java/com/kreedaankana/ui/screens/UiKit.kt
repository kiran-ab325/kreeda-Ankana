package com.kreedaankana.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Memory
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.SportsSoccer
import androidx.compose.material.icons.filled.Stadium
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.kreedaankana.ui.theme.Charcoal
import com.kreedaankana.ui.theme.DisabledInk
import com.kreedaankana.ui.theme.ElectricLime
import com.kreedaankana.ui.theme.FieldLine
import com.kreedaankana.ui.theme.MutedText
import com.kreedaankana.ui.theme.Night
import com.kreedaankana.ui.theme.Outline
import com.kreedaankana.ui.theme.Panel
import com.kreedaankana.ui.theme.PanelAlt
import com.kreedaankana.ui.theme.PanelHigh
import com.kreedaankana.ui.theme.WarningCrimson

private val ComponentShape = RoundedCornerShape(4.dp)
private val SoftShape = RoundedCornerShape(8.dp)

@Composable
fun ScreenColumn(
    paddingValues: PaddingValues,
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .background(Charcoal)
            .padding(paddingValues)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (onBack != null) {
                IconButton(onClick = onBack) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = ElectricLime
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title.uppercase(),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Black,
                    color = Color.White,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (subtitle != null) {
                    Text(
                        text = subtitle.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedText,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
                Spacer(
                    modifier = Modifier
                        .padding(top = 12.dp)
                        .height(5.dp)
                        .width(66.dp)
                        .clip(ComponentShape)
                        .background(ElectricLime)
                )
            }
        }
        content()
    }
}

@Composable
fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text.uppercase(),
        style = MaterialTheme.typography.labelLarge,
        color = ElectricLime,
        fontWeight = FontWeight.Black,
        modifier = modifier
    )
}

@Composable
fun InfoCard(
    modifier: Modifier = Modifier,
    accented: Boolean = false,
    content: @Composable ColumnScope.() -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Panel)
            .border(1.dp, Outline, ComponentShape)
    ) {
        if (accented) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(86.dp)
                    .background(ElectricLime)
            )
        }
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            content = content
        )
    }
}

@Composable
fun TargetCard(label: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    InfoCard(modifier = modifier, accented = true) {
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = MutedText,
            fontWeight = FontWeight.Black
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(icon, contentDescription = null, tint = ElectricLime, modifier = Modifier.size(30.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
        }
    }
}

@Composable
fun MetricCard(label: String, value: String, modifier: Modifier = Modifier) {
    InfoCard(modifier = modifier, accented = true) {
        Text(label.uppercase(), style = MaterialTheme.typography.labelSmall, color = MutedText)
        Text(value, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black, color = Color.White)
    }
}

@Composable
fun PrimaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(58.dp),
        shape = ComponentShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = ElectricLime,
            contentColor = Color.Black
        )
    ) {
        Icon(Icons.Default.Memory, contentDescription = null)
        Text(
            text = text.uppercase(),
            modifier = Modifier.padding(start = 10.dp),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun SecondaryButton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = ComponentShape,
        border = BorderStroke(2.dp, ElectricLime),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = ElectricLime)
    ) {
        Text(text.uppercase(), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun KreedaTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    icon: ImageVector = Icons.Default.SportsSoccer,
    keyboardOptions: KeyboardOptions = KeyboardOptions(imeAction = ImeAction.Next)
) {
    Column(modifier = modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        SectionLabel(label)
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            singleLine = true,
            placeholder = { Text(placeholder.uppercase(), color = DisabledInk) },
            leadingIcon = { Icon(icon, contentDescription = null, tint = MutedText) },
            keyboardOptions = keyboardOptions,
            modifier = Modifier.fillMaxWidth(),
            shape = ComponentShape,
            textStyle = MaterialTheme.typography.bodyLarge.copy(
                fontWeight = FontWeight.Bold,
                color = Color.White
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Panel,
                unfocusedContainerColor = Panel,
                focusedBorderColor = ElectricLime,
                unfocusedBorderColor = Outline,
                cursorColor = ElectricLime,
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White
            )
        )
    }
}

@Composable
fun TeamOptionCard(
    name: String,
    detail: String,
    selected: Boolean,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Panel)
            .border(1.dp, Outline, ComponentShape)
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = if (selected) ElectricLime else DisabledInk,
            modifier = Modifier.size(32.dp)
        )
        Column(modifier = Modifier.weight(1f)) {
            Text(name.uppercase(), style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Black)
            Text(detail.uppercase(), style = MaterialTheme.typography.labelSmall, color = DisabledInk)
        }
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = ElectricLime,
                unselectedColor = Outline
            )
        )
    }
}

@Composable
fun LiveTag(text: String = "Live status: optimal") {
    Row(
        modifier = Modifier
            .clip(ComponentShape)
            .background(WarningCrimson)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(7.dp)
                .clip(RoundedCornerShape(50))
                .background(Color.White)
        )
        Text(text.uppercase(), style = MaterialTheme.typography.labelSmall, color = Color.White)
    }
}

@Composable
fun VenuePreview(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(190.dp)
            .clip(SoftShape)
            .background(Night)
            .border(1.dp, Outline, SoftShape)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF17222A), Color(0xFF0D1112), Color(0xFF132118))
                )
            )
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color.White.copy(alpha = 0.7f), Color.Transparent),
                    center = Offset(size.width * 0.18f, size.height * 0.12f),
                    radius = size.width * 0.28f
                ),
                radius = size.width * 0.28f,
                center = Offset(size.width * 0.18f, size.height * 0.12f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(Color.White.copy(alpha = 0.65f), Color.Transparent),
                    center = Offset(size.width * 0.82f, size.height * 0.12f),
                    radius = size.width * 0.28f
                ),
                radius = size.width * 0.28f,
                center = Offset(size.width * 0.82f, size.height * 0.12f)
            )
            drawRect(
                brush = Brush.verticalGradient(
                    listOf(Color.Transparent, Color(0xFF071008)),
                    startY = size.height * 0.45f
                )
            )
            drawLine(
                color = ElectricLime.copy(alpha = 0.65f),
                start = Offset(0f, size.height * 0.78f),
                end = Offset(size.width, size.height * 0.66f),
                strokeWidth = 3.dp.toPx()
            )
            drawLine(
                color = FieldLine.copy(alpha = 0.42f),
                start = Offset(size.width * 0.40f, size.height * 0.62f),
                end = Offset(size.width * 0.60f, size.height * 0.62f),
                strokeWidth = 2.dp.toPx()
            )
            drawLine(
                color = FieldLine.copy(alpha = 0.42f),
                start = Offset(size.width * 0.40f, size.height * 0.62f),
                end = Offset(size.width * 0.40f, size.height * 0.75f),
                strokeWidth = 2.dp.toPx()
            )
            drawLine(
                color = FieldLine.copy(alpha = 0.42f),
                start = Offset(size.width * 0.60f, size.height * 0.62f),
                end = Offset(size.width * 0.60f, size.height * 0.75f),
                strokeWidth = 2.dp.toPx()
            )
        }
        Box(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .background(Brush.verticalGradient(listOf(Color.Transparent, Color.Black.copy(alpha = 0.82f))))
                .padding(16.dp)
        ) {
            LiveTag()
        }
    }
}

fun teamIcon(index: Int): ImageVector = when (index % 3) {
    0 -> Icons.Default.Shield
    1 -> Icons.Default.Bolt
    else -> Icons.Default.Verified
}

fun stadiumIcon(): ImageVector = Icons.Default.Stadium
fun scheduleIcon(): ImageVector = Icons.Default.Schedule
