package ra.md4_ss07_ex01.model.repository;

import org.springframework.stereotype.Repository;
import ra.md4_ss07_ex01.model.entity.Product;

import java.util.List;

@Repository
public interface ProductRepository {
    List<Product> findAll();
    void save(Product product);
    List<Product> findByName(String name);
    void update(Product product);
    Product findById(int id);
    void delete(int id);
}
