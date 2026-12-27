package com.mcantonm25.pmdme2a10

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.mcantonm25.pmdme2a10.ui.screens.EzabatuBidaiaScreen
import com.mcantonm25.pmdme2a10.ui.screens.GehituBidaiaScreen
import com.mcantonm25.pmdme2a10.ui.screens.HasieraScreen
import com.mcantonm25.pmdme2a10.ui.screens.IkusiBidaiakScreen
import com.mcantonm25.pmdme2a10.ui.theme.AppTheme
import com.mcantonm25.pmdme2a10.viewmodel.BidaiaViewModel

private enum class Pantaila { HASIERA, GEHITU, EZABATU, IKUSI }

class MainActivity : ComponentActivity() {
    private val viewModel: BidaiaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                var pantaila by remember { mutableStateOf(Pantaila.HASIERA) }
                val bidaiak by viewModel.bidaiak.collectAsState()

                when (pantaila) {
                    Pantaila.HASIERA -> HasieraScreen(
                        onNavigateGehitu = { pantaila = Pantaila.GEHITU },
                        onNavigateEzabatu = { pantaila = Pantaila.EZABATU },
                        onNavigateIkusi = { pantaila = Pantaila.IKUSI }
                    )
                    Pantaila.GEHITU -> GehituBidaiaScreen(
                        onBack = { pantaila = Pantaila.HASIERA },
                        onSave = { viewModel.gehituBidaia(it) }
                    )
                    Pantaila.EZABATU -> EzabatuBidaiaScreen(
                        bidaiak = bidaiak,
                        onBack = { pantaila = Pantaila.HASIERA },
                        onDelete = { viewModel.ezabatuBidaia(it) }
                    )
                    Pantaila.IKUSI -> IkusiBidaiakScreen(
                        bidaiak = bidaiak,
                        onBack = { pantaila = Pantaila.HASIERA }
                    )
                }
            }
        }
    }
}