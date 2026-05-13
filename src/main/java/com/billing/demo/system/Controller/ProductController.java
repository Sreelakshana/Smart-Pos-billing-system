package com.billing.demo.system.Controller;


import com.billing.demo.system.Service.ProductService;
import com.billing.demo.system.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/add-product")
    public String addPage() {
        return "add-product";
    }

    @PostMapping("/saveProduct")
    public String saveProduct(Product product) {
        service.saveProduct(product);
        return "redirect:/view-products";
    }

    @GetMapping("/view-products")
    public String viewProducts(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "view-products";
    }

    @GetMapping("/delete-product/{id}")
    public String deleteProduct(@PathVariable int id) {
        service.deleteProduct(id);
        return "redirect:/view-products";
    }

    @GetMapping("/edit-product/{id}")
    public String editProduct(@PathVariable int id, Model model) {

        Product product = service.getProductById(id);

        if (product == null) {
            return "redirect:/view-products";
        }

        model.addAttribute("product", product);

        return "edit-product";
    }

    @PostMapping("/updateProduct")
    public String updateProduct(Product product) {
        service.updateProduct(product);
        return "redirect:/view-products";
    }

    @GetMapping("/search-product")
    public String searchProduct(@RequestParam String keyword, Model model) {
        model.addAttribute("products",service.searchProducts(keyword));
        return "view-products";
    }
}

