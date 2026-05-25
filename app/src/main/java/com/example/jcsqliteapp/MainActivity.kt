package com.example.jcsqliteapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Park
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.lifecycleScope
import com.example.jcsqliteapp.components.CustomDialog
import com.example.jcsqliteapp.fakedata.simulateDelayLong
import com.example.jcsqliteapp.model.Park
import com.example.jcsqliteapp.screens.MainScreenView
import com.example.jcsqliteapp.screens.PreviewMainView
import com.example.jcsqliteapp.sqlite.DatabaseHelper
import com.example.jcsqliteapp.ui.theme.JCSQLiteAppTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCSQLiteAppTheme {

                var parks by remember { mutableStateOf(listOf<Park>()) }
                var openDialog by remember { mutableStateOf(false) }
                var selectedpark: Park? = null

                var isRefreshing by remember { mutableStateOf(false) }
                val refresh = {
                    isRefreshing = true
                    lifecycleScope.launch {
                        simulateDelayLong()
                        refreshData { result ->
                            parks = result
                        }
                        isRefreshing = false
                    }
                }

                Scaffold(
                    modifier = Modifier
                        .fillMaxSize(),
                    floatingActionButton = {
                        ExtendedFloatingActionButton(onClick = {
                            launchAdd()
                        }) {
                            Text(
                                text = stringResource(R.string.main_efab_add),
                                modifier = Modifier.padding(end = 8.dp)
                            )
                            Icon(Icons.Default.Park, contentDescription = null)
                        }
                    }
                ) { innerPadding ->
                    MainScreenView(
                        modifier = Modifier.padding(innerPadding),
                        parks = parks,
                        isRefreshing = isRefreshing,
                        onRefresh = { refresh() },
                        onClick = { park ->
                            if(!db.updatePark(park)){
                                Toast.makeText(
                                    this,
                                    getString(R.string.error_update_park),
                                    Toast.LENGTH_SHORT)
                                    .show()
                            }else{
                                Toast.makeText(
                                    this,
                                    getString(R.string.success_update_park),
                                    Toast.LENGTH_SHORT)
                                    .show()
                            }
                        },
                        onLongClick = { park ->
                            selectedpark = park
                            openDialog = true
                        }
                    )

                    if(openDialog){
                        selectedpark?.let { park ->
                            CustomDialog(
                                info = "¿Estás seguro que quieres eliminar el parque?",
                                title= R.string.dialog_title,
                                confirmRes = R.string.confirm_dialog_button,
                                onDismissRequest = {deleted  ->
                                    if(deleted){
                                        if(db.deletePark(park)){
                                            /*
                                            * this refresh list parks
                                            * ¿why? Because, parks is LIST NOT MUTABLE, so,
                                            * is necessary convert this list not mutable to
                                            * mutable list, and, continuously, whit "also"
                                            * execute with parameter lambda, remove park deleted
                                            * */
                                            parks = parks.toMutableList().also { it.remove(park) }
                                            Toast.makeText(
                                                this,
                                                R.string.deleted_update_park,
                                                Toast.LENGTH_SHORT)
                                                .show()
                                            openDialog = false
                                        }else{
                                            Toast.makeText(
                                                this,
                                                R.string.undeleted_update_park,
                                                Toast.LENGTH_SHORT)
                                                .show()
                                        }
                                    }else{
                                        openDialog = false
                                    }
                                }
                            )
                        }
                    }
                }

                //LifeCycle - evaluate in even lifecycle, is saved dataStore, to show or not
                val lifeCycleObserver = LifecycleEventObserver { _, event ->
                    when(event) {
                        Lifecycle.Event.ON_RESUME -> {
                            refresh()
                        }
                        else -> {}
                    }
                }

                //adiciona y remueve el observador de ciclo de vida
                val lifecycle = LocalLifecycleOwner.current.lifecycle
                DisposableEffect(lifecycle) {
                    lifecycle.addObserver(lifeCycleObserver)
                    onDispose {
                        lifecycle.removeObserver(lifeCycleObserver)
                    }
                }
            }
        }
        setupDatabase()
    }

    private fun launchAdd(){
        val intent = Intent(this, AddActivity::class.java)
        startActivity(intent)
    }

    private fun refreshData(onResult: (List<Park>) -> Unit){
        val parks = db.getAllParks()
        onResult(parks)
    }

    private fun setupDatabase(){
        db = DatabaseHelper(this)
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    JCSQLiteAppTheme {
        PreviewMainView()
    }
}