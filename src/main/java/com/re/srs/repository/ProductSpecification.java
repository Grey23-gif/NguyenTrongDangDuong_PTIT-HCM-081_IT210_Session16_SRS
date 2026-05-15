package com.re.srs.repository;

import com.re.srs.model.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {

    public static Specification<Product> filter(
            String keyword,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Long categoryId
    ) {
        return (root, query, cb) -> {
            var predicate = cb.conjunction();

            if (keyword != null && !keyword.isBlank()) {
                predicate = cb.and(
                        predicate,
                        cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%")
                );
            }

            if (minPrice != null) {
                predicate = cb.and(predicate, cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            }

            if (maxPrice != null) {
                predicate = cb.and(predicate, cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }

            if (categoryId != null) {
                predicate = cb.and(predicate, cb.equal(root.get("category").get("id"), categoryId));
            }

            return predicate;
        };
    }
}