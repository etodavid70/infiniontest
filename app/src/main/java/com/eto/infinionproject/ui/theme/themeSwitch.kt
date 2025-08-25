package com.eto.infinionproject.ui.theme

import android.content.res.Configuration
import android.content.res.Resources
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.rounded.Check

import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector



@Composable
fun ThemeToggleButton(isDarkTheme: Boolean, onToggle: () -> Unit) {
    FloatingActionButton(
        onClick = onToggle,
        containerColor = MaterialTheme.colorScheme.primary
    ) {
        Icon(
            imageVector = if (isDarkTheme) Icons.Default.CheckCircle else Icons.Rounded.Check,
            contentDescription = "Toggle Theme",
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}



object GetTheme {
    fun isSystemInDarkTheme(): Boolean {
        return when (AppCompatDelegate.getDefaultNightMode()) {
            AppCompatDelegate.MODE_NIGHT_YES -> true
            AppCompatDelegate.MODE_NIGHT_NO -> false
            AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM -> {
                val uiMode = Resources.getSystem().configuration.uiMode
                (uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
            }

            else -> false
        }
    }
}


