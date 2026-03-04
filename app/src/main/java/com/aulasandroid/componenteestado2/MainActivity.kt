package com.aulasandroid.componenteestado2

import android.R.attr.checked
import android.R.attr.contentDescription
import android.R.attr.text
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aulasandroid.componenteestado2.ui.theme.ComponenteEstado2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComponenteEstado2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ComponenteEstadoScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}


@Composable
fun ComponenteEstadoScreen(modifier: Modifier = Modifier) {
    var corFundo by remember {
        mutableStateOf(Color(143, 82, 168, 255))
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(corFundo),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        //o get e o set que seriam usado para alterar o .value eu não vou precisar
        var nome by remember {
            mutableStateOf("")
        }

        var idade by remember {
            mutableStateOf("")
        }

        var email by remember {
            mutableStateOf("")
        }
        // variaveis para a checkbox
        var jCompose by remember {
            mutableStateOf(false)
        }

        var xml by remember {
            mutableStateOf(false)
        }

//        var ios by remember {
//            mutableStateOf(false)
//        }
//        var android by remember {
//            mutableStateOf(false)
//        }
//        var wf by remember {
//            mutableStateOf(false)
//        }

        var sOperacional by remember {
            mutableStateOf("android")
        }

        var iconFavorited by remember {
            mutableStateOf(false)
        }

    // espaçando os componentes
        Spacer(modifier = Modifier.height(16.dp))
        TextField(
            value = nome,
            onValueChange = { novoValor ->
                //Log.i("teste", novoValor)

                nome = novoValor
            },
            keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
            label = {
                Text(text = "Nome e sobrenome")
            },
            placeholder = {
                Text(text = "Digite seu nome:")
            },
            // fica na frente
            leadingIcon = {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "icone pessoa",
                    tint = Color(143, 82, 168, 255)
                )
            }
        )
        Spacer(modifier = Modifier.height(12.dp))
        TextField(
            value = idade,
            onValueChange = { novoValor ->
                //Log.i("teste", novoValor)
                idade = novoValor
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = {
                Text(text = "idade")
            },
            //fica no fim
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Face,
                    contentDescription = "icone pessoa",
                    tint = Color(143, 82, 168, 255)
                )
            },
            //pintando o texto
            colors = TextFieldDefaults.colors(
                // Quando é clicado
                focusedTextColor = Color.Green,
                // quando fica fora de foco
                unfocusedTextColor = Color.Cyan,
                //cor no placeholder
                focusedLabelColor = Color.Magenta
            )
        )
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            // faz com que a linha ser unica, para o usuário não ficar clicando enter e travar
            singleLine = true,
            label = {
                Text(text = "Email")
            },
            placeholder = {
                Text(text = "Digite seu email")
            },
            shape = RoundedCornerShape(
                topStart = 15.dp,
                topEnd = 15.dp,
                bottomStart = 15.dp,
                bottomEnd = 15.dp
            ),

            colors = OutlinedTextFieldDefaults.colors(
                // Quando é clicado
                focusedTextColor = Color.Green,
                // quando fica fora de foco
                unfocusedTextColor = Color.Cyan,
                //cor no placeholder
                focusedLabelColor = Color.Magenta,
                focusedBorderColor = Color(116, 0, 232, 255),
                unfocusedBorderColor = Color.Black
            )

        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = jCompose,
                onCheckedChange = { jCompose = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    uncheckedColor = Color.Magenta
                )
            )
            Text(text = "Jetpack compose")

        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = xml,
                onCheckedChange = { xml = it },
                colors = CheckboxDefaults.colors(
                    checkedColor = Color.Green,
                    uncheckedColor = Color.Magenta
                )
            )
            Text(text = "XML")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // botão de opção
            RadioButton(
                selected = sOperacional == "ios",
                onClick = {
                    // faz com que a outra opção seja desmarcada
                   sOperacional = "ios"
                }
            )
            Text(text = "IOS")
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {


            RadioButton(
                selected = sOperacional == "android",
                onClick = {
                    sOperacional = "android"
                }
            )
            Text(text = "Android")
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {


            RadioButton(
                selected = sOperacional == "wf",
                onClick = {
                   sOperacional = "wf"
                }
            )
            Text(text = "Windows phone")
        }

        Row(modifier = Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround)
            {
                Button(
                    onClick = {
                        corFundo = Color.Cyan
                              },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.LightGray,
                        contentColor = Color.Black
                    ),
                    border = BorderStroke(width = 2.dp, Color(125, 44, 166, 255)),
                    shape = RoundedCornerShape( topStart = 10.dp, topEnd = 10.dp, bottomStart = 10.dp, bottomEnd = 10.dp)
                ) {
                    Text( text = "Clique aqui!")
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = "heart"
                    )
                }
                OutlinedButton(
                    onClick = {
                        corFundo = Color.Blue
                    }

                ) {
                    Text( text =  "Não, clique aqui")
                }
            }
        // icones clicaveis
        Row(modifier = Modifier
            .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            if (iconFavorited) {
                Icon(
                    modifier = Modifier
                        .size(40.dp)
                        // cria uma variavel, caso for clicado ele "preenche" o outro
                        .clickable{
                            iconFavorited = false},
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "favorite icon"
                )
            }else{
                Icon(
                    modifier = Modifier
                        .size(40.dp)
                        .clickable{
                            iconFavorited = true},
                    imageVector = Icons.Default.FavoriteBorder,
                    contentDescription = "favorite border icon"
                )
            }



        }
    }
}