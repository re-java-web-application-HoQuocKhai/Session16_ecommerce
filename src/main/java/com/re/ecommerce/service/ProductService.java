package com.re.ecommerce.service;

import com.re.ecommerce.dto.ProductSearchDTO;
import com.re.ecommerce.entity.Product;
import com.re.ecommerce.repository.ProductRepository;
import com.re.ecommerce.repository.ProductSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> findAll(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product save(Product product) {
        return productRepository.save(product);
    }

    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    public Page<Product> search(ProductSearchDTO searchDTO, Pageable pageable) {
        Specification<Product> spec = ProductSpecification.buildSearch(searchDTO);
        return productRepository.findAll(spec, pageable);
    }
}
