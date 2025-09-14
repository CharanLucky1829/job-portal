package com.job_portal.Security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import io.jsonwebtoken.Jwts;
import java.util.Date;

@Component
public class JWTUtil {
    private final String jwtsecret="secretkey";
    private final long jwtExpiration=864000000;

    public String generateToken(Authentication authentication){
        String username=authentication.getName();
        Date now = new Date();
        Date expiry=new Date(now.getTime()+jwtExpiration);

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expiry)
                .signWith(SignatureAlgorithm.HS512,jwtsecret).compact();
    }
    public String getUserNameFromToken(String token){
        return Jwts.parser().setSigningKey(jwtsecret).parseClaimsJws(token).getBody().getSubject();
    }

    public  boolean validateToken(String token){
        try{
            Jwts.parser().setSigningKey(jwtsecret).parseClaimsJws(token);
            return true;
        }catch (JwtException | IllegalArgumentException e){
            return false;
        }
    }
}
