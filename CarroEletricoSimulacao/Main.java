public class Main {
    public static void main(String[] args) {
        System.out.println("=== Iniciando Simulação do Carro Elétrico ===");
        CarroEletrico meuCarro = new CarroEletrico("Tesla Model 3");
        
        System.out.println("Modelo: " + meuCarro.getModelo());
        System.out.println("Velocidade Inicial: " + meuCarro.getVelocidadeAtual() + " km/h");
        System.out.println("Bateria Inicial: " + meuCarro.getCargaBateria() + "%");
        System.out.println();

        // 1. Acelerar até o limite de velocidade (120 km/h)
        System.out.println("--- Testando Aceleração até o Limite ---");
        for (int i = 0; i < 7; i++) {
            meuCarro.acelerar();
        }
        System.out.println();

        // 2. Tentar carregar em movimento (Deve dar erro)
        System.out.println("--- Testando Carregamento em Movimento ---");
        meuCarro.carregarBateria();
        System.out.println();

        // 3. Frear o carro até parar totalmente
        System.out.println("--- Testando Frenagem até Parar ---");
        for (int i = 0; i < 7; i++) {
            meuCarro.frear();
        }
        System.out.println();

        // 4. Carregar o carro parado (Deve funcionar)
        System.out.println("--- Testando Carregamento Parado ---");
        meuCarro.carregarBateria();
        System.out.println();

        // 5. Simular consumo de bateria severo (forçando acelerações e frenagens para descarregar)
        System.out.println("--- Testando Descarregamento da Bateria ---");
        while (meuCarro.getCargaBateria() > 0) {
            meuCarro.acelerar();
            meuCarro.frear();
        }
        
        // Tentar acelerar com bateria vazia
        System.out.println("\n--- Tentando Acelerar Sem Bateria ---");
        meuCarro.acelerar();
    }
}
