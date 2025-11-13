package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * 🧩 JwtFilter
 *
 * Filtro personalizado que intercepta todas las peticiones HTTP.
 *
 * Su función es:
 *  1️⃣ Leer el encabezado "Authorization".
 *  2️⃣ Extraer y validar el token JWT.
 *  3️⃣ Si el token es válido, autentica al usuario en el contexto de Spring Security.
 *  4️⃣ Si no hay token o es inválido, simplemente deja pasar la petición (sin usuario autenticado).
 */
@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    /**
     * 🔍 Método principal que se ejecuta en cada petición entrante.
     */
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,   // Petición HTTP entrante (headers, body, etc)
            @NonNull HttpServletResponse response, // Respuesta HTTP saliente
            @NonNull FilterChain filterChain       // Cadena de filtros que procesan la petición
    ) throws ServletException, IOException {

        // 🔹 Obtiene el encabezado Authorization (si existe)
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // 🚫 Si no hay header o no empieza con "Bearer ", continúa sin autenticar
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // ✂️ Extrae el token quitando el prefijo "Bearer "
        jwt = authHeader.substring(7);

        try {
            // 🔍 Extrae el email (o username) desde el JWT
            userEmail = jwtService.getUserName(jwt);
        } catch (Exception e) {
            // 🚨 Si el token no se puede parsear o es inválido
            response.setStatus(HttpStatus.UNAUTHORIZED.value());
            response.setContentType("application/json");
            response.getWriter().write("{\"error\": \"Invalid or expired token\"}");
            return;
        }

        // ✅ Si el token tiene un email y aún no hay autenticación en el contexto actual...
        if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // 🔹 Carga los detalles del usuario desde la base de datos
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

            // 🔐 Valida el token con el usuario (firma, expiración, coherencia)
            if (jwtService.validateToken(jwt, userDetails)) {

                // 🧾 Crea un objeto de autenticación para el contexto de Spring
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,          // Usuario autenticado
                        null,                 // Credenciales (no se guardan)
                        userDetails.getAuthorities() // Roles o permisos
                );

                // 🌐 Agrega detalles de la petición actual (IP, headers, etc.)
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // 🧠 Registra al usuario como autenticado en el contexto de seguridad
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // ⛓️ Continúa con el siguiente filtro de la cadena
        filterChain.doFilter(request, response);
    }
}
