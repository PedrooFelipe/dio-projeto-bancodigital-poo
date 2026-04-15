public class ContaPoupanca extends Conta {
    public ContaPoupanca(Cliente cliente, Banco banco) {
        super(cliente, banco);
    }
    @Override
    public String getTipoConta() {
        return "Conta Poupança";
    }
    @Override
    public void imprimirEstrato() {
        System.out.println("======== Extrato ========");
        System.out.println("Extrato da conta poupança");
        super.imprimirIfoComuns();
    }
}
