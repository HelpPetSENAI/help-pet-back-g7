package helppet.com.config.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;

@Service
public class TokenService {

    @Value("${api.security.token.secret_key}")
    private String secret_key;

    public Claims validateToken(String token) {
        return Jwts.parser()
            .setSigningKey(secret_key)
            .parseClaimsJws(token)
            .getBody();
    }
}
