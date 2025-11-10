public class Main {
    public static void main(String[] args) {
        // 1. Instanciando um objeto Carro
        Carro meuCarro = new Carro("Toyota", "Corolla", 2022, 4);

        // 2. Instanciando um objeto Moto
        Moto minhaMoto = new Moto("Honda", "CB 500F", 2023, 500);

        // --- Demonstração de Métodos de Acesso (Setters e Getters) ---

        // Acessando e modificando atributos públicos diretamente
        meuCarro.marca = "Toyota (Modificado)";

        // Acessando e modificando atributo privado 'ano' via Setter
        minhaMoto.setAno(2020);

        // Acessando e modificando atributo privado 'cilindrada' via Setter
        minhaMoto.setCilindrada(600);

        // --- Impressão dos Resultados ---

        System.out.println("=====================================");
        System.out.println("   Sistema de Gerenciamento de Veículos");
        System.out.println("=====================================");

        // Imprimindo informações do Carro
        System.out.println("\n--- DETALHES DO CARRO ---");
        System.out.println(meuCarro.informacoesVeiculo());

        // Imprimindo informações da Moto
        System.out.println("--- DETALHES DA MOTO ---");
        System.out.println(minhaMoto.informacoesVeiculo());

        // Demonstração do Getter do Carro
        System.out.println("Ano do Carro (Getter): " + meuCarro.getAno());
        System.out.println("=====================================");
    }
} // Fecha a classe Main

