package banco.app;

import java.util.ArrayList;
import java.util.List;

public class EnsinoArrayList {
    public static void main(String[] args) {
        List<String> nomes = new ArrayList<>();

        nomes.add("Ana"); // adiciona "Ana" na lista.
        nomes.add("Pedro"); // adiciona "Pedro" na lista.
        nomes.add("Carlos"); // adiciona "Carlos" na lista.

        nomes.size();  // tamanho da lista ou quantidade de itens na lista.
        nomes.get(0);  // item da posição 0.
        nomes.get(2);  // item da posição 2.

        System.out.println(nomes);

        for (String nome : nomes) {
            // Para cada nome dentro de nomes.
            System.out.println("Olá, " + nome);
        }

        nomes.contains("Pedro"); // tem Pedro na lista de nomes? True
        nomes.contains("Arthur"); // tem Arthur na lista de nomes? False

        nomes.remove("Pedro"); // Remove o item "Pedro" da lista.
        // remove("Pedro") tira pelo conteúdo, remove(1) tira por posição.

        nomes.isEmpty(); // Lista está vazia?. Mesmo que size() == 0.

        System.out.println(nomes);
    }
}
