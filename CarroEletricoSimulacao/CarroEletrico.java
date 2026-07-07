public class CarroEletrico {
    private String modelo;
    private int velocidadeAtual;
    private int cargaBateria;

    public CarroEletrico(String modelo) {
        this.modelo = modelo;
        this.velocidadeAtual = 0;
        this.cargaBateria = 100;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocidadeAtual() {
        return velocidadeAtual;
    }

    public int getCargaBateria() {
        return cargaBateria;
    }

    public void acelerar() {
        if (cargaBateria <= 0) {
            System.out.println("Erro: Não é possível acelerar. Bateria descarregada (0%)!");
            return;
        }
        if (velocidadeAtual >= 120) {
            System.out.println("Erro: Não é possível acelerar. Velocidade máxima de 120 km/h atingida!");
            return;
        }
        
        velocidadeAtual += 20;
        cargaBateria -= 5;
        if (cargaBateria < 0) cargaBateria = 0;
        System.out.println("Acelerando... Velocidade: " + velocidadeAtual + " km/h | Bateria: " + cargaBateria + "%");
    }

    public void frear() {
        if (velocidadeAtual <= 0) {
            System.out.println("Erro: O carro já está totalmente parado.");
            return;
        }
        velocidadeAtual -= 20;
        if (velocidadeAtual < 0) velocidadeAtual = 0;
        System.out.println("Freando... Velocidade: " + velocidadeAtual + " km/h");
    }

    public void carregarBateria() {
        if (velocidadeAtual > 0) {
            System.out.println("Erro: Não é possível carregar a bateria com o carro em movimento!");
            return;
        }
        cargaBateria = 100;
        System.out.println("Bateria recarregada com sucesso para 100%!");
    }
}
