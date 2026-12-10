package repository;

import model.ContaBancaria;

import java.util.ArrayList;
import java.util.List;

//Onde estão os dados
public class ContaRepository {
    // Armazenar contas
    private static final List<ContaBancaria> contas = new ArrayList<>();

    //Adicionar Contas
    public void adicionar(ContaBancaria conta) {
        if (conta != null) {
            contas.add(conta);
        }
    }

    //Buscar conta pelo número
    public static ContaBancaria buscarPorNumero(int numeroDaConta) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumeroDaConta() == numeroDaConta) {
                return conta; // Retorna a conta encontrada
            }
        }
        return null; // Retorna null se não encontrar
    }
    //Listar todas as contas
    public static List<ContaBancaria> listarTodas() {
        return new ArrayList<>(contas); // Retorna uma cópia para proteger a lista interna
    }
}
