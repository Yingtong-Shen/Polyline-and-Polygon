package com.example.polylineandpolygon.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.polylineandpolygon.HikeRoute
import com.example.polylineandpolygon.ParkArea
import com.google.android.gms.maps.model.LatLng

val sampleRoute = HikeRoute(
    id = "route_1",
    name = "Lakeside Trail",
    description = "A peaceful 5km hiking trail around the lake.",
    points = listOf(
        LatLng(47.6205, -122.3493),
        LatLng(47.6210, -122.3505),
        LatLng(47.6220, -122.3510)
    ),
    color = Color(0xFF1E88E5),
    width = 8f
)

val samplePark = ParkArea(
    id = "park_1",
    name = "Greenwood Park",
    description = "A quiet urban park suitable for jogging and picnics.",
    points = listOf(
        LatLng(47.6300, -122.3400),
        LatLng(47.6300, -122.3350),
        LatLng(47.6350, -122.3350),
        LatLng(47.6350, -122.3400)
    ),
    strokeColor = Color(0xFF43A047),
    fillColor = Color(0x3343A047),
    strokeWidth = 4f
)
