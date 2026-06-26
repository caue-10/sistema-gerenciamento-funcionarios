import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Empresa empresa = new Empresa();

        int opcao;

        do {

            System.out.println("\n===============================");
            System.out.println(" SISTEMA DE FUNCIONÁRIOS");
            System.out.println("===============================");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar funcionários");
            System.out.println("3 - Buscar funcionário");
            System.out.println("4 - Atualizar salário");
            System.out.println("5 - Dar aumento");
            System.out.println("6 - Remover funcionário");
            System.out.println("7 - Funcionário com maior salário");
            System.out.println("8 - Média salarial");
            System.out.println("0 - Sair");
            System.out.print("\nEscolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("\n===== CADASTRO DE FUNCIONÁRIO =====");

                    System.out.print("Matrícula: ");
                    int matricula = scanner.nextInt();
                    scanner.nextLine();

                    if (empresa.buscarFuncionarioPorMatricula(matricula) != null) {
                        System.out.println("Já existe um funcionário com essa matrícula.");
                        break;
                    }

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();

                    System.out.print("Salário: ");
                    double salario = scanner.nextDouble();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();

                    Funcionario funcionario = new Funcionario(
                            matricula,
                            nome,
                            cargo,
                            salario,
                            idade
                    );

                    empresa.cadastrarFuncionario(funcionario);

                    break;

                case 2:

                    empresa.listarFuncionarios();

                    break;

                case 3:

                    System.out.print("Digite a matrícula: ");
                    matricula = scanner.nextInt();

                    Funcionario encontrado =
                            empresa.buscarFuncionarioPorMatricula(matricula);

                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 4:

                    System.out.print("Matrícula: ");
                    matricula = scanner.nextInt();

                    System.out.print("Novo salário: ");
                    double novoSalario = scanner.nextDouble();

                    if (empresa.atualizarSalario(matricula, novoSalario)) {
                        System.out.println("Salário atualizado com sucesso.");
                    } else {
                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 5:

                    System.out.print("Matrícula: ");
                    matricula = scanner.nextInt();

                    System.out.print("Percentual de aumento: ");
                    double porcentagem = scanner.nextDouble();

                    if (empresa.darAumento(matricula, porcentagem)) {
                        System.out.println("Aumento aplicado com sucesso.");
                    } else {
                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 6:

                    System.out.print("Matrícula: ");
                    matricula = scanner.nextInt();

                    if (empresa.removerFuncionario(matricula)) {
                        System.out.println("Funcionário removido.");
                    } else {
                        System.out.println("Funcionário não encontrado.");
                    }

                    break;

                case 7:

                    Funcionario maior = empresa.funcionarioMaiorSalario();

                    if (maior != null) {
                        System.out.println(maior);
                    } else {
                        System.out.println("Nenhum funcionário cadastrado.");
                    }

                    break;

                case 8:

                    System.out.printf("Média salarial: R$ %.2f%n",
                            empresa.calcularMediaSalarial());

                    break;

                case 0:

                    System.out.println("Encerrando sistema...");

                    break;

                default:

                    System.out.println("Opção inválida.");

            }

        } while (opcao != 0);

        scanner.close();
    }
}