package banco.app;

import banco.modelo.Conta;
import banco.modelo.ContaCorrente;

public class MainTeste {
    public static void main(String[] args) {
        Conta conta = new ContaCorrente("Lincoln", 001, 1000);

        conta.extrato();
        conta.depositar(100);
        conta.extrato();
        conta.sacar(50);
        conta.extrato();



    }
}
