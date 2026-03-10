public class Conta {
    public int numeroConta, agencia;
    public String nomeCliente;
    public float saldo;
    public boolean status;
    // método construtor
    public Conta(int numeroConta, int agencia, String nomeCliente){
        this.numeroConta = numeroConta;
        this.agencia = agencia;
        this.nomeCliente = nomeCliente;
        this.status = true;
        this.saldo = 0;
    }
    // deposito
    public void depositar(float valor){
        if (!this.status){
            System.out.println("Conta desativada! Não será possivel realizar o depósito.");
        }else{
            this.saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
        }
    }
    public void sacar(float valor){
        if (this.status && this.saldo >= valor){
            this.saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        }
        else{
            System.out.println("Saldo insuficiente!");
        }
    }
    public void encerrarConta(){
        if (this.saldo != 0){
            System.out.println("Será necessário sacar todo o valor presente na conta antes de fazer o encerramento.");
        }
        else{
            this.status = false;
        }
    }
    public String toString(){
        System.out.println("Número da conta " + this.numeroConta);
        System.out.println("Agência " + agencia);
        System.out.println("Cliente " + nomeCliente);
        System.out.println("Saldo atual " + this.saldo );
        System.out.println("Status da conta " + this.status);
        return "";
    }
}
