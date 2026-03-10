public class TestaConta {
    public static void main(String args[]){
        Conta c1 = new Conta(101,1,"João Silva");
        c1.depositar(500);
        c1.sacar(500);
        c1.encerrarConta();
        System.out.println(c1.toString());
        Conta c2 = new Conta(7425,123,"Maria Souza");
        c2.sacar(50);
    }
}
