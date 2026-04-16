package com.edu.uce.negocio;

public class NotificadorWhatsapp {
    public void enviar(String numero, String mensaje) {
        System.out.println("Se envia el whatsapp al numero: " + numero);
        System.out.println("Con el mensaje: " + mensaje);
    }
}
