package com.example.ternakku.core.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material3.Icon
import androidx.compose.ui.Modifier
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.ternakku.R

/** Navigation bar bawah untuk berpindah antar halaman utama aplikasi. */
@Composable
/** Menjalankan fungsi BottomBar untuk memproses aksi atau membuat bagian aplikasi yang terkait. */
fun BottomBar(selectedRoute: String, onRouteSelected: (String) -> Unit, modifier: Modifier = Modifier) {
    val items = listOf(
        RoutesItem("dashboard", R.string.nav_dashboard, Icons.Default.Home),
        RoutesItem("hewan", R.string.nav_hewan, Icons.Default.Pets),
        RoutesItem("profile", R.string.nav_profile, Icons.Default.Person)
    )
    NavigationBar(modifier = modifier) {
        items.forEach { item ->
            NavigationBarItem(
                selected = selectedRoute == item.route,
                onClick = { onRouteSelected(item.route) },
                icon = { Icon(item.icon, contentDescription = stringResource(item.label)) },
                label = { Text(stringResource(item.label)) }
            )
        }
    }
}

private data class RoutesItem(val route: String, val label: Int, val icon: androidx.compose.ui.graphics.vector.ImageVector)

