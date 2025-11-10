public class Carro extends Veiculo {
    // Atributo adicional público
    public int numeroPortas;

    // Construtor
    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    // Implementação do método abstrato informacoesVeiculo()
    @Override
    public String informacoesVeiculo() {
        // Uso de super.getAno() para acessar o atributo privado 'ano' da classe pai
        return String.format(
                "Tipo: Carro\n" +
                        "Marca: %s\n" +
                        "Modelo: %s\n" +
                        "Ano: %d (Acesso via Getter)\n" +
                        "Portas: %d\n", // <--- Vírgula aqui
                this.marca, this.modelo, super.getAno(), this.numeroPortas
        );
    }
}
