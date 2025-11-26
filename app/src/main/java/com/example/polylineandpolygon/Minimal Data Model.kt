package com.example.polylineandpolygon

import androidx.compose.ui.graphics.Color
import com.google.android.gms.maps.model.LatLng

data class HikeRoute(
    val id: String,
    val name: String,
    val description: String,
    val points: List<LatLng>,
    val color: Color,
    val width: Float,
)

data class ParkArea(
    val id: String,
    val name: String,
    val description: String,
    val points: List<LatLng>,
    val strokeColor: Color,
    val fillColor: Color,
    val strokeWidth: Float,
)
