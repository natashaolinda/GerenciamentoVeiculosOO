public abstract class Veiculo {
    // Atributos públicos (acessíveis diretamente)
    public String marca;
    public String modelo;

    // Atributo privado (acessível apenas por getters e setters)
    private int ano;

    // Construtor para inicializar atributos básicos
    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Método abstrato: Deve ser implementado por todas as classes filhas
    public abstract String informacoesVeiculo();

    // Método de Acesso (Getter) para o atributo 'ano'
    public int getAno() {
        return ano;
    }

    // Método de Acesso (Setter) para o atributo 'ano'
    public void setAno(int ano) {
        // Exemplo simples de validação (opcional, mas boa prática)
        if (ano > 1886) {
            this.ano = ano;
        } else {
            System.out.println("Ano inválido. O ano não foi alterado.");
        }
    }
}
