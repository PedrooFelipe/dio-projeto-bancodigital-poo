import lombok.*;

import java.util.List;
public class Banco {
    @Getter
    @Setter
    public String nome;
    @Getter
    @Setter
    private List<Conta> contas;
    public void adicionarConta(Conta conta){
        getContas().add(conta);
    }
    public void exibirClientes() {
        System.out.println("=== Lista de Clientes do Banco " + this.nome + " ===");
        for (Conta conta : contas) {
            System.out.println("Cliente: " + conta.getCliente().getNome());
            System.out.println("Conta: " + conta.getTipoConta());
        }
    }
}
