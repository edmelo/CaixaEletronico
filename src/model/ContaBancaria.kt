class ContaBancaria(
    val numeroDaConta: String,
    var saldo: Double
) {
    fun depositar(valor: Double) {
        // A lógica do depósito entra aqui
        saldo += valor
    }
}
