package proyecto.MantenimientoUrbano_Backend.domain.port.out;

public interface MailPort {
    void send(String to, String subject, String body);
}
