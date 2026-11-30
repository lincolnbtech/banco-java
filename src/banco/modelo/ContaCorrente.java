package banco.modelo;

public class ContaCorrente extends Conta {
    public ContaCorrente(String titular, int number, double saldo) {
        super(titular, number, saldo);
    }

    @Override
    public double depositar(double valor) {
        System.out.println("------Deposito Bancario------");
        System.out.println("Deposito na Conta Corrente...");
        if (valor > 0) {
            System.out.println("No valor de R$" + valor);
            return super.depositar(valor);
        }
        System.out.println("Deposito somente acima de R$00,00");
        return super.depositar(0);
    }

    @Override
    public double sacar(double valor) {
        System.out.println("------Saque Bancario------");
        System.out.println("Sacando da Conta Corrente...");
        if (valor > 0 && valor <= getSaldoBase()) {
            System.out.println("Realizando saque no valor de R$" + valor);
            return super.sacar(valor);
        }
        System.out.println("Valor do saque insuficiente!");
        return super.sacar(0);
    }
}
