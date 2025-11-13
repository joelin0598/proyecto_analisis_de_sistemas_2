package proyecto.MantenimientoUrbano_Backend.domain.port.out;

import proyecto.MantenimientoUrbano_Backend.application.dto.ConfirmacionFinanzasEvent;

public interface ManejadorEventosFinanzas {
    void conConfirmacionFinanciamiento(ConfirmacionFinanzasEvent event);
}