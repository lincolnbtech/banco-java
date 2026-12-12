package banco.modelo;

import java.util.List;

public abstract class Conta {
    private String titular;
    private int numero;
    private double saldo;


    public Conta(String titular, int numero, double saldo) {
        this.titular = titular;
        this.numero = numero;
        this.saldo = saldo;
    }

    public void extrato() {
        System.out.println("------Extrato Bancario------");
        System.out.println("Titular: " + this.titular);
        System.out.println("Numero da Conta: CT-00" + this.numero);
        System.out.println("Saldo: R$" + this.saldo);
    }

    public double depositar(double valor) {
        return saldo += valor;
    }

    public double sacar(double valor) {
        return this.saldo -= valor;
    }

    protected double adicionarAoSaldo(double valor) {
        if (valor > 0) {
            return this.saldo += valor;
        }
        return saldo;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " | " + getTitular() + " | CT-00" + getNumero() + " | R$" + getSaldo();
    }

    public void transferir(Conta destino, double valor) {
        double saldoAntes = getSaldo();
        this.sacar(valor);
        if (getSaldo() < saldoAntes) {
            destino.depositar(valor);
            System.out.println("Transferência realizada!");
        } else {
            System.out.println("Transferência recusada!");
        }
    }

    public static Conta buscar(List<Conta> contas, int numero) {
        for (Conta conta : contas) {
            if(conta.getNumero() == numero){
                return conta;
            }
        }
        System.out.println("Conta não encontrada.");
        return null;
    }

    public abstract void rendimento();


    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }


}
