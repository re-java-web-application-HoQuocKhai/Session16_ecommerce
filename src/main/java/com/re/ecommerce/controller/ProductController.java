package com.re.ecommerce.controller;

import com.re.ecommerce.dto.ProductSearchDTO;
import com.re.ecommerce.entity.Product;
import com.re.ecommerce.service.CategoryService;
import com.re.ecommerce.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    @GetMapping
    public String list(@ModelAttribute ProductSearchDTO searchDTO,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "8") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> productPage = productService.search(searchDTO, pageable);
        model.addAttribute("products", productPage);
        model.addAttribute("searchDTO", searchDTO);
        model.addAttribute("categories", categoryService.findAll());
        return "products/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.findById(id));
        return "products/detail";
    }
}
