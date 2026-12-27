package com.mcantonm25.pmdme2a10.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.mcantonm25.pmdme2a10.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HasieraScreen(
    onNavigateGehitu: () -> Unit,
    onNavigateEzabatu: () -> Unit,
    onNavigateIkusi: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.hasiera_title)) })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.welcome_travel),
                contentDescription = stringResource(R.string.cd_welcome_image),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .clip(MaterialTheme.shapes.large)
            )
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium
            )
            Button(onClick = onNavigateGehitu, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.btn_gehitu_bidaia))
            }
            OutlinedButton(onClick = onNavigateEzabatu, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.btn_ezabatu_bidaia))
            }
            FilledTonalButton(onClick = onNavigateIkusi, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.btn_ikusi_bidaiak))
            }
        }
    }
}