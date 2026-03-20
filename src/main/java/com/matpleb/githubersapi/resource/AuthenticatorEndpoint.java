package com.matpleb.githubersapi.resource;

import com.matpleb.githubersapi.model.Credentials;
import com.matpleb.githubersapi.security.SimpleKeyGenerator;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.security.Key;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Path("/login")
public class AuthenticatorEndpoint {

    private final SimpleKeyGenerator keyGenerator = new SimpleKeyGenerator();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response authenticate(Credentials creds) {

        if (creds == null || creds.getLogin() == null || creds.getPassword() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Login ou mot de passe manquant")
                    .build();
        }

        if (isValidUser(creds.getLogin(), creds.getPassword())) {
            String token = issueToken(creds.getLogin());

            return Response.ok()
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .entity("Connexion réussie")
                    .build();
        }

        return Response.status(Response.Status.UNAUTHORIZED)
                .entity("Login ou mot de passe incorrect")
                .build();
    }

    private boolean isValidUser(String login, String password) {
        return "wilder".equals(login) && "wcs12345".equals(password);
    }

    private String issueToken(String login) {
        Key key = keyGenerator.generateKey();

        return Jwts.builder()
                .setSubject(login)
                .setIssuer("githuber-api")
                .setIssuedAt(new Date())
                .setExpiration(Date.from(
                        LocalDateTime.now()
                                .plusHours(2)
                                .atZone(ZoneId.systemDefault())
                                .toInstant()
                ))
                .signWith(SignatureAlgorithm.HS512, key)
                .compact();
    }
}
