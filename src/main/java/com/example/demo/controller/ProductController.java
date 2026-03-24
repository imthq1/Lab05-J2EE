package com.example.demo.controller;

import com.example.demo.dto.ProductDTO;
import com.example.demo.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "products/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new ProductDTO());
        model.addAttribute("categories", new String[]{"Điện thoại", "Laptop"});
        return "products/form";
    }

    @PostMapping
    public String createProduct(@Valid @ModelAttribute("product") ProductDTO productDTO,
                                BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", new String[]{"Điện thoại", "Laptop"});
            return "products/form";
        }

        productService.createProduct(productDTO);
        return "redirect:/products";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        ProductDTO product = productService.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("categories", new String[]{"Điện thoại", "Laptop"});
        return "products/form";
    }

    @PostMapping("/update/{id}")
    public String updateProduct(@PathVariable Long id,
                                @Valid @ModelAttribute("product") ProductDTO productDTO,
                                BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("categories", new String[]{"Điện thoại", "Laptop"});
            return "products/form";
        }

        productService.updateProduct(id, productDTO);
        return "redirect:/products";
    }

    @PostMapping("/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "redirect:/products";
    }
}