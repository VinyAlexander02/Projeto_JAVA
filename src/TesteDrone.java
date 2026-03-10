public class TesteDrone {
    public static void main(String[] args) {
        // 1. Testando drone com bateria baixa
        System.out.println("--- TESTE 1: Bateria Baixa ---");
        Drone drone1 = new Drone("DRN-01", 0, 10, false);
        drone1.decolar(); // Deve barrar pela bateria (10%)

        System.out.println("\n--- TESTE 2: Voo Normal ---");
        // 2. Criando um drone pronto para voar
        Drone meuDrone = new Drone("SKY-99", 0, 100, false);

        // Tentativa de decolagem (lembre-se: motores dependem da sorte!)
        meuDrone.decolar();

        // 3. Testando subida e o limite do SETTER
        System.out.println("\n--- Testando Subida ---");
        meuDrone.subir(50); // Vai para 52m (2m da decolagem + 50m)
        meuDrone.subir(80); // Tenta ir para 132m (Deve dar erro de altura!)

        // 4. Testando descida
        System.out.println("\n--- Testando Descida ---");
        meuDrone.descer(20);
        meuDrone.descer(100); // Tenta ficar com altura negativa (Deve barrar!)

        // 5. Testando o toString (Dica: você esqueceu de criar ele no seu código!)
        // Adicione o método toString na sua classe Drone para ver o estado final.
    }
}