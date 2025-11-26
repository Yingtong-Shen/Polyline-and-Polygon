package com.example.polylineandpolygon

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel

class MapViewModel : ViewModel() {

    // Current route settings
    var routeColor by mutableStateOf(Color(0xFF1E88E5))
    var routeWidth by mutableStateOf(8f)

    // Current park settings
    var parkStrokeColor by mutableStateOf(Color(0xFF43A047))
    var parkFillColor by mutableStateOf(Color(0x3343A047))
    var parkStrokeWidth by mutableStateOf(4f)

    // Which item is currently being edited
    var editingTarget by mutableStateOf<EditingTarget?>(null)
}

enum class EditingTarget {
    ROUTE, PARK
}
