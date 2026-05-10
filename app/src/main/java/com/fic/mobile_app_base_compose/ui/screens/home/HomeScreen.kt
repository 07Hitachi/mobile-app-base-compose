package com.fic.mobile_app_base_compose.ui.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.fic.mobile_app_base_compose.R

@Composable
fun HomeScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(dimensionResource(id = R.dimen.padding_main)),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = stringResource(id = R.string.welcome_title),
            fontSize = 32.sp,
            color = Color.Blue,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.space_large)
            )
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = stringResource(id = R.string.home_icon_description)
            )

            Spacer(
                modifier = Modifier.height(
                    dimensionResource(id = R.dimen.space_small)
                )
            )

            Text(
                text = stringResource(id = R.string.home_label),
                style = MaterialTheme.typography.bodyLarge
            )
        }

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.space_large)
            )
        )

        Text(
            text = stringResource(id = R.string.home_description),
            style = MaterialTheme.typography.bodyLarge
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.space_large)
            )
        )

        InfoField(
            label = "Correo",
            value = "alexis@email.com"
        )

        InfoField(
            label = "Teléfono",
            value = "6671234567"
        )

        InfoField(
            label = "Ubicación",
            value = "Culiacán, Sinaloa"
        )

        Spacer(
            modifier = Modifier.height(
                dimensionResource(id = R.dimen.space_large)
            )
        )

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {

            Text(
                text = stringResource(id = R.string.continue_button)
            )
        }
    }
}

@Composable
fun InfoField(label: String, value: String) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Text(
            text = label,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = value
        )
    }
}