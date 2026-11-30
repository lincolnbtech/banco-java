package banco.modelo;

public abstract class Conta {
    protected String titular;
    protected int numero;
    protected double saldoBase;

    public Conta(String titular, int numero, double saldo) {
        this.titular = titular;
        this.numero = numero;
        this.saldoBase = saldo;
    }

    public void extrato() {
        System.out.println("------Extrato Bancario------");
        System.out.println("Titular: " + this.titular);
        System.out.println("Numero da Conta: CT-00" + this.numero);
        System.out.println("Saldo: R$" + this.saldoBase);
        System.out.println("----------------------------");
    }

    public double depositar(double valor) {
        return saldoBase += valor;
    }

    public double sacar(double valor) {
        return saldoBase -= valor;
    }


    public String getTitular() {
        return titular;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldoBase() {
        return saldoBase;
    }
}
