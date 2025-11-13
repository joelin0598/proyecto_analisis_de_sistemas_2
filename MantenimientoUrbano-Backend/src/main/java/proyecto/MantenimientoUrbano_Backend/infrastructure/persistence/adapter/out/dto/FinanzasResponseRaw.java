package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.dto;

import lombok.Data;

@Data
public class FinanzasResponseRaw {
    private boolean success;
    private String message;
    private FinanzasData data;
}
