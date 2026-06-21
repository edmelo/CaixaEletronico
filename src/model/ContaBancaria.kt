class ContaBancaria(
    val numeroDaConta: String,
    var saldo: Double
) {
    fun depositar(valor: Double) {
        // A lógica do depósito entra aqui
        saldo += valor
    }
    fun sacar(valor: Double) {
        // A lógica do saque entra aqui
        if (valor > 0 && valor <= saldo) {
            saldo -= valor
        } else {
            println("Saldo insuficiente para saque.")
        }
    }
}
