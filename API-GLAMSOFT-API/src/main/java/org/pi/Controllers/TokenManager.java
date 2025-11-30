package org.pi.Controllers;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Clase responsable de la creación, emisión y validación de JSON Web Tokens (JWT)
 * para la autenticación y gestión de sesiones en la API.
 *
 * @author Mariana Alvarado
 * @version 1.0
 */
public class TokenManager {

    /** Clave secreta utilizada para firmar y verificar los JWT, generada de forma segura. */
    private final SecretKey key;

    /** Tiempo de expiración del token en milisegundos (10 horas en este caso, 36,000,000 ms). */
    private static final long EXPIRATION_TIME = 36000000;

    /**
     * Constructor que inicializa la clave secreta de firma utilizando el algoritmo HS256.
     */
    public TokenManager() {
        // Genera una clave segura para la firma
        this.key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    }

    /**
     * Crea y firma un nuevo JWT para el usuario especificado.
     * <p>
     * <b>Estructura del token:</b>
     * <ul>
     * <li>Subject (sub): ID del usuario.</li>
     * <li>Issued At (iat): Fecha de creación.</li>
     * <li>Expiration (exp): Fecha de expiración (tiempo actual + 10 horas).</li>
     * </ul>
     *
     * @param idUser El ID único del usuario para el campo 'Subject'.
     * @return El JWT firmado y compactado como una cadena de texto.
     */
    public String issueToken(String idUser){
        return Jwts.builder()
                .setSubject(idUser)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
                .signWith(key)
                .compact();
    }

    /**
     * Valida si un JWT es auténtico (firmado correctamente, no expirado) y si corresponde al usuario esperado.
     *
     * @param token La cadena JWT a validar.
     * @param idUser El ID de usuario que se espera encontrar en el campo 'Subject' del token.
     * @return {@code true} si el token es válido y el 'Subject' coincide, {@code false} en caso contrario (incluyendo expiración).
     */
    public boolean validarToken(String token, String idUser){
        try{
            // Parsea el token usando la clave de firma
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(this.key)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            // Verifica que el 'Subject' (ID de usuario) coincida
            return claims.getSubject().equals(idUser);

        }catch (JwtException | IllegalArgumentException e){
            // Captura si el token está expirado, es inválido (firma errónea) o si es nulo/vacío
            return false;
        }
    }
}