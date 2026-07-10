package com.example.calculadorajuroscompostos.juros

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.calculadorajuroscompostos.calculos.calcularTaxaComposta
import com.example.calculadorajuroscompostos.calculos.calcularMontante

class JurosScreenViewModel: ViewModel() {

    // pares de variáveis para exibição na tela quando forem mudadas. Uma pode ser mudada a outra
    // é apenas para leitura, para manter o encapsulamento e passar pelo processo correto para
    // altera-las. A função .observeAsState() lá em jurosScreen.kt está sempre lendo a variável
    // pública. Precisa ser do tipo LiveData, pois é o tipo que é possível observar em tempo real.
    // Além dela guardar um valor, ela mantém uma lista de "interessados" e avisa automaticamente
    // quando o valor muda. É o coração da reatividade aqui, ela que fornece o .observeAsState().
    // Quando muda, o Compose redesenha automaticamente a parte da tela que usa capital. É isso que
    // faz o texto digitado aparecer no campo.
    private val _capital = MutableLiveData<String>()
    val capital: LiveData<String> = _capital

    private val _taxa = MutableLiveData<String>()
    val taxa: LiveData<String> = _taxa

    private val _tempo = MutableLiveData<String>()
    val tempo: LiveData<String> = _tempo

    private val _juros = MutableLiveData<Double>()
    val juros: LiveData<Double> = _juros

    private val _montante = MutableLiveData<Double>()
    val montante: LiveData<Double> = _montante

    fun onCapitalChanged(novoCapital: String) {
        _capital.value = novoCapital
    }

    fun onTaxaChanged(novaTaxa: String) {
        _taxa.value = novaTaxa
    }

    fun onTempoChanged(novoTempo: String) {
        _tempo.value = novoTempo
    }

    fun calcularTaxaCompostaViewModew() {
        _juros.value = calcularTaxaComposta(
            tempo = _tempo.value!!.toDouble(),
            taxa = _taxa.value!!.toDouble()
        )
    }

    fun calcularMontanteViewModel() {
        _montante.value = calcularMontante(
            capital = _capital.value!!.toDouble(),
            juros = _juros.value!!
        )
    }
}