package it.jaiki.resource;

import io.quarkus.elytron.security.common.BcryptUtil;
import io.smallrye.jwt.build.Jwt;
import it.jaiki.data.LoginRequest;
import it.jaiki.model.User;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.Duration;
import java.util.HashSet;

@Path("/api/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthResource {

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    @POST
    @Path("/register")
    @PermitAll
    public Response register(LoginRequest request) {

        if (User.find("username", request.username).firstResult() != null) {
            return Response.status(Response.Status.CONFLICT).entity("Username already exists").build();
        }

        User.add(request.username, request.password, "user");
        return Response.status(Response.Status.CREATED).build();
    }

    @POST
    @Path("/login")
    @PermitAll
    public Response login(LoginRequest request) {
        User user = User.find("username", request.username).firstResult();

        if (user == null || !BcryptUtil.matches(request.password, user.password)) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("Invalid credentials").build();
        }

        String token = Jwt.issuer(issuer)
                .upn(user.username) // User Principal Name
                .groups(new HashSet<>(java.util.Arrays.asList(user.role.split(","))))
                .expiresIn(Duration.ofHours(1)) // Scadenza del token
                .sign();

        return Response.ok(java.util.Collections.singletonMap("token", token)).build();
    }
}
