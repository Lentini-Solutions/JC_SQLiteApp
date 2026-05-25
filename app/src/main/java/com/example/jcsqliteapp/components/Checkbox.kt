package com.example.jcsqliteapp.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.jcsqliteapp.R

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ShowPreviewCheckbox(){
    CustomCheckbox(checked = true, onCheckedChange = {}, labelRes = R.string.add_cb_favorite)
}

@Composable
fun CustomCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    labelRes: Int? = null
){
    if(labelRes != null){
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = stringResource(R.string.add_cb_favorite),
                modifier = Modifier.clickable { onCheckedChange(!checked) }
            )
            IconButton(onClick = { onCheckedChange(!checked) }) {
                if(checked){
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn(),
                        exit = fadeOut()
                    ) {
                        Icon(
                            Icons.Default.Favorite,
                            contentDescription = null,
                            tint = colorResource(R.color.red_a800)
                        )
                    }
                }else{
                    Icon(
                        Icons.Default.FavoriteBorder,
                        contentDescription = null
                    )
                }
            }
        }
    }else{
        IconButton(onClick = { onCheckedChange(!checked) }) {
            if(checked){
                AnimatedVisibility(
                    visible = true,
                    enter = fadeIn(),
                    exit = fadeOut()
                ) {
                    Icon(
                        Icons.Default.Favorite,
                        contentDescription = null,
                        tint = colorResource(R.color.red_a800)
                    )
                }
            }else{
                Icon(
                    Icons.Default.FavoriteBorder,
                    contentDescription = null
                )
            }
        }
    }

}