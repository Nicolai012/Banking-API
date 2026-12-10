package application;

import menu.MenuBanco;
import repository.ContaRepository;
import service.ContaService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1. Instanciação dos recursos centrais do sistema
        Scanner scanner = new Scanner(System.in);
        ContaRepository contaRepository = new ContaRepository();
        ContaService contaService = new ContaService(contaRepository);

        // 2. Inicia o fluxo principal pelo MenuBanco
        MenuBanco menuBanco = new MenuBanco(scanner, contaRepository, contaService);
        menuBanco.iniciar();

        // 3. Fechamento seguro e centralizado do Scanner ao encerrar o sistema
        scanner.close();
    }
}