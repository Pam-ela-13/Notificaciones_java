package org.example;

public class Main {
    public static void main(String[] args) {
        NotificacionesService servicio = new NotificacionesService();
        servicio.notificarUsuario("juanito@horse.com", "Hola, mundo");
        servicio.notificarUsuarioSMS("0999990371", "Hola, mundo");
        servicio.notificarUsuarioRedSocial("Juanito", "Hola, mundo", "Facebook");
    }
}
