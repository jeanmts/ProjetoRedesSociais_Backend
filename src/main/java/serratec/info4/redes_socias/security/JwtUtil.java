package serratec.info4.redes_socias.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${auth.jwt-secret}")
    private String jwtSecret;

    @Value("${auth.jwt-expiration-miliseg}")
    private Long jwtExpirationMiliseg;

    private SecretKey secretKey;

    // --- 1. INICIALIZAÇÃO SEGURA (CORREÇÃO DO ERRO DE ASSINATURA) ---
    @PostConstruct
    public void init() {
        // Decodifica a chave Base64 do properties (Isso resolve o SignatureException)
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }

    // --- 2. MÉTODOS GENÉRICOS DE EXTRAÇÃO (QUE VOCÊ SENTIU FALTA) ---

    /**
     * Extrai qualquer informação do token usando uma função resolver.
     * Exemplo de uso: jwtUtil.extractClaim(token, Claims::getSubject);
     */
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    /**
     * Extrai todos os dados (Claims) do token.
     * Lança exceção se o token for inválido ou a assinatura não bater.
     */
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(secretKey)
                .build()
                .parseClaimsJws(token) // Aqui valida a assinatura automaticamente
                .getBody();
    }

    // --- 3. HELPERS DE EXTRAÇÃO COMUNS ---

    public String getUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Date getExpirationDate(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // --- 4. GERAÇÃO DE TOKENS ---

    // Token padrão para Login (usa o tempo do application.properties)
    public String generateToken(String username) {
        return createToken(new HashMap<>(), username, jwtExpirationMiliseg);
    }

    // Token customizado (ex: Recuperação de Senha com tempo específico)
    // Se quiser passar 1 hora, passe: 3600000L
    public String generateRecoveryToken(String email, Long expirationInMillis) {
        return createToken(new HashMap<>(), email, expirationInMillis);
    }

    // Método privado que constrói o token de fato
    private String createToken(Map<String, Object> claims, String subject, Long expirationTime) {
        return Jwts.builder()
                .setClaims(claims)
                .setSubject(subject) // Email vai aqui
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }

    // --- 5. VALIDAÇÃO ---

    public boolean isValidToken(String token) {
        try {
            // Tenta ler o usuário e a expiração. Se falhar (assinatura errada), cai no catch.
            String username = getUsername(token);
            return (username != null && !isTokenExpired(token));
        } catch (Exception e) {
            return false;
        }
    }

    private boolean isTokenExpired(String token) {
        return getExpirationDate(token).before(new Date());
    }
}