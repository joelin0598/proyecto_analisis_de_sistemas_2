package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.dto;

import lombok.Data;

@Data
public class FinanzasEstadoResponse {
    private boolean success;
    private String message;
    private FinanzasEstadoData data;
}
