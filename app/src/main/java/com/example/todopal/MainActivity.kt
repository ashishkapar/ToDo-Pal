package com.example.todopal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.compose.ToDoPalTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoPalTheme {
                ToDoPalUI()
            }
        }
    }
}

@Composable
fun ToDoPalUI(modifier:Modifier = Modifier){
    Scaffold(
    ) {innerPadding ->
        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            item {
//
            }
        }
    }
    InputScreen(modifier.padding())
}


@Composable
fun InputScreen(modifier:Modifier = Modifier){

    var textFieldValue by remember { mutableStateOf("") }
    var descriptionFieldValue by remember {mutableStateOf("")}
    Column(
        modifier = modifier.fillMaxSize().padding(15.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Row(modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Task: "
            )
            TextFieldArea(
                value = textFieldValue,
                onValueChange = {
                    textFieldValue = it
                },
                singleLine = true,
                label = "Enter the task in short",
                modifier = Modifier.weight(1f)
            )
        }
        Spacer(Modifier.size(40.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Text(
                text = "Importance"
            )
            Button(
                onClick = {}
            ) {

            }
            Button(
                onClick = {}
            ) { }
            Button(
                onClick = {}
            ) { }
        }
        Spacer(Modifier.size(40.dp))

        Row() {
            TextFieldArea(
                value = descriptionFieldValue,
                onValueChange = {
                    descriptionFieldValue = it
                },
                label = "Enter the description ",
                singleLine = false,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.size(70.dp))

        Row() {
            Button(
                onClick = {}
            ) {
                Text("✓")
            }
        }
    }


}


@Composable
fun TextFieldArea(value: String, onValueChange: (String)-> Unit,singleLine: Boolean,label:String, modifier:Modifier = Modifier){

    TextField(
        value = value,
        modifier = modifier,
        onValueChange = onValueChange,
        singleLine = singleLine,
        label = {
            Text(
                text = label
            )
        }
    )
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(modifier:Modifier = Modifier){
    CenterAlignedTopAppBar(
        title = {
            Text("To-Do Pal")
        }
    )
}