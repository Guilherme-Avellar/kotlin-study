package com.example.calculadorajuroscompostos.juros

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calculadorajuroscompostos.calculos.calcularMontante
import com.example.calculadorajuroscompostos.calculos.calcularTaxaComposta
import com.example.calculadorajuroscompostos.components.CaixaDeEntrada
import com.example.calculadorajuroscompostos.components.CardResultado


@Composable
fun JurosScreen(jurosScreenViewModel: JurosScreenViewModel) {

    //jeito antigo: var capital by remember { mutableStateOf("") }
    val capital by jurosScreenViewModel.capital.observeAsState(initial = "")
    val taxa by jurosScreenViewModel.taxa.observeAsState(initial = "")
    val tempo by jurosScreenViewModel.tempo.observeAsState(initial = "")
    val juros by jurosScreenViewModel.juros.observeAsState(initial = 0.0)
    val montante by jurosScreenViewModel.montante.observeAsState(initial = 0.0)

    Box(
        modifier = Modifier.padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column() {
            Text(
                text = "Calculadora de Juros Compostos",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 20.sp,
                color = Color.Red,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(32.dp))

            // Formulário para entrada de dados
            Card(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Dados para o cálculo",
                        fontWeight = FontWeight.Bold
                    )

                    // Caixas de entrada da aplicação
                    CaixaDeEntrada(
                        value = capital,
                        placeholder = "Qual o valor inicial?",
                        label = "Valor inicial",
                        modifier = Modifier,
                        keyboardType = KeyboardType.Decimal,
                        atualizarValor = {
                            jurosScreenViewModel.onCapitalChanged(it)
                        }
                        // passa uma função anônima para o parâmetro atualizarValor. "it" é uma
                        // abreviação de lâmbda, usado quando só se possui um parâmetro a ser
                        // passado, nesse caso é o texto que está sendo digitado, sem o it ficaria
                        // algo como:
                        // atualizarValor = { novoTexto ->
                        //     jurosScreenViewModel.onCapitalChanged(novoTexto)
                        // }
                    )
                    CaixaDeEntrada(
                        value = taxa,
                        placeholder = "Qual a taxa de juros por mês?",
                        label = "Taxa de juros por mês",
                        modifier = Modifier,
                        keyboardType = KeyboardType.Decimal,
                        atualizarValor = {
                            jurosScreenViewModel.onTaxaChanged(it)
                        }
                    )
                    CaixaDeEntrada(
                        value = tempo,
                        placeholder = "Qual o tempo em meses?",
                        label = "Período em meses",
                        modifier = Modifier,
                        keyboardType = KeyboardType.Decimal,
                        atualizarValor = {
                            jurosScreenViewModel.onTempoChanged(it)
                        }
                    )
                    Button(
                        onClick = {
                            jurosScreenViewModel.calcularTaxaCompostaViewModew()
                            jurosScreenViewModel.calcularMontanteViewModel()
                        },
                        modifier = Modifier.fillMaxWidth().padding(top = 32.dp)
                    ) {
                        Text(text = "CALCULAR")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            // Resultado da aplicação
            CardResultado(juros = juros, montante = montante)
        }
    }
}
