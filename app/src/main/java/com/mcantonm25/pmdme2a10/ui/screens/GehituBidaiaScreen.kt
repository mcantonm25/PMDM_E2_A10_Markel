package com.mcantonm25.pmdme2a10.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.mcantonm25.pmdme2a10.R
import com.mcantonm25.pmdme2a10.model.Bidaia

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GehituBidaiaScreen(
    onBack: () -> Unit,
    onSave: (Bidaia) -> Unit
) {
    var helmuga by remember { mutableStateOf("") }
    var herrialdea by remember { mutableStateOf("") }
    var iraupenaText by remember { mutableStateOf("") }
    var deskribapena by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.btn_gehitu_bidaia)) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.cd_back)
                        )
                    }
                }
            )
        }
    ) { padding ->
        Background(modifier = Modifier.padding(padding)) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = helmuga,
                    onValueChange = { helmuga = it; showError = false },
                    label = { Text(stringResource(R.string.label_helmuga)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = herrialdea,
                    onValueChange = { herrialdea = it; showError = false },
                    label = { Text(stringResource(R.string.label_herrialdea)) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = iraupenaText,
                    onValueChange = { iraupenaText = it.filter(Char::isDigit); showError = false },
                    label = { Text(stringResource(R.string.label_iraupena)) },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = deskribapena,
                    onValueChange = { deskribapena = it },
                    label = { Text(stringResource(R.string.label_deskribapena)) },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )

                if (showError) {
                    Text(
                        text = stringResource(R.string.error_campos),
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Button(
                    onClick = {
                        val egunak = iraupenaText.toIntOrNull() ?: 0
                        if (helmuga.isBlank() || herrialdea.isBlank() || egunak <= 0) {
                            showError = true
                        } else {
                            onSave(
                                Bidaia(
                                    id = 0,
                                    helmuga = helmuga.trim(),
                                    herrialdea = herrialdea.trim(),
                                    iraupenaEgunak = egunak,
                                    deskribapena = deskribapena.trim()
                                )
                            )
                            onBack()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.btn_gorde))
                }
            }
        }
    }
}