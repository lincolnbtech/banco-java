package banco.app;

import banco.modelo.Conta;
import banco.modelo.ContaPoupanca;

public class MainTeste02 {
    public static void main(String[] args) {
        Conta cP1 = new ContaPoupanca("Lincoln", 1, 1000);
        Conta cP2 = new ContaPoupanca("mario", 2, 100);
//
        cP1.extrato();
        cP1.rendimento();
        cP1.extrato();

        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

//        cP2.extrato();
//        cP2.rendimento();
//        cP2.extrato();
//        cP2.rendimento();
//        cP2.extrato();

    }
}
