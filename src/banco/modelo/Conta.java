package banco.modelo;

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

    public void transferir(Conta destino, double valor) {
        double saldoAntes = getSaldo();
        this.sacar(valor);
        if (getSaldo() < saldoAntes) {
            if (valor <= 0) {
                System.out.println("Tente sacar novamento com valor correndente a maior que 0.");
            } else {
                destino.depositar(valor);
                System.out.println("Transferência realizada!");
            }
        } else {
            System.out.println("Transferência recusada!");

        }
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
