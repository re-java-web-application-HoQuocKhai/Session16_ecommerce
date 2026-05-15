package com.re.ecommerce.service;

import com.re.ecommerce.entity.Category;
import com.re.ecommerce.repository.CategoryRepository;
import com.re.ecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    public void deleteById(Long id) {
        long count = productRepository.countByCategoryId(id);
        if (count > 0) {
            throw new IllegalStateException("Danh mục đang có sản phẩm, không thể xóa!");
        }
        categoryRepository.deleteById(id);
    }
}
