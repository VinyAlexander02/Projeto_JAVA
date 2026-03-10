public class Main {
    public static void main(String[] args) {
        // 1. Criando um objeto (Instanciando a classe)
        Streaming meuPerfil = new Streaming("Lucas", "Premium");

        // 2. Testando o toString (Verificando se os dados iniciais estão certos)
        System.out.println("--- Dados Iniciais ---");
        System.out.println(meuPerfil.toString());

        // 3. Testando o método assistirFilme (Deve funcionar, pois inicia Ativo)
        System.out.println("\n--- Testando Assistir ---");
        meuPerfil.assistirFilme("Interestelar");

        // 4. Testando o cancelamento
        System.out.println("\n--- Cancelando Assinatura ---");
        meuPerfil.cancelarAssinatura();

        // 5. Tentando assistir com a conta suspensa (Aqui seu código deve bloquear!)
        System.out.println("\n--- Tentando Assistir após cancelar ---");
        meuPerfil.assistirFilme("O Poderoso Chefão");

        // 6. Verificando o status final no toString
        System.out.println("\n--- Status Final ---");
        System.out.println(meuPerfil.toString());
    }
}
