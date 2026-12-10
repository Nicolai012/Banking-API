package model;

public class ContaBancaria {

    private Cliente cliente;
    private double saldo;
    private int numeroDaConta;
    private int agencia;
    private String tipoConta; //Trocar String tipoConta por enum TipoConta.

    public ContaBancaria(Cliente cliente, double saldo, int numeroDaConta, int agencia, String tipoConta) {
        this.cliente = cliente;
        this.saldo = saldo;
        this.numeroDaConta = numeroDaConta;
        this.agencia = agencia;
        this.tipoConta = tipoConta;
    }



    public Cliente getCliente() {
        return cliente; //vamos melhorar depois com toString
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public int getAgencia() {
        return agencia;
    }


    public String getTipoConta() {
        return tipoConta;
    }
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

}