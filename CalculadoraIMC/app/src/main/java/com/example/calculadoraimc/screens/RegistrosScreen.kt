package com.example.calculadoraimc.screens

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadoraimc.database.repository.RegistroRepository
import com.example.calculadoraimc.model.Registro

@Composable
fun RegistrosScreen( navController: NavController ) {

    var medicao = remember {
        mutableStateOf("")
    }

    var dataMedicao = remember {
        mutableStateOf("")
    }

    var ok = remember {
        mutableStateOf(false)
    }

    // Para pegar o contexto atual desse arquivo
    val context = LocalContext.current
    // só funciona em funções anotadas como @Composable
    // Criando uma isntância do repositório para persistência de dados
    val registroRepository = RegistroRepository(context)

    var listaRegistrosState = remember {
        mutableStateOf(registroRepository.listarRegistros())
    }

    Column {
        Formulario(
            medicao = medicao.value,
            dataMedicao = dataMedicao.value,
            isOk = ok.value,
            onMedicaoChange = {
                medicao.value = it
            },
            onDataChange = {
                dataMedicao.value = it
            },
            onOkChange ={
                ok.value = it
            },
            atualizar = {
                listaRegistrosState.value = registroRepository.listarRegistros()
            }
        )
        RegistroList(
            listaRegistrosState,
            atualizar = {
                listaRegistrosState.value = registroRepository.listarRegistros()
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Formulario(
    medicao: String,
    dataMedicao: String,
    isOk: Boolean,
    onMedicaoChange: (String) -> Unit,
    onDataChange: (String) -> Unit,
    onOkChange: (Boolean) -> Unit,
    atualizar: () -> Unit
) {
    val context = LocalContext.current
    val registroRepository = RegistroRepository(context)

    Column(
        modifier = Modifier.padding(16.dp)
    ) {
        Text(
            text = "Registros da Calculadora",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(
                0xFFE91E63
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = medicao,
            onValueChange = { onMedicaoChange(it) },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "Número medido pela calculadora")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Text,
                capitalization = KeyboardCapitalization.Words
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
            value = dataMedicao,
            onValueChange = { onDataChange(it) },
            modifier = Modifier.fillMaxWidth(),
            label = {
                Text(text = "Data de quando foi medido")
            },
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Phone
            )
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Checkbox(checked = isOk, onCheckedChange = {
                onOkChange(it)
            })
            Text(text = "Ok")
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                val registro = Registro(
                    id = 0, // esse id é simbólico. É substituido pelo auto-generate do banco
                    medicao = medicao,
                    dataMedicao = dataMedicao,
                    isOk = isOk
                )
                // salvando no banco
                registroRepository.salvar(registro)

                atualizar()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "CADASTAR",
                modifier = Modifier.padding(8.dp)
            )
        }
    }
}

@Composable
fun RegistroList(
    listaRegistros: MutableState<List<Registro>>,
    atualizar: () -> Unit
) {
    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)
        .verticalScroll(rememberScrollState())
    ) {
        for (registro in listaRegistros.value){
            RegistroCard(registro, atualizar)
            Spacer(modifier = Modifier.height(4.dp))
        }
    }
}

@Composable
fun RegistroCard(registro: Registro, atualizar: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = Color.LightGray
        )
    ) {
        val context = LocalContext.current
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier
                .padding(8.dp)
                .weight(2f)) {
                Text(
                    text = "Medição IMC: ${registro.medicao}",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = registro.dataMedicao,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (registro.isOk) "Ok" else "Atenção!!",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            IconButton(onClick = {
                val registroRepository = RegistroRepository(context = context)
                registroRepository.excluir(registro)
                atualizar()
            }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = ""
                )
            }
        }
    }
}