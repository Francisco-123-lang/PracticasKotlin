package com.example.practicaskotlin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.practicaskotlin.ui.theme.FirstExampleTheme
import androidx.compose.material3.ModalNavigationDrawer

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api

class Ejemplo4 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //Sirve para iniciar un Activity
        setContent {
            //Sirve para agregar colores por defecto a lo de dentro
            FirstExampleTheme() {
                //Sirve para dar un padding por defecto y agregarlo a texto
                //e iniciarlo también.
                MyScaffoldWithDrawer()
                }
            }
        }
    }



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyScaffoldWithDrawer() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column {
                    Text("Opción 1")
                    Text("Opción 2")
                }
            }
        },
        content = {
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text("Scaffold con Drawer") },
                        navigationIcon = {
                            IconButton(onClick = { /* Acción del drawer */ }) {
                                Icon(Icons.Default.Menu, contentDescription = "Menú")
                            }
                        }
                    )
                },
                floatingActionButton = {
                    FloatingActionButton (onClick = { /* Acción del FAB */ }) {
                        Icon(Icons.Default.Add, contentDescription = "Agregar")
                    }
                },
                content = { paddingValues ->
                    Text(
                        text = "Contenido principal",
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(paddingValues)
                    )
                }
            )
        }
    )
}