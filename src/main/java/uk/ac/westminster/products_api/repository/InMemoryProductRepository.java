package uk.ac.westminster.products_api.repository;

import org.springframework.stereotype.Repository;
import uk.ac.westminster.products_api.DigitalProduct;
import uk.ac.westminster.products_api.PhysicalProduct;
import uk.ac.westminster.products_api.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> storage = new HashMap<>();
    private Long nextId = 1L;
    public InMemoryProductRepository(){
            save(new DigitalProduct(
                    nextId++,"Clean Code (E-book)",29.99,"/downloads/clean-zcode.pdf",4.2
            ));

            save(new PhysicalProduct(
                    nextId++,"Laptop",1999.99,2.5,"61cm x 41cm x 18cm"
            ));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Product save(Product product) {
        if (product.getId() == null) {
            product.setId(nextId++);
        }
        storage.put(product.getId(), product);
        return product;
    }

    @Override
    public void delete(Long id) {
        storage.remove(id);
    }
}