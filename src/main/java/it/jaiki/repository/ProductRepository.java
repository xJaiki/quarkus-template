package it.jaiki.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import it.jaiki.model.Product;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProductRepository implements PanacheRepository<Product> {
}
