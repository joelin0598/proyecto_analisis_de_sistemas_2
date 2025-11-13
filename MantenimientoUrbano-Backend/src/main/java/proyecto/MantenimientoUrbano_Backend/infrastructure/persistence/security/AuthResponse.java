package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 📦 Representa la respuesta del login.
 * Incluye el token JWT y los datos básicos del usuario autenticado.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthResponse {
    private String token;
    private UserResponse user;
}
