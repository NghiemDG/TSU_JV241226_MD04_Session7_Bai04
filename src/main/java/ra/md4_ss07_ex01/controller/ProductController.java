package ra.md4_ss07_ex01.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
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

    @GetMapping("/edit/{id}")
    public String editProduct(Model model, @PathVariable int id) {
        model.addAttribute("product", productService.findById(id));
        model.addAttribute("categories", categoryService.findAll());
        return "editProduct";
    }

    @PostMapping("/edit/{id}")
    public String editProduct(@ModelAttribute("product") Product product,
                              @RequestParam("category.cateId") int categoryId, Model model, @PathVariable int id) {
        if (product.getProductName() == null || product.getProductName().trim().isEmpty()) {
            model.addAttribute("emptyError", true);
            model.addAttribute("categories", categoryService.findAll());
            return "editProduct";
        }
        if (!(productService.findByName(product.getProductName())).isEmpty() && !product.getProductName().equals(productService.findById(id).getProductName()) ) {
            model.addAttribute("existError", true);
            model.addAttribute("categories", categoryService.findAll());
            return "editProduct";
        }
        product.setCategory(categoryService.findById(categoryId));
        productService.update(product);
        return "redirect:/products";

    }

    @GetMapping("/delete/{id}")
    public String deleteProduct(Model model, @PathVariable int id) {
        productService.deleteById(id);
        return "redirect:/products";
    }
}
