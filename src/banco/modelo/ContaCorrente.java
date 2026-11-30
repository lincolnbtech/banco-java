package banco.modelo;

public class ContaCorrente extends Conta {
    public ContaCorrente(String titular, int number, double saldo) {
        super(titular, number, saldo);
    }

    @Override
    public double depositar(double valor) {
        System.out.println("Deposito na Conta Corrente... \nNo valor de R$" + valor);
        return super.depositar(valor);
    }

    @Override
    public double sacar(double valor) {
        System.out.println("Sacando da Conta Corrente... \nRealizando saque no valor de R$" + valor);
        return super.sacar(valor);
    }
}
