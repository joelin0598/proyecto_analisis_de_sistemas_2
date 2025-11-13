package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.dto;

import lombok.Data;

import java.util.List;

@Data
public class ParticipacionResponse {
    private List<ReporteRaw> items;
    private int total;
    private int totalPages;
    private int index;
}