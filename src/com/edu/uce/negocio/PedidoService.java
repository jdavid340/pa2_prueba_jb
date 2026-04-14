package com.edu.uce.negocio;

public class PedidoService {

    private NotificadorMail n1 = new NotificadorMail();
    private NotificacionSMS n2 = new NotificacionSMS();

    public void registrar(Pedido pedido) {
        System.out.println("Registrando pedido ");
        System.out.println("Cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");

        if (pedido.getTotal() > 100) {
            System.out.println("Enviando por mail");
            n1.enviar(pedido.getCorreo(), "Se ha creado un pedido para ser atendido");
        } else {
            System.out.println("Enviando por SMS");
            n2.enviar(pedido.getTelefono(), "Se ha creado un pedido para ser atendido");

        }
    }
}
