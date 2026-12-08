package banco.app;

import banco.modelo.Conta;
import banco.modelo.ContaPoupanca;

public class MainTeste02 {
    public static void main(String[] args) {
        //rendimento
        Conta cP1 = new ContaPoupanca("Lincoln", 1, 100);
        Conta cP3 = new ContaPoupanca("vitor", 3, 0);
        Conta cP4 = new ContaPoupanca("carlos", 4, 1000);

        //saque
        Conta cP5 = new ContaPoupanca("pedro", 5, 1000);
        Conta cP6 = new ContaPoupanca("lucas", 6, 500);
        Conta cP7 = new ContaPoupanca("marcio", 7, 500);
        Conta cP8 = new ContaPoupanca("vinicius", 8, 1000);
        Conta cP9 = new ContaPoupanca("maria", 9, 500);
        Conta cP10 = new ContaPoupanca("julia", 10, 500);

        //deposito e extrato
        Conta cP11 = new ContaPoupanca("brenda", 11, 500);
        Conta cP12 = new ContaPoupanca("tiago", 12, 0);
        Conta cP13 = new ContaPoupanca("yuri", 13, 100);

        Conta cP14 = new ContaPoupanca("rian", 14, 100);
//
        cP1.extrato();
        cP1.rendimento();
        cP1.extrato();
        cP1.rendimento();
        cP1.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP3.extrato();
        cP3.rendimento();
        cP3.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP4.extrato();
        cP4.depositar(200);
        cP4.rendimento();
        cP4.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP5.extrato();
        cP5.sacar(100);
        cP5.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP6.extrato();
        cP6.sacar(500);
        cP6.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP7.extrato();
        cP7.sacar(500.05);
        cP7.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP8.extrato();
        cP8.sacar(5000);
        cP8.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP9.extrato();
        cP9.sacar(0);
        cP9.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP10.extrato();
        cP10.sacar(-10);
        cP10.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");


        cP11.depositar(0);
        cP11.depositar(-50);
        cP11.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP12.depositar(0.10);
        cP12.depositar(0.10);
        cP12.depositar(0.10);
        cP12.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP13.extrato();
        cP13.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

        cP14.rendimento();
        cP14.sacar(100);
        cP14.sacar(100);
        cP14.extrato();
        System.out.println("-=-=-=-==-=-=-=-=-=-=-=--=-");

    }
}
