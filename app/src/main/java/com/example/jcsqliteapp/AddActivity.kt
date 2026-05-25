package com.example.jcsqliteapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.jcsqliteapp.model.Park
import com.example.jcsqliteapp.screens.AddPScreenPreview
import com.example.jcsqliteapp.screens.AddScreenView
import com.example.jcsqliteapp.sqlite.Constants
import com.example.jcsqliteapp.sqlite.DatabaseHelper
import com.example.jcsqliteapp.ui.theme.JCSQLiteAppTheme

class AddActivity : ComponentActivity() {

    private lateinit var db: DatabaseHelper


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JCSQLiteAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AddScreenView(Modifier.padding(innerPadding)){ name, isFav ->
                        checkAndSave(name, isFav, onError = {
                            Toast.makeText(
                                this,
                                "Ocurrió un problema al adicionar el nuevo Parque",
                                Toast.LENGTH_SHORT)
                                .show()
                        })
                    }
                }
            }
        }
        setupDatabase()
    }

    private fun setupDatabase(){
        db = DatabaseHelper(this)
    }

    private fun checkAndSave(name: String, isFav: Boolean, onError: () -> Unit){
        if(name.isNotEmpty()){
            val park = Park(name= name, isFavorite = isFav)
            savePark(park){ isSuccess ->
                if(isSuccess){
                    finish()
                }else {
                    onError()
                }
            }
        }else {
            onError()
        }
    }

    private fun savePark(park: Park, onFinished: (Boolean) -> Unit) {
        park.id = db.insertPark(park)
        onFinished(park.id != Constants.ERROR_ID)
    }
}

@Preview(showBackground = true)
@Composable
fun AddPreview() {
    JCSQLiteAppTheme {
        AddPScreenPreview()
    }
}