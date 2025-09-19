package ra.md4_ss07_ex01.model.service;

import org.springframework.stereotype.Service;
import ra.md4_ss07_ex01.model.entity.Product;

import java.util.List;

@Service
public interface ProductService {
    List<Product> findAll();
    void save(Product product);
    List<Product> findByName(String name);
    void deleteById(int id);
    void update(Product product);
    Product findById(int id);
}
