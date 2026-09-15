package com.nitch_corp.paiya.events.Application.service.ImplService;

import com.nitch_corp.paiya.events.Application.service.CategoryService;
import com.nitch_corp.paiya.events.domain.model.Category;
import com.nitch_corp.paiya.events.infrastructure.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category createCategory(String name) {
        Category category = Category.builder()
                .trackingId(UUID.randomUUID())
                .name(name)
                .build();
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(UUID trackingId, String name) {
        Category category = categoryRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new IllegalArgumentException("Categorie non trouvee: " + trackingId));
        category.setName(name);
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(UUID trackingId) {
        Category category = categoryRepository.findByTrackingId(trackingId)
                .orElseThrow(() -> new IllegalArgumentException("Categorie non trouvee: " + trackingId));
        categoryRepository.delete(category);
    }
}
