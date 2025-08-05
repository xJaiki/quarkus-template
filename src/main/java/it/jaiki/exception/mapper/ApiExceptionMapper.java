package it.jaiki.exception.mapper;
import it.jaiki.data.ErrorResponse;
import it.jaiki.exception.ApiException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ApiExceptionMapper implements ExceptionMapper<ApiException> {
    @Override
    public Response toResponse(ApiException exception) {
        return Response.status(exception.status)
                .entity(ErrorResponse.of(exception.getMessage()))
                .build();
    }
}