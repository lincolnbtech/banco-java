package banco.app;

import banco.modelo.Conta;
import banco.modelo.ContaCorrente;

public class MainTeste {
    public static void main(String[] args) {
        Conta cC1 = new ContaCorrente("Lincoln", 1, 1000);
        Conta cC2 = new ContaCorrente("Carlos", 2, 1000);
        Conta cC3 = new ContaCorrente("Lucas", 3, 1000);
        Conta cC4 = new ContaCorrente("Brian", 4, 1000);
        Conta cC5 = new ContaCorrente("Maria", 5, 1000);
        Conta cC6 = new ContaCorrente("Pedro", 6, 1000);
        Conta cC7a = new ContaCorrente("Ana", 7, 1000);
        Conta cC7b = new ContaCorrente("Enzo", 8, 1000);
        Conta cC7c = new ContaCorrente("Tiago", 9, 1000);
        Conta cC7d = new ContaCorrente("Julia", 10, 1000);
        Conta cC8 = new ContaCorrente("Matheus", 11, 1000);

        // Conta Corrente 1 - Deposito
        cC1.extrato();
        cC1.depositar(100);
        cC1.extrato();

        // Conta Corrente 2 - Deposito
        cC2.extrato();
        cC2.depositar(0);
        cC2.extrato();

        // Conta Corrente 3 - Deposito
        cC3.extrato();
        cC3.depositar(-50);
        cC3.extrato();

        // Conta Corrente 4 - Sacar
        cC4.extrato();
        cC4.sacar(50);
        cC4.extrato();

        // Conta Corrente 5 - Sacar
        cC5.extrato();
        cC5.sacar(997.50);
        cC5.extrato();

        // Conta Corrente 6 - Sacar
        cC6.extrato();
        cC6.sacar(998);
        cC6.extrato();

        // Conta Corrente 7a - Sacar
        cC7a.extrato();
        cC7a.sacar(0);
        cC7a.extrato();


        // Conta Corrente 7b - Sacar
        cC7b.extrato();
        cC7b.sacar(-1);
        cC7b.extrato();


        // Conta Corrente 7c - Sacar
        cC7c.extrato();
        cC7c.sacar(-2.5);
        cC7c.extrato();


        // Conta Corrente 7d - Sacar
        cC7d.extrato();
        cC7d.sacar(-10);
        cC7d.extrato();


        // Conta Corrente 8 - Sacar
        cC8.extrato();
        cC8.sacar(1000);
        cC8.extrato();
    }
}
