package ra.md4_ss07_ex01.model.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.md4_ss07_ex01.model.entity.Product;
import ra.md4_ss07_ex01.model.repository.ProductRepository;
import ra.md4_ss07_ex01.model.repository.impl.ProductRepoImpl;
import ra.md4_ss07_ex01.model.service.ProductService;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepoImpl productRepo;

    @Override
    public List<Product> findAll() {
        return productRepo.findAll();
    }

    @Override
    public void save(Product product) {
        productRepo.save(product);
    }

    @Override
    public List<Product> findByName(String name) {
        return productRepo.findByName(name);
    }

    @Override
    public void deleteById(int id) {
        productRepo.delete(id);
    }

    @Override
    public void update(Product product) {
        productRepo.update(product);
    }

    @Override
    public Product findById(int id) {
        return productRepo.findById(id);
    }
}
