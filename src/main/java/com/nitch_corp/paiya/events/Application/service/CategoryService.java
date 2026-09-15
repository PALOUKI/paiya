package com.nitch_corp.paiya.events.Application.service;

import com.nitch_corp.paiya.events.domain.model.Category;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<Category> getAllCategories();
    Category createCategory(String name);
    Category updateCategory(UUID trackingId, String name);
    void deleteCategory(UUID trackingId);
}
