package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;

public interface AuthUseCase {

    AuthResponse register(RegisterRequest request );

    AuthResponse registerAdmin(RegisterRequestAdmin requestAdmin);

    AuthResponse authenticate(AuthenticationRequest request);
}
