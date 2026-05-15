package com.re.ecommerce.repository;

import com.re.ecommerce.dto.ProductSearchDTO;
import com.re.ecommerce.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public class ProductSpecification {

    public static Specification<Product> buildSearch(ProductSearchDTO dto) {
        Specification<Product> spec = (root, query, cb) -> cb.conjunction();

        if (dto.getKeyword() != null && !dto.getKeyword().trim().isEmpty()) {
            spec = spec.and((root, query, cb) ->
                    cb.like(cb.lower(root.get("name")), "%" + dto.getKeyword().toLowerCase() + "%"));
        }

        if (dto.getCategoryId() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("category").get("id"), dto.getCategoryId()));
        }

        if (dto.getMinPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.greaterThanOrEqualTo(root.get("price"), dto.getMinPrice()));
        }

        if (dto.getMaxPrice() != null) {
            spec = spec.and((root, query, cb) ->
                    cb.lessThanOrEqualTo(root.get("price"), dto.getMaxPrice()));
        }

        return spec;
    }
}
