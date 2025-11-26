package com.example.polylineandpolygon

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditStyleSheet(viewModel: MapViewModel) {

    ModalBottomSheet(
        onDismissRequest = { viewModel.editingTarget = null }
    ) {
        Column(
            Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = if (viewModel.editingTarget == EditingTarget.ROUTE)
                    "Edit Route Style"
                else
                    "Edit Area Style",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text("Color")
            Spacer(Modifier.height(8.dp))

            Row {
                val colors = listOf(
                    Color.Red, Color.Blue, Color.Green,
                    Color.Yellow, Color.Black, Color.Magenta
                )

                colors.forEach { color ->
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .padding(4.dp)
                            .background(color, CircleShape)
                            .clickable {
                                when (viewModel.editingTarget) {
                                    EditingTarget.ROUTE -> viewModel.routeColor = color
                                    EditingTarget.PARK  -> viewModel.parkStrokeColor = color
                                    null -> {}
                                }
                            }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            Text("Width")
            Slider(
                value =
                    if (viewModel.editingTarget == EditingTarget.ROUTE)
                        viewModel.routeWidth
                    else
                        viewModel.parkStrokeWidth,
                onValueChange = { newValue ->
                    when (viewModel.editingTarget) {
                        EditingTarget.ROUTE -> viewModel.routeWidth = newValue
                        EditingTarget.PARK -> viewModel.parkStrokeWidth = newValue
                        null -> {}
                    }
                },
                valueRange = 2f..20f
            )
        }
    }
}
