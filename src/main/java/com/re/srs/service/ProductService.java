package com.re.srs.service;

import com.re.srs.model.Product;
import com.re.srs.repository.ProductRepository;
import com.re.srs.repository.ProductSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> search(
            String keyword,
            BigDecimal minPrice,
            BigDecimal maxPrice,
            Long categoryId,
            int page
    ) {
        Pageable pageable = PageRequest.of(page, 5, Sort.by("id").descending());

        return productRepository.findAll(
                ProductSpecification.filter(keyword, minPrice, maxPrice, categoryId),
                pageable
        );
    }

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm"));
    }

    public void save(Product product) {
        productRepository.save(product);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}
