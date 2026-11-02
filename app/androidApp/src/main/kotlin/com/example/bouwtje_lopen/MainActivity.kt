package com.example.bouwtje_lopen

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat

private const val ACCESS_LOCAL_NETWORK_PERMISSION = "android.permission.ACCESS_LOCAL_NETWORK"

class MainActivity : ComponentActivity() {

    private val requestMicPermission =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->
            if (granted) {
                // Permission granted — start recording
            } else {
                // Permission denied
            }
        }

    private fun checkMicrophonePermission() {
        val granted = ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED

        if (granted) {
            // Already granted
        } else {
            requestMicPermission.launch(
                Manifest.permission.RECORD_AUDIO
            )
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            LocalNetworkPermissionGate(
                onPermissionGranted = ::checkMicrophonePermission
            ) {
                App()
            }
        }
    }
}

@Composable
private fun LocalNetworkPermissionGate(
    onPermissionGranted: () -> Unit,
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    var hasPermission by remember { mutableStateOf(context.hasLocalNetworkPermission()) }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
    }

    LaunchedEffect(Unit) {
        if (!hasPermission) {
            permissionLauncher.launch(ACCESS_LOCAL_NETWORK_PERMISSION)
        }
    }

    LaunchedEffect(hasPermission) {
        if (hasPermission) {
            onPermissionGranted()
        }
    }

    if (hasPermission) {
        content()
    } else {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Lokale netwerktoegang vereist") },
            text = { Text("Sta lokale netwerktoegang toe om projecten van de API te laden.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        permissionLauncher.launch(ACCESS_LOCAL_NETWORK_PERMISSION)
                    }
                ) {
                    Text("Opnieuw proberen")
                }
            }
        )
    }
}

private fun Context.hasLocalNetworkPermission(): Boolean =
    Build.VERSION.SDK_INT < 37 ||
        ContextCompat.checkSelfPermission(
            this,
            ACCESS_LOCAL_NETWORK_PERMISSION
        ) == PackageManager.PERMISSION_GRANTED

@Preview
@Composable
fun AppAndroidPreview() {
    App()
}