package com.example.productcatalog.controller;

import com.example.productcatalog.entity.Product;
import com.example.productcatalog.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/addProduct")
    public String addProductForm(Model model) {
        model.addAttribute("product", new Product());
        return "add-product";
    }

    @PostMapping("/addProduct")
    public String saveProduct(@ModelAttribute Product product) {
        service.saveProduct(product);
        return "redirect:/displayProduct";
    }

    @GetMapping("/displayProduct")
    public String displayProducts(Model model,
                                  @RequestParam(name = "category", required = false) String category) {
        List<Product> products = (category == null || category.isBlank())
                ? service.getAllProducts()
                : service.getProductsByCategory(category);
        model.addAttribute("products", products);
        model.addAttribute("category", category == null ? "" : category);
        return "display-product";
    }
}
