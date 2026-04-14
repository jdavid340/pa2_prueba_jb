package com.edu.uce.negocio;

public class NotificacionSMS {
    public void enviar(String numero, String mensaje) {
        System.out.println("Se envia el sms al numero: " + numero);
        System.out.println("Con el mensaje: " + mensaje);
    }
}

