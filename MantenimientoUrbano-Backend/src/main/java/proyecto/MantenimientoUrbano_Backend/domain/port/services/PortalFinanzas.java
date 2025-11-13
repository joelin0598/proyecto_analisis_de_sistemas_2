package proyecto.MantenimientoUrbano_Backend.domain.port.services;

import proyecto.MantenimientoUrbano_Backend.domain.model.EstadoFinanciamiento;
import proyecto.MantenimientoUrbano_Backend.application.dto.SolicitudFinanciamientoRequest;
import proyecto.MantenimientoUrbano_Backend.application.dto.SolicitudFinanciamientoResponse;
import proyecto.MantenimientoUrbano_Backend.application.dto.SolicitudFinancieraDTO;

import java.util.List;

public interface PortalFinanzas {
    SolicitudFinanciamientoResponse solicitarFinanciamiento(SolicitudFinanciamientoRequest request);
    EstadoFinanciamiento consultarEstadoFinanciero(Long idFinanciamiento);
    List<SolicitudFinancieraDTO> obtenerSolicitudes();
}