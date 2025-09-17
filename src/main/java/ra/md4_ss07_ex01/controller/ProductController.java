package ra.md4_ss07_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ra.md4_ss07_ex01.model.entity.Product;
import ra.md4_ss07_ex01.model.service.ProductService;
import ra.md4_ss07_ex01.model.service.impl.CategoryServiceImpl;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryServiceImpl categoryService;

    @GetMapping
    public String findAll(Model model) {
        model.addAttribute("products", productService.findAll());
        return "listProducts";
    }

    @GetMapping("/add")
    public String addProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.findAll());
        return "addProduct";
    }

    @PostMapping("/add")
    public String addProduct(@ModelAttribute("product") Product product, Model model) {
        if (product.getProductName() == null || product.getProductName().trim().isEmpty()) {
            model.addAttribute("emptyError", true);
            model.addAttribute("categories", categoryService.findAll());
            return "addProduct";
        }
        if (!(productService.findByName(product.getProductName())).isEmpty()) {
            model.addAttribute("existError", true);
            model.addAttribute("categories", categoryService.findAll());
            return "addProduct";
        }
        productService.save(product);
        return "redirect:/products";
    }
}
