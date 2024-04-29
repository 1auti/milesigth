package ar.com.algtech.domain.commons;

import java.security.Key;
import java.util.function.Function;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtDecoder {

    private JwtDecoder() {
    }

    private static  final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);


    public static String extractUsuario(String token) {
        return extractClaims(token,Claims::getSubject);
    }

    public static <T> T extractClaims(String token, Function<Claims,T> claimsResolver) {
        final Claims claims = decodeToken(token);
        return claimsResolver.apply(claims);
    }


    public static Claims decodeToken(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public static boolean verifyToken(String token) {
        try {
            Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            // Token verification failed
            return false;
        }
    }
}
