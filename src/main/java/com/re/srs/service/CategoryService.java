package com.re.srs.service;

import com.re.srs.model.Category;
import com.re.srs.repository.CategoryRepository;
import com.re.srs.repository.ProductRepository;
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
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục"));
    }

    public void save(Category category) {
        categoryRepository.save(category);
    }

    public void delete(Long id) {
        long productCount = productRepository.countByCategoryId(id);

        if (productCount > 0) {
            throw new RuntimeException("Không thể xóa danh mục vì đang có sản phẩm");
        }

        categoryRepository.deleteById(id);
    }
}
