package com.drdisagree.glasslayer.ui.settings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.drdisagree.glasslayer.R
import com.drdisagree.glasslayer.domain.model.GlassToggle
import com.drdisagree.glasslayer.ui.components.GlassContainer
import com.drdisagree.glasslayer.ui.components.PageScaffold
import androidx.compose.ui.res.stringResource

@Composable
fun TwucleModsScreen(viewModel: SettingsViewModel, onBack: () -> Unit) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    PageScaffold(title = stringResource(R.string.twucle_mods), onBack = onBack) {
        if (!state.loaded) return@PageScaffold
        item(key = "lite") {
            GlassContainer(CardShape) {
                ToggleRow(
                    stringResource(R.string.lite_mode),
                    stringResource(R.string.lite_mode_summary),
                    state.settings.isOn(GlassToggle.LITE_MODE)
                ) { viewModel.onToggle(GlassToggle.LITE_MODE, it) }
            }
        }
        item(key = "stock_shade") {
            GlassContainer(CardShape) {
                ToggleRow(
                    stringResource(R.string.stock_shade),
                    stringResource(R.string.stock_shade_summary),
                    state.settings.isOn(GlassToggle.STOCK_SHADE)
                ) { viewModel.onToggle(GlassToggle.STOCK_SHADE, it) }
            }
        }
    }
}
