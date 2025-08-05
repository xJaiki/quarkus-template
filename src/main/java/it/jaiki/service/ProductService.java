package it.jaiki.service;

import it.jaiki.exception.ApiException;
import it.jaiki.model.Product;
import it.jaiki.repository.ProductRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.core.Response;

import java.util.List;

@ApplicationScoped
public class ProductService {

    @Inject
    ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.listAll();
    }

    public Product findById(Long id) {
        return productRepository.findByIdOptional(id)
                .orElseThrow(() -> new ApiException(Response.Status.NOT_FOUND, "Product with id " + id + " not found."
                ));
    }

    @Transactional
    public Product create(Product product) {
        productRepository.persist(product);
        return product;
    }

    @Transactional
    public Product update(Long id, Product productData) {
        Product product = findById(id);
        product.name = productData.name;
        product.description = productData.description;
        product.price = productData.price;
        productRepository.persist(product);
        return product;
    }

    @Transactional
    public void delete(Long id) {
        if (!productRepository.deleteById(id)) {
            throw new ApiException(Response.Status.NOT_FOUND, "Product with id " + id + " not found.");
        }
    }
}
