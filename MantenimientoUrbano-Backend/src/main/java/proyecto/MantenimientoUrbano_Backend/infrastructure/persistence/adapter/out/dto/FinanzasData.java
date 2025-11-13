package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.adapter.out.dto;

import lombok.Data;

@Data
public class FinanzasData {
    private Long id;
    private Integer requestStatusId;
    private String approvedDate;
    private String rejectionReason;
    private String authorizedReason;
    private String requestDate;
}
