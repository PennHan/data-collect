package com.example.myapp.data

data class RoutePoint(
    val name: String,
    val address: String,
    val type: RoutePointType
)

enum class RoutePointType {
    START,
    WAYPOINT,
    END
}
