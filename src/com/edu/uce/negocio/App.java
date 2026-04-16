package com.edu.uce.negocio;

public class App {
    public static void main(String[] args) throws Exception {

        Pedido p1 = new Pedido("Josue Bailon", "PS5", 200, "jb@gmail.com", "09897955");
        Pedido p2 = new Pedido("Josue Bailon", "PS5", 20, "jb@gmail.com", "09897955");
        Pedido p3 = new Pedido("Josue Bailon", "PS5", 100, "jb@gmail.com", "09897955");

        PedidoService service = new PedidoService();

        service.registrar(p1);
        service.registrar(p2);
        service.registrar(p3);
    }
}
