package proyecto.MantenimientoUrbano_Backend.domain.port.services;

import proyecto.MantenimientoUrbano_Backend.application.dto.NotificacionEstadoDTO;
import proyecto.MantenimientoUrbano_Backend.application.dto.ReporteCiudadanoDTO;

import java.util.List;

public interface PortalParticipacion {
    List<ReporteCiudadanoDTO> obtenerReportesAprobados();
    void enviarNotificacion(NotificacionEstadoDTO notificacion);
}