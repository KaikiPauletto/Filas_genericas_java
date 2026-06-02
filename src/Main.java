package src;

public class Main {
    public static void main(String[] args) {
        IO.header("Demonstração - Fila Genérica");

        testarFila("Clientes",
                new Fila<Cliente>(),
                new Cliente("Ana", "111.111.111-11"),
                new Cliente("Bruno", "222.222.222-22"));

        IO.separator();
        testarFila("Chamados",
                new Fila<Chamado>(),
                new Chamado(1, "Erro no sistema"),
                new Chamado(2, "Solicitação de acesso"));

        IO.separator();
        testarFila("Pedidos",
                new Fila<Pedido>(),
                new Pedido(1001, 250.75),
                new Pedido(1002, 99.90));

        IO.println("\n[OK] Testes concluídos com sucesso!");
    }

    private static <T> void testarFila(String titulo, Fila<T> fila, T... elementos) {
        IO.section("Fila de " + titulo);

        // Adiciona elementos
        for (T e : elementos) {
            fila.adicionar(e);
        }

        // Lista inicial
        IO.println("  Elementos adicionados:");
        for (T e : elementos) {
            IO.println("    * " + e);
        }

        // Primeiro elemento
        IO.println("\n  Primeiro elemento: " + fila.primeiro());

        // Remove próximo
        IO.println("  Removendo: " + fila.proximo());

        // Lista após remoção
        IO.println("\n  Após remoção:");
        if (fila.vazia()) {
            IO.println("    (vazio)");
        } else {
            fila.listar();
        }

        // Quantidade
        IO.println("  Quantidade restante: " + fila.quantidade());
    }
}
