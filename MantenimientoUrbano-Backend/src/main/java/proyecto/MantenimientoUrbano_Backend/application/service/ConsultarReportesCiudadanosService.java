package proyecto.MantenimientoUrbano_Backend.application.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.client.ParticipacionRestAdapter;
import proyecto.MantenimientoUrbano_Backend.application.dto.ReporteCiudadanoDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ConsultarReportesCiudadanosService {

    private final ParticipacionRestAdapter adapter;

    public List<ReporteCiudadanoDTO> listarReportesAprobados() {
        return adapter.obtenerReportesAprobados();
    }
}