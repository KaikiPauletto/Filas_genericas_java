package src;

public class Main {
    public static void main(String[] args) {
        // Fila de Clientes
        Fila<Cliente> filaClientes = new Fila<>();
        filaClientes.adicionar(new Cliente("Ana", "111.111.111-11"));
        filaClientes.adicionar(new Cliente("Bruno", "222.222.222-22"));

        IO.println("--- Fila de Clientes: lista inicial ---");
        filaClientes.listar();
        IO.println("Primeiro: " + filaClientes.primeiro());
        IO.println("Removendo próximo: " + filaClientes.proximo());
        IO.println("--- Fila de Clientes: após remoção ---");
        filaClientes.listar();
        IO.println("Quantidade: " + filaClientes.quantidade());

        // Fila de Chamados
        Fila<Chamado> filaChamados = new Fila<>();
        filaChamados.adicionar(new Chamado(1, "Erro no sistema"));
        filaChamados.adicionar(new Chamado(2, "Solicitação de acesso"));

        IO.println("--- Fila de Chamados: lista inicial ---");
        filaChamados.listar();
        IO.println("Primeiro: " + filaChamados.primeiro());
        IO.println("Removendo próximo: " + filaChamados.proximo());
        IO.println("--- Fila de Chamados: após remoção ---");
        filaChamados.listar();
        IO.println("Quantidade: " + filaChamados.quantidade());

        // Fila de Pedidos
        Fila<Pedido> filaPedidos = new Fila<>();
        filaPedidos.adicionar(new Pedido(1001, 250.75));
        filaPedidos.adicionar(new Pedido(1002, 99.90));

        IO.println("--- Fila de Pedidos: lista inicial ---");
        filaPedidos.listar();
        IO.println("Primeiro: " + filaPedidos.primeiro());
        IO.println("Removendo próximo: " + filaPedidos.proximo());
        IO.println("--- Fila de Pedidos: após remoção ---");
        filaPedidos.listar();
        IO.println("Quantidade: " + filaPedidos.quantidade());
    }
}
