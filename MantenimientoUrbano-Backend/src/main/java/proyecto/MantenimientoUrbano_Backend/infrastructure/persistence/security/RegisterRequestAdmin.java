package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestAdmin {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String direccion;
    private String telefono;
    private String dpi;
}
