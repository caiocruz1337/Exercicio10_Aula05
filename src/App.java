// Caio Augusto Vicente da Cruz
// 1261936785

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);

    double saldoInicial = 1000.00;
    int opcao = -1;

        while (opcao != 0) {

            System.out.println("=== CAIXA ELETRÔNICO ===");
            System.out.print("1 - Depositar ");
            System.out.print("2 - Sacar ");
            System.out.print("3 - Consultar saldo ");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();

            switch (opcao) {

            case 1:
                System.out.print("Valor do depósito: R$ ");
                double deposito = scanner.nextDouble();

                if (deposito > 0) {
                saldoInicial += deposito;
                System.out.printf("Depósito realizado. Novo saldo: R$ %.2f%n", saldoInicial);
                } 
                else {
                System.out.println("Valor inválido.");
                }
                break;

            case 2:
                System.out.print("Valor do saque: R$ ");
                double saque = scanner.nextDouble();

                if (saque > saldoInicial) {
                System.out.printf("Saldo insuficiente. Saldo disponível: R$ %.2f%n", saldoInicial);
                } 
                
                else if (saque > 0) {
                saldoInicial -= saque;
                System.out.printf("Saque realizado. Novo saldo: R$ %.2f%n", saldoInicial);
                }

                else {
                System.out.println("Valor inválido.");
                }
                break;

            case 3:
                System.out.printf("Saldo atual: R$ %.2f%n", saldoInicial);
                break;

            case 0:
                System.out.println("Obrigado. Até logo!");
                break;
            }
        }

        scanner.close();
    }
}
