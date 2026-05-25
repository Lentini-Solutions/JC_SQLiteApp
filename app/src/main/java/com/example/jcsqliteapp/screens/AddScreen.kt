package com.example.jcsqliteapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.integerResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jcsqliteapp.R
import com.example.jcsqliteapp.components.CustomCheckbox
import com.example.jcsqliteapp.ui.theme.JCSQLiteAppTheme

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AddPScreenPreview(){
    JCSQLiteAppTheme {
        AddScreenView(modifier = Modifier.padding(top = 24.dp)){ _, _ -> }
    }
}

@Composable
fun AddScreenView(modifier: Modifier, onSave: (String, Boolean) -> Unit){

    var parkValue by remember { mutableStateOf("") }
    var isFavorite by remember { mutableStateOf(false) }
    val maxLength = integerResource(R.integer.max_length_park)
    var isError by remember { mutableStateOf(false) }

    Column(modifier) {
        OutlinedTextField(
            value = parkValue,
            onValueChange = {
                if(it.length <= maxLength){
                    parkValue = it
                }
                isError = parkValue.isEmpty()

            },
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
            label = {
                Text(text = stringResource(R.string.hint_label_park))
            },
            isError = isError,
            supportingText = {
                Row() {
                    if(isError){
                        Text(text = stringResource(R.string.add_field_required))
                    }
                    Text(text = "${parkValue.length}/$maxLength",
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.End
                    )
                }
            },
            singleLine = true
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            CustomCheckbox(
                checked = isFavorite,
                onCheckedChange = { isFavorite = it },
                labelRes = R.string.add_cb_favorite
            )
        }

        Button(
            onClick = { onSave(parkValue, isFavorite) },
            modifier = Modifier.padding(16.dp).fillMaxWidth(),
        ) {
            Text(text = stringResource(R.string.add_btn_save))
            Icon(
                Icons.Default.Add,
                contentDescription = null,
                modifier = Modifier.padding(start = 8.dp)
            )
        }
    }
}



