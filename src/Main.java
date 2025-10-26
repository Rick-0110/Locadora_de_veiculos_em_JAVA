import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Veiculo> veiculos = new ArrayList<>();

        int opcao;

        do {
            System.out.println("==========================================================");
            System.out.println("===================Sistema de locadora====================");
            System.out.println("==========================================================");
            System.out.println("1-Cadastrar veiculo");
            System.out.println("2-Listar veiculos");
            System.out.println("3-Calcular aluguel");
            System.out.println("0 - sair");
            System.out.println("Digite uma opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Cadastrar veículo...");

                    System.out.print("Digite a marca: ");
                    String marca = sc.nextLine();

                    System.out.print("Digite o modelo: ");
                    String modelo = sc.nextLine();

                    System.out.print("Digite o ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Digite o valor diário: ");
                    double valor = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Digite o número de portas: ");
                    int portas = sc.nextInt();
                    sc.nextLine();
                    Carro carro = new Carro(marca, modelo, ano, valor, portas);
                    veiculos.add(carro);

                    System.out.println("Carro cadastrado com sucesso!");
                    break;

                case 2:
                    if (veiculos.isEmpty()) {
                        System.out.println("Nenhum veiculo castrado!");
                        break;
                    }

                    System.out.println("Listar veiculos...");
                    for (Veiculo veiculo : veiculos) {
                        System.out.println(veiculo);
                    }
                    break;

                case 3:
                    if (veiculos.isEmpty()) {
                        System.out.println("Nenhum veiculo castrado!");
                        break;
                    }

                    System.out.println("Digite o número de dias para o aluguel: ");
                    int dias = sc.nextInt();
                    sc.nextLine();

                    System.out.println("-----Valores de aluguel-----");
                    for (Veiculo veiculo : veiculos) {
                        double total = veiculo.calcularAluguel(dias);
                        System.out.println(veiculo.getModelo() + ": R$" + total);
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");

            }


        }
        while (opcao != 0);
        sc.close();
    }
}



