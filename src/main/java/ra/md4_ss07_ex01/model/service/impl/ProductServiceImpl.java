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
}
