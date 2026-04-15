public interface IConta {
    void consultarSaldo();
    void sacar(double valor);
    void depositar(double valor);
    void transferir(double valor, Conta contaDestino);
    void imprimirEstrato();
    String getTipoConta();
}
