package proyecto.MantenimientoUrbano_Backend.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import proyecto.MantenimientoUrbano_Backend.application.dto.ConfirmacionFinanzasEvent;
import proyecto.MantenimientoUrbano_Backend.domain.model.SolicitudMantenimiento;
import proyecto.MantenimientoUrbano_Backend.domain.port.out.ManejadorEventosFinanzas;
import proyecto.MantenimientoUrbano_Backend.domain.port.services.SolicitudRepository;

@Service
@RequiredArgsConstructor
public class ConfirmacionFinanciamientoService implements ManejadorEventosFinanzas {

    private final SolicitudRepository solicitudRepository;

    @Override
    public void conConfirmacionFinanciamiento(ConfirmacionFinanzasEvent event) {
        SolicitudMantenimiento solicitud = solicitudRepository.findById(event.getIdSolicitud())
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada"));

        solicitud.setEstadoFinanciero(event.getEstado());

        solicitudRepository.save(solicitud);
    }
}
