import org.example.NotificacionesService;
import org.junit.jupiter.api.Test;

class NotificacionesServiceTest {

    @Test
    void testNotificarUsuarioEmail() {
        NotificacionesService servicio = new NotificacionesService();
        servicio.notificarUsuario("test@example.com", "Hola");
    }

    @Test
    void testNotificarUsuarioSMS() {
        NotificacionesService servicio = new NotificacionesService();
        servicio.notificarUsuarioSMS("0988888888", "Hola SMS");
    }

    @Test
    void testNotificarUsuarioRedSocial() {
        NotificacionesService servicio = new NotificacionesService();
        servicio.notificarUsuarioRedSocial("usuario123", "Hola desde Red Social", "Facebook");
    }
}

