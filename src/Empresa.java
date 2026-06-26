import java.util.ArrayList;

public class Empresa {

    private ArrayList<Funcionario> funcionarios;

    public Empresa() {
        funcionarios = new ArrayList<>();
    }

    // Cadastrar funcionário
    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarios.add(funcionario);
        System.out.println("Funcionário cadastrado com sucesso!");
    }

    // Listar funcionários
    public void listarFuncionarios() {

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        System.out.println("\n===== LISTA DE FUNCIONÁRIOS =====");

        for (Funcionario funcionario : funcionarios) {
            System.out.println(funcionario);
            System.out.println("-----------------------------");
        }
    }

    // Buscar funcionário pela matrícula
    public Funcionario buscarFuncionarioPorMatricula(int matricula) {

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getMatricula() == matricula) {
                return funcionario;
            }

        }

        return null;
    }

    // Remover funcionário
    public boolean removerFuncionario(int matricula) {

        Funcionario funcionario = buscarFuncionarioPorMatricula(matricula);

        if (funcionario != null) {
            funcionarios.remove(funcionario);
            return true;
        }

        return false;
    }

    // Atualizar salário
    public boolean atualizarSalario(int matricula, double novoSalario) {

        Funcionario funcionario = buscarFuncionarioPorMatricula(matricula);

        if (funcionario != null) {
            funcionario.setSalario(novoSalario);
            return true;
        }

        return false;
    }

    // Dar aumento
    public boolean darAumento(int matricula, double porcentagem) {

        Funcionario funcionario = buscarFuncionarioPorMatricula(matricula);

        if (funcionario != null) {

            double novoSalario = funcionario.getSalario()
                    + (funcionario.getSalario() * porcentagem / 100);

            funcionario.setSalario(novoSalario);

            return true;
        }

        return false;
    }

    // Média salarial
    public double calcularMediaSalarial() {

        if (funcionarios.isEmpty()) {
            return 0;
        }

        double soma = 0;

        for (Funcionario funcionario : funcionarios) {
            soma += funcionario.getSalario();
        }

        return soma / funcionarios.size();
    }

    // Funcionário com maior salário
    public Funcionario funcionarioMaiorSalario() {

        if (funcionarios.isEmpty()) {
            return null;
        }

        Funcionario maior = funcionarios.get(0);

        for (Funcionario funcionario : funcionarios) {

            if (funcionario.getSalario() > maior.getSalario()) {
                maior = funcionario;
            }

        }

        return maior;
    }
}