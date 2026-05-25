package com.example.jcsqliteapp.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jcsqliteapp.R
import com.example.jcsqliteapp.fakedata.parksPreviews
import com.example.jcsqliteapp.model.Park
import com.example.jcsqliteapp.ui.theme.Typography

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMainView(){
    MainScreenView(
        modifier = Modifier.padding(top = 24.dp),
        parks = parksPreviews,
        isRefreshing = false,
        onRefresh = {},
        onClick = {},
        onLongClick = {}
    )
}


@Composable
fun MainScreenView(
    modifier: Modifier,
    parks: List<Park>,
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    onClick: (Park) -> Unit,
    onLongClick: (Park) -> Unit
){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 24.dp)
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = Typography.displaySmall,
            modifier = Modifier.padding(16.dp)
        )
        HorizontalDivider()
        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = onRefresh,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize()
            ) {
                items(
                    parks.size,
                    //is so that the UI knows which property to check to update based on
                    key = { parks[it].id }
                ){ index ->
                    val park = parks[index]
                    ItemParkView(park, onClick = { onClick(it) }, onLongClick = { onLongClick(it) })
                }
            }
        }
    }
}
