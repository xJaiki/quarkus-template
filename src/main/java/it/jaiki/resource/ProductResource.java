package it.jaiki.resource;

import it.jaiki.model.Product;
import it.jaiki.service.ProductService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/api/products")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductResource {

    @Inject
    ProductService productService;

    @GET
    @RolesAllowed({"user", "admin"})
    public List<Product> getAll() {
        return productService.getAll();
    }

    @GET
    @Path("/{id}")
    @RolesAllowed({"user", "admin"})
    // Ora restituisce direttamente il prodotto. L'errore 404 è gestito globalmente.
    public Product getById(@PathParam("id") Long id) {
        return productService.findById(id);
    }

    @POST
    @RolesAllowed("admin")
    public Response create(Product product) {
        Product createdProduct = productService.create(product);
        // Restituiamo 201 Created con l'oggetto creato
        return Response.status(Response.Status.CREATED).entity(createdProduct).build();
    }

    @PUT
    @Path("/{id}")
    @RolesAllowed("admin")
    // Restituisce il prodotto aggiornato
    public Product update(@PathParam("id") Long id, Product productData) {
        return productService.update(id, productData);
    }

    @DELETE
    @Path("/{id}")
    @RolesAllowed("admin")
    public Response delete(@PathParam("id") Long id) {
        productService.delete(id);
        return Response.noContent().build();
    }
}
