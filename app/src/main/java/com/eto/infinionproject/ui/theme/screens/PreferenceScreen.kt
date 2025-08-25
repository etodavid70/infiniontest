package com.eto.infinionproject.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Preference() {


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {


        Spacer(modifier = Modifier.height(5.dp))


        Text("this is the Preference section")

    }
}
