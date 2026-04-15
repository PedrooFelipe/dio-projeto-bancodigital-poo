import java.util.ArrayList;

public class Main {
    static void main() {
        Cliente cliente1 = new Cliente();
        Banco banco = new Banco();
        banco.setContas(new ArrayList<>());
        cliente1.setNome("Pedro");
        cliente1.setSex('M');
        banco.setNome("Bradesco");
        Cliente cliente2 = new Cliente();
        Banco banco1 = new Banco();
        banco1.setContas(new ArrayList<>());
        cliente2.setNome("Vitoria");
        cliente2.setSex('F');
        banco1.setNome("BRB");
        Conta contaC = new ContaCorrente(cliente1, banco);
        Conta contaP = new ContaPoupanca(cliente1, banco);
        Conta contaC1 = new ContaCorrente(cliente2, banco1);
        Conta contaP1 = new ContaPoupanca(cliente2, banco1);
        banco1.adicionarConta(contaC1);
        banco1.adicionarConta(contaP1);
        banco.adicionarConta(contaC);
        banco.adicionarConta(contaP);
        banco1.exibirClientes();
        banco.exibirClientes();
    }
}