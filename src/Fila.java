package src;

import java.util.ArrayList;

public class Fila<T> {
    private ArrayList<T> itens = new ArrayList<>();

    // Adiciona um item ao final da fila
    public void adicionar(T item) {
        itens.add(item);
    }

    // Retorna e remove o primeiro elemento da fila. Retorna null se vazia.
    public T proximo() {
        if (itens.isEmpty()) return null;
        return itens.remove(0);
    }

    // Retorna o primeiro elemento sem removê-lo. Retorna null se vazia.
    public T primeiro() {
        if (itens.isEmpty()) return null;
        return itens.get(0);
    }

    public boolean vazia() {
        return itens.isEmpty();
    }

    public int quantidade() {
        return itens.size();
    }

    // Percorre e exibe todos os elementos da fila
    public void listar() {
        for (T item : itens) {
            System.out.println(item);
        }
    }
}
