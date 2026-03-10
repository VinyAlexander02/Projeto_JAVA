public class TestaPlacar {
    public static void main(String[] args) {
        // 1. Criando a partida
        Placar jogo = new Placar("Lakers", "Bulls");

        System.out.println("--- INÍCIO DO JOGO ---");
        System.out.println(jogo.toString());

        // 2. Testando pontos no 1º Quarto
        System.out.println("\n--- 1º Quarto ---");
        jogo.registrarPonto("casa", 3);       // Cesta de 3 do Lakers
        jogo.registrarPonto("visitante", 2);  // Cesta de 2 do Bulls
        jogo.registrarPonto("casa", 1);       // Lance livre do Lakers
        System.out.println(jogo.toString());

        // 3. Testando a proteção de pontos (Tentando roubar!)
        System.out.println("\n--- Tentando marcar 5 pontos de uma vez ---");
        jogo.registrarPonto("casa", 5); // Deve dar "Pontuação inválida"

        // 4. Testando a passagem de quartos
        System.out.println("\n--- Avançando o tempo ---");
        jogo.proximmoQuarto(); // Vai para o 2º (Atenção ao nome com dois 'm' que você usou!)
        System.out.println(jogo.toString());

        // 5. Testando o final do jogo
        jogo.proximmoQuarto(); // 3º Quarto
        jogo.proximmoQuarto(); // 4º Quarto
        System.out.println("\n--- Tentando passar do 4º Quarto ---");
        jogo.proximmoQuarto(); // Deve dizer que o jogo terminou

        System.out.println("\n--- PLACAR FINAL ---");
        System.out.println(jogo.toString());
    }
}