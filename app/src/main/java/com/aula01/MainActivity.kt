package com.aula01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.Color
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            val navController = rememberNavController()

            NavHost(
                navController = navController,
                startDestination = "formulario"
            ) {

                composable("formulario") {
                    TelaFormulario(navController)
                }

                composable("mosaico") {
                    TelaMosaico(navController)
                }

                composable("categoria") {
                    TelaCategoria(navController)
                }

                composable("login") {
                    TelaLogin(navController)
                }

            }
        }
    }
}

@Composable
fun TelaFormulario(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        Text(
            text = "Formulário",
            style = MaterialTheme.typography.headlineMedium
        )

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("Título") },
            modifier = Modifier.fillMaxWidth()
        )

        Text("Status")

        Row { RadioButton(false, {}); Text("Ruim") }
        Row { RadioButton(false, {}); Text("Razoável") }
        Row { RadioButton(false, {}); Text("Bom") }

        Text("Prioridade")

        Row { RadioButton(false, {}); Text("Baixa") }
        Row { RadioButton(false, {}); Text("Média") }
        Row { RadioButton(false, {}); Text("Alta") }

        Button(onClick = {}) {
            Text("Selecionar Data")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(onClick = {}) { Text("Cancelar") }
            Button(onClick = {}) { Text("Reset") }
            Button(onClick = {}) { Text("Submit") }

        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(onClick = {}) {
                Text("Anterior")
            }

            Button(onClick = {
                navController.navigate("mosaico")
            }) {
                Text("Próxima")
            }

        }

    }
}

@Composable
fun TelaMosaico(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
            .verticalScroll(rememberScrollState())
    ) {

        Text(
            text = "Mosaico de Imagens",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Row {

            Image(
                painter = painterResource(id = R.drawable.img1),
                contentDescription = "img1",
                modifier = Modifier.weight(1f)
            )

            Image(
                painter = painterResource(id = R.drawable.img2),
                contentDescription = "img2",
                modifier = Modifier.weight(1f)
            )

        }

        Row {

            Image(
                painter = painterResource(id = R.drawable.img3),
                contentDescription = "img3",
                modifier = Modifier.weight(1f)
            )

            Image(
                painter = painterResource(id = R.drawable.img4),
                contentDescription = "img4",
                modifier = Modifier.weight(1f)
            )

        }

        Spacer(modifier = Modifier.height(20.dp))

        Image(
            painter = painterResource(id = R.drawable.img5),
            contentDescription = "img5",
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(onClick = {
                navController.popBackStack()
            }) {
                Text("Anterior")
            }

            Button(onClick = {
                navController.navigate("categoria")
            }) {
                Text("Próxima")
            }

        }

    }
}

@Composable
fun TelaCategoria(navController: NavHostController) {

    val xboxGreen = Color(0xFF107C10)

    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        Row(modifier = Modifier.weight(1f)) {

            CategoriaItem(Icons.Default.Face, "Woman", xboxGreen, Modifier.weight(1f))
            CategoriaItem(Icons.Default.Person, "Man", xboxGreen, Modifier.weight(1f))
        }

        Row(modifier = Modifier.weight(1f)) {

            CategoriaItem(Icons.Default.Face, "Baby", xboxGreen, Modifier.weight(1f))
            CategoriaItem(Icons.Default.Place, "Travel", xboxGreen, Modifier.weight(1f))
        }

        Row(modifier = Modifier.weight(1f)) {

            CategoriaItem(Icons.Default.School, "Tech", xboxGreen, Modifier.weight(1f))
            CategoriaItem(Icons.Default.Favorite, "Food & Drink", xboxGreen, Modifier.weight(1f))
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Button(onClick = { navController.popBackStack() }) {
                Text("Anterior")
            }

            Button(onClick = { navController.navigate("login") }) {
                Text("Próxima")
            }

        }
    }
}

@Composable
fun CategoriaItem(
    icon: ImageVector,
    titulo: String,
    cor: Color,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(2.dp)
            .background(cor),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Icon(
                imageVector = icon,
                contentDescription = titulo,
                tint = Color.White,
                modifier = Modifier.size(60.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = titulo,
                color = Color.White,
                style = MaterialTheme.typography.titleMedium
            )
        }
    }
}

@Composable
fun TelaLogin(navController: NavHostController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(30.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        Image(
            painter = painterResource(id = R.drawable.whatsapplogo),
            contentDescription = "Logo",
            modifier = Modifier.size(120.dp)
        )

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            Button(onClick = {}, modifier = Modifier.weight(1f)) {
                Text("Sign in with Facebook")
            }

            Button(onClick = {}, modifier = Modifier.weight(1f)) {
                Text("Sign in Linkedin")
            }

        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("or")

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = "",
            onValueChange = {},
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(25.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(15.dp))

        TextButton(onClick = {}) {
            Text("I've forgotten my password?")
        }

    }
}