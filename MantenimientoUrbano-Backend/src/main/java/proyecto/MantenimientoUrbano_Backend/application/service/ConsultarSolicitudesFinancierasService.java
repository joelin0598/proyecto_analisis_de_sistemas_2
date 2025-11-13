package proyecto.MantenimientoUrbano_Backend.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.client.FinanzasRestAdapter;
import proyecto.MantenimientoUrbano_Backend.application.dto.SolicitudFinancieraDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultarSolicitudesFinancierasService {

    private final FinanzasRestAdapter adapter;

    public List<SolicitudFinancieraDTO> listarSolicitudes() {
        return adapter.obtenerSolicitudes();
    }
}
