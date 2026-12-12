package banco.app;

import banco.modelo.Conta;
import banco.modelo.ContaCorrente;
import banco.modelo.ContaPoupanca;

import java.util.ArrayList;
import java.util.List;

public class MainTeste04 {
    public static void main(String[] args) {
        List<Conta> contas = new ArrayList<>();
        contas.add(new ContaCorrente("Ana", 1, 100));
        contas.add(new ContaPoupanca("Beto", 2, 200));
        contas.add(new ContaCorrente("Cris", 3, 300));

        for (Conta conta : contas) {
            conta.extrato();
        }

        for (Conta conta : contas) {
            conta.rendimento();
        }

        double total = 0;
        for (Conta conta : contas) {
            total += conta.getSaldo();
        }
        System.out.println("----------------");

        for (Conta conta : contas) {
            System.out.println(conta);
        }
        System.out.println("Total: R$" + total);

        System.out.println("----------------");
        Conta achada = Conta.buscar(contas, 99);
        if (achada != null) {
            System.out.println(achada);
        }
    }
}