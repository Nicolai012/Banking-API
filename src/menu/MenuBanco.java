package menu;

import model.Cliente;
import model.ContaBancaria;
import repository.ContaRepository;
import service.ContaService;

import java.util.List;
import java.util.Scanner;

public class MenuBanco {
    private final Scanner scanner;
    private final ContaRepository contaRepository;
    private final ContaService contaService;

    public MenuBanco(Scanner scanner, ContaRepository contaRepository, ContaService contaService) {
        this.scanner = scanner;
        this.contaRepository = contaRepository;
        this.contaService = contaService;
    }

    public void iniciar() {
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                processarOpcao(opcao);
            } else {
                System.out.println(">>> Opção inválida! Digite apenas números.");
                scanner.next(); // Limpa o buffer de entrada inválida
            }

            System.out.println();
        }
    }

    private void exibirMenu() {
        System.out.println("=================================");
        System.out.println("         BANCO ZIMINIANI         ");
        System.out.println("=================================");
        System.out.println("1 - Criar Conta");
        System.out.println("2 - Buscar Conta");
        System.out.println("3 - Listar Todas as Contas");
        System.out.println("0 - Sair do Sistema");
        System.out.println("=================================");
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1:
                criarConta();
                break;
            case 2:
                buscarConta();
                break;
            case 3:
                listarContas();
                break;
            case 0:
                System.out.println("Finalizando o sistema... Até logo!");
                break;
            default:
                System.out.println(">>> Opção inválida! Escolha uma opção do menu.");
                break;
        }
    }

    private void criarConta() {
        scanner.nextLine(); // Limpa buffer pendente do nextInt()

        System.out.println("\n--- CADASTRO DE CLIENTE ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = scanner.nextInt();
        scanner.nextLine(); // Limpa buffer

        Cliente cliente = new Cliente(nome, cpf, idade);

        System.out.println("\n--- DADOS DA CONTA ---");
        System.out.print("Agência: ");
        int agencia = scanner.nextInt();

        System.out.print("Número da Conta: ");
        int numeroConta = scanner.nextInt();
        scanner.nextLine(); // Limpa buffer

        System.out.print("Tipo da Conta (ex: CORRENTE / POUPANCA): ");
        String tipoConta = scanner.nextLine();

        System.out.print("Depósito Inicial: R$ ");
        double saldoInicial = scanner.nextDouble();

        // Delega a criação para o ContaService
        ContaBancaria contaCriada = contaService.criarConta(cliente, saldoInicial, numeroConta, agencia, tipoConta);

        if (contaCriada != null) {
            System.out.println("\n>>> Conta criada com sucesso!");
            acessarConta(contaCriada);
        } else {
            System.out.println("\n>>> Falha ao criar conta. Verifique se o número da conta já existe ou se o saldo inicial é válido.");
        }
    }

    private void buscarConta() {
        System.out.print("\nInforme o número da conta que deseja buscar: ");
        if (scanner.hasNextInt()) {
            int numero = scanner.nextInt();

            // Usa o método limpo do Service:
            ContaBancaria conta = contaService.buscarConta(numero);

            if (conta != null) {
                System.out.println("\n--- CONTA ENCONTRADA ---");
                System.out.println("Titular: " + conta.getCliente().getNome());
                System.out.println("Agência: " + conta.getAgencia() + " | Conta: " + conta.getNumeroDaConta());
                System.out.println("Tipo: " + conta.getTipoConta());
                System.out.printf("Saldo: R$ %.2f%n", conta.getSaldo());

                System.out.print("\nDeseja acessar as operações desta conta? (1 - Sim / 0 - Não): ");
                if (scanner.hasNextInt() && scanner.nextInt() == 1) {
                    acessarConta(conta);
                }
            } else {
                System.out.println(">>> Conta não encontrada no sistema.");
            }
        } else {
            System.out.println(">>> Entrada inválida! Digite apenas números.");
            scanner.next();
        }
    }

    private void listarContas() {
        // 1. O Service apenas entrega a lista
        List<ContaBancaria> contas = contaService.listarContas();

        // 2. O Menu cuida da exibição visual
        System.out.println("\n--- LISTAGEM DE CONTAS CADASTRADAS ---");
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta cadastrada no momento.");
            return;
        }

        for (ContaBancaria conta : contas) {
            System.out.println("Conta: " + conta.getNumeroDaConta() +
                    " | Agência: " + conta.getAgencia() +
                    " | Titular: " + conta.getCliente().getNome() +
                    " | Saldo: R$ " + String.format("%.2f", conta.getSaldo()));
        }
    }

    private void acessarConta(ContaBancaria conta) {
        MenuPrincipal menuPrincipal = new MenuPrincipal(scanner, contaService, conta);
        menuPrincipal.iniciar();
    }
}