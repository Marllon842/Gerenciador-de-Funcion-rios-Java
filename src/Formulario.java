import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Formulario {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random aleatorio = new Random();
        ArrayList<Funcionario> funcionarios = new ArrayList<>();
        boolean opcao = true;

        while (opcao) {

            System.out.println("\n=== Gerenciador de Clientes ===");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Listar todos");
            System.out.println("3 - Buscar por ID");
            System.out.println("4 - Atualizar funcionário");
            System.out.println("5 - Remover funcionário");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            int escolha = input.nextInt();
            input.nextLine();

            switch (escolha) {

                case 1: {
                    System.out.println("Digite o nome: ");
                    String nome = input.nextLine();

                    int id = 10000 + aleatorio.nextInt(90000);
                    System.out.println("Olá " + nome + " Seu ID é " + id);

                    System.out.println("Digite o seu cargo: ");
                    String cargo = input.nextLine();

                    System.out.println("Digite o seu salario: ");
                    double salario = input.nextDouble();
                    input.nextLine();

                    Funcionario novoFuncionario = new Funcionario(id, nome, cargo, salario);
                    funcionarios.add(novoFuncionario);

                    System.out.println("Funcionario cadastrado com sucesso!");
                    break;
                }

                case 2: {
                    System.out.println("Lista de Funcionarios");
                    for (Funcionario f : funcionarios) {
                        System.out.println(f);
                    }
                    break;
                }

                case 3: {
                    System.out.println("Digite o ID do Funcionario: ");
                    int Buscarid = input.nextInt();
                    boolean buscar = false;

                    for (Funcionario f : funcionarios) {
                        if (f.getId() == Buscarid) {
                            buscar = true;
                            System.out.println(f);
                            break;
                        }
                    }
                    if (!buscar) {
                        System.out.println("Funcionario não encontrado!");
                    }
                    break;
                }

                case 4: {
                    System.out.println("Digite o ID do Funcionario: ");
                    int atualizar_id = input.nextInt();
                    boolean atualizar = false;

                    for (Funcionario f : funcionarios) {
                        if (f.getId() == atualizar_id) {
                            atualizar = true;
                            System.out.println("Funcionario encontrado. O que deseja atualizar?");
                            boolean opcao_atualizar = true;

                            while (opcao_atualizar) {
                                System.out.println("1 - cargo");
                                System.out.println("2 - salario");
                                System.out.println("3 - todos");
                                System.out.println("4 - sair");

                                int op = input.nextInt();

                                switch (op) {
                                    case 1: {
                                        input.nextLine();
                                        System.out.print("Digite o novo cargo: ");
                                        String novoCargo = input.nextLine();
                                        f.setCargo(novoCargo);
                                        System.out.println("Cargo atualizado com sucesso!");
                                        System.out.println(f);
                                        break;
                                    }
                                    case 2: {
                                        System.out.print("Digite o novo salário: ");
                                        double novoSalario = input.nextDouble();
                                        f.setSalario(novoSalario);
                                        System.out.println("Salário atualizado com sucesso!");
                                        System.out.println(f);
                                        break;
                                    }
                                    case 3: {
                                        input.nextLine();
                                        System.out.print("Digite o novo cargo: ");
                                        String novoCargo = input.nextLine();
                                        System.out.print("Digite o novo salário: ");
                                        double novoSalario = input.nextDouble();
                                        f.setCargo(novoCargo);
                                        f.setSalario(novoSalario);
                                        System.out.println("Dados atualizados com sucesso!");
                                        System.out.println(f);
                                        break;
                                    }
                                    case 4: {
                                        opcao_atualizar = false;
                                        break;
                                    }
                                }
                            }
                            break;
                        }
                    }
                    if (!atualizar) {
                        System.out.println("Funcionario não encontrado!");
                    }
                    break;
                }

                case 5: {
                    System.out.println("Digite o ID do Funcionario: ");
                    int remover_ID = input.nextInt();
                    boolean removido = false;

                    for (Funcionario f : funcionarios) {
                        if (f.getId() == remover_ID) {
                            funcionarios.remove(f);
                            removido = true;
                            System.out.println("Funcionario removido com sucesso!");
                            break;
                        }
                    }
                    if (!removido) {
                        System.out.println("Funcionario não encontrado!");
                    }
                    break;
                }

                case 0: {
                    System.out.println("Fim do programa");
                    opcao = false;
                    break;
                }

                default:
                    System.out.println("Opção invalida");
            }
        }
    }
}