package banco.modelo;

public class ContaCorrente extends Conta {
    private static final double taxaSaque = 2.50;
    private ContaPoupanca contaPoupanca;

    public ContaCorrente(String titular, int numero, double saldo) {
        super(titular, numero, saldo);
    }

    @Override
    public double depositar(double valor) {
        System.out.println("------Deposito Bancario------");
        System.out.println("Deposito na Conta Corrente...");

        if (valor > 0) {
            System.out.println("Valor: R$" + valor);
            return super.depositar(valor);
        }
        System.out.println("Deposito Recusado");
        System.out.println("Deposito somente acima de R$00,00");

        return super.depositar(0);
    }

    @Override
    public double sacar(double valor) {
        System.out.println("------Saque Bancario------");
        System.out.println("Sacando da Conta Corrente...");

        // Valor total com a Taxa e Verificação para cobrar taxa sem valor
        double totalValorComTaxa = valor + taxaSaque;
        if (valor <= 0) {
            totalValorComTaxa = 0;
        }

        // verificação de saldo
        if (totalValorComTaxa > 0 && totalValorComTaxa <= getSaldo()) {
            System.out.println("Realizando saque no valor de R$" + valor);

            //Imprimindo Valores + Taxa
            System.out.println("Taxa por Saque: R$" + taxaSaque);
            System.out.println("Valor do Saque + Taxa: R$" + totalValorComTaxa);
            return super.sacar(totalValorComTaxa);

        } else if (totalValorComTaxa > getSaldo()) {
            System.out.println("Valor do saque insuficiente!");
        } else {
            System.out.println("Valor inválido!");
        }
        return super.sacar(0);
    }

    @Override
    public void rendimento() {
    }

    @Override
    public void transferir(Conta destino, double valor) {
        super.transferir(destino, valor);

    }
}
