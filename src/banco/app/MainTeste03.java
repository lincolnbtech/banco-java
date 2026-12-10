package banco.app;

import banco.modelo.ContaCorrente;
import banco.modelo.ContaPoupanca;

public class MainTeste03 {
    public static void main(String[] args) {

        //caso 1
        ContaCorrente contaCorrente = new ContaCorrente("lincoln", 1, 1000);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Julia", 2, 200);

        contaCorrente.transferir(contaPoupanca,300);
        contaCorrente.extrato();
        contaPoupanca.extrato();

        System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_");

        // caso2
        ContaCorrente contaCorrente2 = new ContaCorrente("lincoln", 1, 1000);
        ContaPoupanca contaPoupanca2 = new ContaPoupanca("Julia", 2, 200);

        contaCorrente2.transferir(contaPoupanca2,1000);
        contaCorrente2.extrato();
        contaPoupanca2.extrato();

        System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_");

        //caso 3
        ContaCorrente contaCorrente3 = new ContaCorrente("lincoln", 1, 100);
        ContaPoupanca contaPoupanca3 = new ContaPoupanca("Julia", 2, 500);

        contaPoupanca3.transferir(contaCorrente3,500);
        contaCorrente3.extrato();
        contaPoupanca3.extrato();

        System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_");

        //caso 4
        ContaCorrente contaCorrente4 = new ContaCorrente("lincoln", 1, 100);
        ContaPoupanca contaPoupanca4 = new ContaPoupanca("Julia", 2, 500);

        contaPoupanca4.transferir(contaCorrente4, 500.01);
        contaCorrente4.extrato();
        contaPoupanca4.extrato();

        System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_");

        //caso 5
        ContaCorrente contaCorrente5 = new ContaCorrente("lincoln", 1, 100);
        ContaPoupanca contaPoupanca5 = new ContaPoupanca("Julia", 2, 500);

        contaPoupanca5.transferir(contaCorrente5,0);
        contaCorrente5.extrato();
        contaPoupanca5.extrato();


        System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_");

        //caso 6
        ContaCorrente contaCorrente6 = new ContaCorrente("lincoln", 1, 1000);
        ContaPoupanca contaPoupanca6 = new ContaPoupanca("Julia", 2, 200);

        contaCorrente6.transferir(contaPoupanca6,999);
        contaCorrente6.extrato();
        contaPoupanca6.extrato();

    }
}
