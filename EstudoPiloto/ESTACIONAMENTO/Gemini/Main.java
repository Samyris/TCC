public class Main {
    public static void main(String[] args) {
        Estacionamento meuEstacionamento = new Estacionamento();

        // 1. Cadastrar vagas
        meuEstacionamento.configurarCapacidade(3);

        // 2. Estacionar veículos
        meuEstacionamento.estacionar(new Veiculo("ABC-1234", "Fusca"));
        meuEstacionamento.estacionar(new Veiculo("XYZ-9999", "Civic"));

        // 3. Verificar disponibilidade
        System.out.println("Vagas restantes: " + meuEstacionamento.getVagasDisponiveis());

        // 4. Remover e testar novamente
        meuEstacionamento.removerVeiculo("ABC-1234");
        System.out.println("Vagas após saída: " + meuEstacionamento.getVagasDisponiveis());
    }
}