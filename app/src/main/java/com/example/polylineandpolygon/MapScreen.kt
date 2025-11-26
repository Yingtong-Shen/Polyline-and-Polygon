package com.example.polylineandpolygon

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.polylineandpolygon.ui.theme.samplePark
import com.example.polylineandpolygon.ui.theme.sampleRoute
import com.google.android.gms.maps.model.CameraPosition
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.Polygon
import com.google.maps.android.compose.Polyline
import com.google.maps.android.compose.rememberCameraPositionState


@Composable
fun MapScreen(
    viewModel: MapViewModel = remember { MapViewModel() }
) {
    val context = LocalContext.current

    val routeColor = viewModel.routeColor
    val routeWidth = viewModel.routeWidth

    val parkStrokeColor = viewModel.parkStrokeColor
    val parkFillColor = viewModel.parkFillColor
    val parkStrokeWidth = viewModel.parkStrokeWidth

    Box(Modifier.fillMaxSize()) {

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = rememberCameraPositionState {
                position = CameraPosition.fromLatLngZoom(sampleRoute.points.first(), 14f)
            }
        ) {
            // Route polyline
            Polyline(
                points = sampleRoute.points,
                color = routeColor,
                width = routeWidth,
                clickable = true,
                onClick = {
                    Toast
                        .makeText(context, "Route: ${sampleRoute.name}", Toast.LENGTH_SHORT)
                        .show()
                    viewModel.editingTarget = EditingTarget.ROUTE
                }
            )

            // Park polygon
            Polygon(
                points = samplePark.points,
                strokeColor = parkStrokeColor,
                fillColor = parkFillColor,
                strokeWidth = parkStrokeWidth,
                clickable = true,
                onClick = {
                    Toast
                        .makeText(context, "Area: ${samplePark.name}", Toast.LENGTH_SHORT)
                        .show()
                    viewModel.editingTarget = EditingTarget.PARK
                }
            )
        }

        // BottomSheet Editor
        if (viewModel.editingTarget != null) {
            EditStyleSheet(viewModel)
        }
    }
}