package service;

import model.Cliente;
import model.ContaBancaria;
import repository.ContaRepository;

import java.util.List;

public class ContaService {

    private static final double LIMITE_MAXIMO = 10000.0;
    private final ContaRepository contaRepository;

    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public ContaBancaria criarConta(
            Cliente cliente,
            double saldoInicial,
            int numeroConta,
            int agencia,
            String tipoConta) {

        if (cliente == null) {
            return null;
        }

        if (saldoInicial < 0) {
            return null;
        }

        if (contaRepository.buscarPorNumero(numeroConta) != null) {
            return null;
        }

        ContaBancaria novaConta =
                new ContaBancaria(cliente, saldoInicial, numeroConta, agencia, tipoConta);

        contaRepository.adicionar(novaConta);

        return novaConta;
    }

    public double consultarSaldo(ContaBancaria conta) {
        return conta.getSaldo();
    }

    public ContaBancaria buscarConta(int numeroDaConta) {
        return contaRepository.buscarPorNumero(numeroDaConta);
    }

    public List<ContaBancaria> listarContas() {
        return contaRepository.listarTodas();
    }

    public boolean depositar(ContaBancaria conta, double valor) {
        if (valor <= 0 || valor > LIMITE_MAXIMO) {
            return false;
        }

        double novoSaldo = conta.getSaldo() + valor;
        conta.setSaldo(novoSaldo);

        return true;
    }

    public boolean sacar(ContaBancaria conta, double valor) {
        if (valor <= 0 || valor > LIMITE_MAXIMO || valor > conta.getSaldo()) {
            return false;
        }

        double novoSaldo = conta.getSaldo() - valor;
        conta.setSaldo(novoSaldo);

        return true;
    }
}