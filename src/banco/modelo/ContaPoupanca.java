package banco.modelo;

public class ContaPoupanca extends Conta {
    private static final double TAXA_RENDIMENTO = 0.005;
    private double rendimento;
    private ContaCorrente contaCorrente;

    public ContaPoupanca(String titular, int numero, double saldo) {
        super(titular, numero, saldo);
    }

    @Override
    public void rendimento() {
        // validar saldo
        if (getSaldo() != 0) {
            rendimento = getSaldo() * TAXA_RENDIMENTO;
            adicionarAoSaldo(rendimento);
            System.out.println("rendimento: R$" + this.rendimento);
        }
    }

    @Override
    public double depositar(double valor) {
        System.out.println("------Deposito Bancario------");
        System.out.println("Deposito na Conta Poupança...");

        if (valor > 0) {
            System.out.println("Valor: R$" + valor);
            return super.depositar(valor);
        }

        // False: valor == 0 || valor < 0
        System.out.println("Deposito Recusado");
        System.out.println("Deposito somente acima de R$00,00");
        return super.depositar(0);
    }

    @Override
    public double sacar(double valor) {
        System.out.println("------Saque Bancario------");
        System.out.println("Sacando da Conta Poupança...");

        // verificação de saldo
        if (valor > 0 && valor <= getSaldo()) {
            System.out.println("Realizando Saque no valor de R$" + valor);
            return super.sacar(valor);
        } else if (valor > getSaldo()) {
            System.out.println("Saldo insuficiente!");
        } else {
            System.out.println("Valor inválido!");
        }
        return super.sacar(0);
    }


    @Override
    public void extrato() {
        System.out.println("------Extrato Conta Poupança------");
        System.out.println("Titular: " + getTitular());
        System.out.println("Numero da Conta: CT-00" + getNumero());
        System.out.println("Saldo: R$" + getSaldo());
    }

    @Override
    public void transferir(Conta destino, double valor) {
        super.transferir(destino, valor);
    }

    public double getRendimento() {
        return rendimento;
    }
}
