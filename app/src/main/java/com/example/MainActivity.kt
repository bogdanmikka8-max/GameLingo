package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.PictureInPicture
import androidx.compose.material.icons.outlined.Translate
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.SettingsDialog
import com.example.ui.screens.HistoryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.OverlayScreen
import com.example.ui.screens.ProScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.theme.GameLingoTheme
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.GameLingoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: GameLingoViewModel = viewModel()
            val isDarkTheme by viewModel.isDarkTheme.collectAsState()
            val isOnboardingCompleted by viewModel.isOnboardingCompleted.collectAsState()

            GameLingoTheme(darkTheme = isDarkTheme) {
                var isSplashActive by remember { mutableStateOf(true) }

                if (isSplashActive) {
                    SplashScreen(
                        onSplashFinished = { isSplashActive = false }
                    )
                } else if (!isOnboardingCompleted) {
                    OnboardingScreen(
                        viewModel = viewModel,
                        onComplete = { /* Handled reactively via StateFlow */ }
                    )
                } else {
                    GameLingoApp(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun GameLingoApp(
    viewModel: GameLingoViewModel
) {
    val selectedTab by viewModel.selectedTab.collectAsState()
    val isDarkTheme by viewModel.isDarkTheme.collectAsState()
    val currentUser by viewModel.currentUser.collectAsState()
    val apiKey by viewModel.customApiKey.collectAsState()
    val snackbarMessage by viewModel.snackbarMessage.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    var showSettingsDialog by remember { mutableStateOf(false) }

    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { msg ->
            val result = snackbarHostState.showSnackbar(
                message = msg,
                actionLabel = "Upgrade",
                duration = SnackbarDuration.Short
            )
            if (result == SnackbarResult.ActionPerformed) {
                viewModel.selectTab(AppTab.PRO)
            }
            viewModel.clearSnackbar()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.testTag("app_snackbar")
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 0.dp
            ) {
                // Tab 1: Перевод
                NavigationBarItem(
                    selected = selectedTab == AppTab.TRANSLATE,
                    onClick = { viewModel.selectTab(AppTab.TRANSLATE) },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.Translate,
                            contentDescription = "Перевод"
                        )
                    },
                    label = { Text("Перевод", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier.testTag("nav_tab_translate")
                )

                // Tab 2: Оверлей
                NavigationBarItem(
                    selected = selectedTab == AppTab.OVERLAY,
                    onClick = { viewModel.selectTab(AppTab.OVERLAY) },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.PictureInPicture,
                            contentDescription = "Оверлей"
                        )
                    },
                    label = { Text("Оверлей", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier.testTag("nav_tab_overlay")
                )

                // Tab 3: История
                NavigationBarItem(
                    selected = selectedTab == AppTab.HISTORY,
                    onClick = { viewModel.selectTab(AppTab.HISTORY) },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.History,
                            contentDescription = "История"
                        )
                    },
                    label = { Text("История", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier.testTag("nav_tab_history")
                )

                // Tab 4: Premium
                NavigationBarItem(
                    selected = selectedTab == AppTab.PRO,
                    onClick = { viewModel.selectTab(AppTab.PRO) },
                    icon = {
                        Icon(
                            imageVector = Icons.Outlined.WorkspacePremium,
                            contentDescription = "Premium"
                        )
                    },
                    label = { Text("Premium", fontSize = 12.sp) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        indicatorColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                    ),
                    modifier = Modifier.testTag("nav_tab_pro")
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            Crossfade(targetState = selectedTab, label = "screen_transition") { tab ->
                when (tab) {
                    AppTab.TRANSLATE -> HomeScreen(
                        viewModel = viewModel,
                        onOpenSettings = { showSettingsDialog = true },
                        onNavigateToHistory = { viewModel.selectTab(AppTab.HISTORY) }
                    )
                    AppTab.OVERLAY -> OverlayScreen(
                        viewModel = viewModel
                    )
                    AppTab.HISTORY -> HistoryScreen(
                        viewModel = viewModel
                    )
                    AppTab.PRO -> ProScreen(
                        viewModel = viewModel
                    )
                }
            }
        }

        if (showSettingsDialog) {
            SettingsDialog(
                currentUser = currentUser,
                isDarkTheme = isDarkTheme,
                onToggleTheme = { viewModel.toggleTheme() },
                onSignInWithGoogle = { viewModel.signInWithGoogle() },
                onSignOut = { viewModel.signOut() },
                onClearHistory = { viewModel.clearHistory() },
                onDismiss = { showSettingsDialog = false }
            )
        }
    }
}
