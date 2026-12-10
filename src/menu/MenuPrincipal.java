package menu;
//Interface entre usuário e sistema
import model.ContaBancaria;
import service.ContaService;

import java.util.Scanner;

public class MenuPrincipal {
    private final Scanner scanner;
    private final ContaService contaService;
    private final ContaBancaria contaBancaria;

    public MenuPrincipal(Scanner scanner, ContaService contaService, ContaBancaria contaBancaria) {
        this.scanner = scanner;
        this.contaService = contaService;
        this.contaBancaria = contaBancaria;
    }

    //iniciar()
    public void iniciar() {
        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            System.out.println("Escolha uma opção: ");
            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                processarOpcao(opcao);
            } else {
                System.out.println("Opção inválida! Digite apenas números.");
                scanner.next();
            }
        }
    }

    private void exibirMenu() {
        System.out.println("=================================");
        System.out.println("          MENU BANCÁRIO          ");
        System.out.println("=================================");
        System.out.println("1 - Consultar Saldo");
        System.out.println("2 - Realizar Depósito");
        System.out.println("3 - Realizar Saque");
        System.out.println("0 - Sair");
        System.out.println("=================================");
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                consultarSaldo();
                break;
            case 2:
                realizarDeposito();
                break;
            case 3:
                realizarSaque();
                break;
            case 0:
                System.out.println("Saindo do sistema... Obrigado por utilizar nossos serviços!");
                break;
            default:
                System.out.println("Opção inválida! Escolha uma das opções do menu.");
                break;
        }
    }

    private void realizarDeposito() {
        System.out.print("Informe o valor para depósito: R$ ");

        if (scanner.hasNextDouble()) {
            double valor = scanner.nextDouble();
            boolean sucesso = contaService.depositar(contaBancaria, valor);

            if (sucesso) {
                System.out.println(">>> Depósito realizado com sucesso!");
            } else {
                System.out.println(">>> Falha ao realizar depósito! O valor deve ser maior que zero e até R$ 10.000,00.");
            }
        } else {
            System.out.println(">>> Valor inválido! Por favor, digite apenas números.");
            scanner.next(); // Limpa o texto inválido digitado no scanner
        }
    }

    private void realizarSaque() {
        System.out.print("Informe o valor para saque: R$ ");

        if (scanner.hasNextDouble()) {
            double valor = scanner.nextDouble();
            boolean sucesso = contaService.sacar(contaBancaria, valor);

            if (sucesso) {
                System.out.println(">>> Saque realizado com sucesso!");
            } else {
                System.out.println(">>> Falha ao realizar saque! Verifique se possui saldo suficiente e se o valor é positivo (máximo de R$ 10.000,00 por operação).");
            }
        } else {
            System.out.println(">>> Valor inválido! Por favor, digite apenas números.");
            scanner.next(); // Limpa o texto inválido digitado no scanner
        }
    }

    private void consultarSaldo() {
        double saldoAtual = contaService.consultarSaldo(contaBancaria);
        System.out.printf(">>> Seu saldo atual é: R$ %.2f%n", saldoAtual);

    }

}
