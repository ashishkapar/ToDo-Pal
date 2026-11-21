package com.example.todopal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.compose.ToDoPalTheme
import com.example.todopal.ui.theme.Shapes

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
        InputScreen(modifier.padding(innerPadding))
    }
}


@Composable
fun InputScreen(modifier:Modifier = Modifier){

    var textFieldValue by remember { mutableStateOf("") }
    var descriptionFieldValue by remember {mutableStateOf("")}
    Column {
        Row(
            modifier
                .fillMaxWidth()
                .padding(5.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.Top
        ) {
            Button(
                onClick = {},
                shape = Shapes.small
            ) {
                Text(
                    text = stringResource(R.string.close)
                )
            }
        }
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(15.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Text(
                    text = stringResource(R.string.task)
                )
                TextFieldArea(
                    value = textFieldValue,
                    onValueChange = {
                        textFieldValue = it
                    },
                    singleLine = true,
                    label = stringResource(R.string.task_label),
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
                    text = stringResource(R.string.importance)
                )
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = stringResource(R.string.low)
                    )
                }
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = stringResource(R.string.moderate)
                    )
                }
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = stringResource(R.string.high)
                    )
                }
            }
            Spacer(Modifier.size(40.dp))

            Row() {
                TextFieldArea(
                    value = descriptionFieldValue,
                    onValueChange = {
                        descriptionFieldValue = it
                    },
                    label = stringResource(R.string.description_label),
                    singleLine = false,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(Modifier.size(70.dp))

            Row() {
                Button(
                    onClick = {}
                ) {
                    Text(
                        text = stringResource(R.string.checkmark)
                    )
                }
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
            Text(
                text  = stringResource(R.string.app_name)
            )
        }
    )
}