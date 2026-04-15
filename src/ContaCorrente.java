public class ContaCorrente  extends Conta{
    public ContaCorrente(Cliente cliente, Banco banco) {
        super(cliente, banco);
    }
    @Override
    public String getTipoConta() {
        return "Conta Corrente";
    }
    @Override
    public void imprimirEstrato() {
        System.out.println("======== Extrato ========");
        System.out.println("Extrato conta corrente");
        super.imprimirIfoComuns();

    }
}
