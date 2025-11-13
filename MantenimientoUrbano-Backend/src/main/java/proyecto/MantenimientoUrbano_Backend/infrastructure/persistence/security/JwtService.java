package proyecto.MantenimientoUrbano_Backend.infrastructure.persistence.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/**
 * Servicio encargado de generar, firmar, validar y extraer información de los tokens JWT.
 * Usa una clave secreta codificada en Base64.
 */
@Service
public class JwtService {

    // 🔑 Clave secreta para firmar los JWT (debe ser privada y fuerte)
    private static final String SECRET_KEY = "cHL5E41qNTtMSLXr3djdEI5JFCg9DpTovQCOhhPNV/pyo9Y357RXidj08B3Z3Q3KZZzwyzzz21YmZ4a7Z9LcSzOg51pt/bFssEc2dUU0lqkoq1zVb4W83+1TTbjwzREvEUdmL2hD9tWEOpomvTvY4vH1N9bXzWtGOILeZAxYo6zXZ8V8LnmP36GFZsXFUpveHTk+5+3CDctQGlZNA2NnEyK7XEom97aVuOlSBBH3Js2XOaL74zDr3COs0X95oNQqJCd0dbBA1u1Y0/meXHd7DCmCjm6TtIAdUuetF8nttVxg6VTCmwWxeoqY6Ha2N6+ZxFymy9w8xu+94kueXD8YVIY8Pt6NtRniKTSV4BB1F9s=";

    /**
     * Genera un token JWT con los datos de un usuario (id, rol, email).
     * @param user Usuario autenticado.
     * @return Token JWT firmado.
     */
    public String generateToken(UserEntity user) {
        Long idUser = null;

        // Determina el ID de usuario según el rol, evitando NullPointerException.
        if (user.getRole() == Role.USER) {
            if (user.getUserGenericEntityList() != null && !user.getUserGenericEntityList().isEmpty()) {
                idUser = user.getUserGenericEntityList().get(0).getId();
            }
        } else if (user.getRole() == Role.ADMIN) {
            if (user.getUserGenericEntityVisitList() != null && !user.getUserGenericEntityVisitList().isEmpty()) {
                idUser = user.getUserGenericEntityVisitList().get(0).getId();
            }
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole().name());
        claims.put("sub", user.getEmail());

        if (idUser != null) {
            claims.put("idUser", idUser);
        }

        return generateToken(claims, user);

    }

    /**
     * Genera un token sin claims adicionales.
     */
    public String generateToken(UserDetails userDetails) {
        return generateToken(Map.of(), userDetails);
    }

    /**
     * Genera un JWT con claims personalizados.
     */
    public String generateToken(Map<String, Object> extraClaims, UserDetails userDetails) {
        return Jwts.builder()
                .setClaims(extraClaims)
                .setSubject(userDetails.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // 24 horas
                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Obtiene el nombre de usuario (subject) de un token.
     */
    public String getUserName(String token) {
        return getClaim(token, Claims::getSubject);
    }

    /**
     * Extrae un claim específico del token usando una función lambda.
     */
    public <T> T getClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = getAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Obtiene todos los claims de un token JWT.
     */
    private Claims getAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(getSigningKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    /**
     * Devuelve la clave usada para firmar los tokens.
     */
    private Key getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * Valida que un token pertenezca al usuario y que no esté expirado.
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        final String username = getUserName(token);
        return username.equals(userDetails.getUsername()) && !isTokenExpired(token);
    }

    /**
     * Verifica si un token ha expirado.
     */
    private boolean isTokenExpired(String token) {
        return getExpirationDate(token).before(new Date());
    }

    /**
     * Obtiene la fecha de expiración del token.
     */
    private Date getExpirationDate(String token) {
        return getClaim(token, Claims::getExpiration);
    }
}
