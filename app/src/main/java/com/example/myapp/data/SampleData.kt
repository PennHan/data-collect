package com.example.myapp.data

val sampleNetworkRequests = listOf(
    NetworkRequest("GET", 200, "api.service.com/user/profile", "14:32:05", "120ms", "25.3 KB"),
    NetworkRequest("POST", 404, "api.service.com/auth/login", "14:32:01", "250ms", "1.5 KB"),
    NetworkRequest("GET", 500, "api.service.com/data/analytics", "14:31:58", "1.2s", "512 B"),
import com.example.myapp.data.RoutePoint
import com.example.myapp.data.RoutePointType

    NetworkRequest("PUT", 200, "api.service.com/user/settings", "14:31:45", "88ms", "5.1 KB")
)

val sampleRoutePoints = listOf(
    RoutePoint("起点: 市政厅", "主街123号", RoutePointType.START),
    RoutePoint("途经点: 中央公园", "橡树大道456号", RoutePointType.WAYPOINT),
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Construction
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Wifi
import com.example.myapp.data.Feature

    RoutePoint("终点: 海滨码头", "海滨路789号", RoutePointType.END)
)

val sampleFeatures = listOf(
    Feature(Icons.Default.LocationOn, "定位修改", "自定义您的设备GPS位置。"),
    Feature(Icons.Default.Wifi, "网络拦截", "监控和修改应用的网络请求。"),
    Feature(Icons.Default.Smartphone, "设备信息", "查看和修改硬件与系统参数。"),
    Feature(Icons.Default.SmartToy, "自动化辅助", "创建脚本以自动执行重复任务。"),
import androidx.compose.material.icons.filled.Apps
import androidx.compose.material.icons.filled.FmdGood
import androidx.compose.material.icons.filled.Schedule
import com.example.myapp.data.LocationRule

    Feature(Icons.Default.Construction, "工具集合", "包含各类实用小工具。")
)

val sampleLocationRules = listOf(
    LocationRule(Icons.Default.Schedule, "公司打卡", "工作日 9-18 点，在公司", true),
    LocationRule(Icons.Default.FmdGood, "回家模式", "进入家庭地理围栏时", true),
    LocationRule(Icons.Default.Apps, "游戏勿扰", "打开 '王者荣耀' 时", false)
)
