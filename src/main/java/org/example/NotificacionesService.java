package org.example;

public class NotificacionesService {
    private EmailService emailService;
    private SMSService smsService;
    private RedSocialService redSocialService;

    public NotificacionesService() {
        this.emailService = new EmailService();
        this.smsService = new SMSService();
        this.redSocialService = new RedSocialService();
    }
    public void notificarUsuario(String usuario, String mensaje) {
        emailService.enviarCorro(usuario, mensaje);
    }

    public void notificarUsuarioSMS(String numero, String mensaje) {
        smsService.enviarSMS(numero, mensaje);
    }

    public void notificarUsuarioRedSocial(String usuario, String mensaje, String redsocial) {
        redSocialService.enviarNotificacionRS(usuario, mensaje, redsocial);
    }


}

