public class Moto extends Veiculo {
    // Atributo adicional privado
    private int cilindrada;

    // Construtor
    public Moto(String marca, String modelo, int ano, int cilindrada) {
        super(marca, modelo, ano);
        this.cilindrada = cilindrada;
    }

    // Getter para cilindrada
    public int getCilindrada() {
        return cilindrada;
    }

    // Setter para cilindrada
    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    // Implementação do método abstrato informacoesVeiculo()
    @Override
    public String informacoesVeiculo() {
        return String.format(
                "Tipo: Moto\n" +
                        "Marca: %s\n" +
                        "Modelo: %s\n" +
                        "Ano: %d\n" +
                        "Cilindrada: %d cc (Acesso via Getter)\n", // <--- A vírgula deve fechar a string aqui
                this.marca, this.modelo, this.getAno(), this.getCilindrada()
        );
    }
}
