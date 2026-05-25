package com.example.jcsqliteapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.jcsqliteapp.R
import com.example.jcsqliteapp.components.CustomCheckbox
import com.example.jcsqliteapp.model.Park
import com.example.jcsqliteapp.ui.theme.Typography


@Composable
fun ItemParkView(park: Park, onClick: (Park) -> Unit, onLongClick: (Park) -> Unit){

    var isFavorite by remember { mutableStateOf(park.isFavorite) }

    Row(Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)
        .combinedClickable(
            onClick = {},
            onLongClick = {
                onLongClick(park)
            }
        ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(painterResource(
            R.drawable.ic_park),
            contentDescription = null,
            colorFilter = ColorFilter.tint(colorResource(R.color.teal_500)),
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text = park.name,
            modifier = Modifier
                .padding(8.dp)
                .weight(1f),
            style = Typography.headlineSmall,
        )

        CustomCheckbox(
            checked = isFavorite,
            onCheckedChange = {
                isFavorite = it
                park.isFavorite = isFavorite
                onClick(park)
            },
            labelRes = null
        )
    }
}