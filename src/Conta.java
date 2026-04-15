import lombok.*;

public abstract class Conta implements IConta{
    private static int AGENCIA_PADRAO = 1;
    private static int SEQUENCIAL = 1;

    @Getter
    @Setter
    protected int numero;
    @Getter
    @Setter
    protected int agencia;
    @Getter
    protected double saldo;
    @Getter
    @Setter
    private Cliente cliente;

    @Getter
    @Setter
    private Banco banco;

    public Conta(Cliente cliente, Banco banco) {
        this.agencia = Conta.AGENCIA_PADRAO;
        this.numero = SEQUENCIAL++;
        this.cliente = cliente;
        this.banco = banco;
    }


    public void sacar(double valor){
        if(valor <= 0 || this.saldo <= 0){
            System.out.println("Impossivel sacar esse valor.");
        }else if (valor > this.saldo){
            System.out.println("Saldo insuficiente");
        }else{
            this.saldo -= valor;
        }
    }
    public void depositar(double valor){
        if(valor <= 0){
            System.out.println("Impossivel fazer o deposito");
        }else{
            this.saldo += valor;
        }
    }
    public void transferir(double valor, Conta contaDestino){
        if(valor > saldo || valor <= 0){
            System.out.println("Impossivel fazer a transferencia");
        }else{
            this.sacar(valor);
            contaDestino.depositar(valor);
        }

    }

    protected void imprimirIfoComuns(){
        System.out.println("===== Imformações =====");
        System.out.printf("Titular: %s %n", this.cliente.getNome());
        System.out.printf("Sexo: %s %n", this.cliente.getSex());
        System.out.printf("Banco: %s %n", this.banco.getNome());
        System.out.printf("Agencia: %d %n", this.agencia);
        System.out.printf("Numero: %d %n", this.numero);
        System.out.printf("Saldo: %.2f %n", this.saldo);
        consultarSaldo();
    }
    public void consultarSaldo(){
        System.out.println("Seu saldo é de R$" + this.saldo + " reais.");
    }
}
