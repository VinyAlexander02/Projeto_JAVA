public class testaAr {
    public static void main(String[] args) {
        // 1. Testando o Construtor com dados inválidos (LG tem 2 letras, marca pede 3)
        System.out.println("--- Criando Ar-Condicionado ---");
        ArCondicionado meuAr = new ArCondicionado("LG", "Dual Inverter", 22, true);

        // 2. Verificando o estado inicial (A marca deve estar nula ou com aviso)
        System.out.println("\nEstado Atual:");
        System.out.println(meuAr.toString());

        // 3. Corrigindo a Marca e testando limites de Temperatura
        System.out.println("\n--- Ajustando Dados ---");
        meuAr.setMarca("Samsung");
        meuAr.setTemperatura(45); // Deve exibir: "Temperatura fora da faixa"
        meuAr.setTemperatura(20); // Deve aceitar normalmente

        System.out.println(meuAr.toString());

        // 4. O Grande Teste: Modo Turbo
        // Como o compressor é aleatório, vamos tentar 3 vezes para ver o comportamento
        System.out.println("\n--- Tentativa 1: Ativando Modo Turbo ---");
        meuAr.ativarModoTurbo();
        System.out.println(meuAr.toString());

        System.out.println("\n--- Tentativa 2: Ativando Modo Turbo ---");
        meuAr.setTemperatura(25); // Voltando para testar de novo
        meuAr.ativarModoTurbo();
        System.out.println(meuAr.toString());
    }
}