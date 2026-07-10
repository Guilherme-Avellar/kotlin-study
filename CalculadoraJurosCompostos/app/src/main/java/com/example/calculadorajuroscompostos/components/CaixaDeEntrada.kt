package com.example.calculadorajuroscompostos.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun CaixaDeEntrada(
    value: String,
    placeholder: String,
    label: String,
    modifier: Modifier,
    keyboardType: KeyboardType,
    atualizarValor: (String) -> Unit
    // recebe uma função anônima, segue o padão: (tipos de entrada) -> tipo de saída
    // - (String) → recebe um argumento do tipo String
    // - -> → "produz / retorna"
    // - Unit → equivalente ao void de Java/C, ou seja, não retorna nada.
) {
    OutlinedTextField(
        value = value,
        onValueChange = atualizarValor, // função passada sendo usada aqui.
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        placeholder = {
            Text(text = placeholder)
        },
        label = {
            Text(text = label)
        },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}