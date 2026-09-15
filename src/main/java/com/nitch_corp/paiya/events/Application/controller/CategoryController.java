package com.nitch_corp.paiya.events.Application.controller;

import com.nitch_corp.paiya.events.Application.service.CategoryService;
import com.nitch_corp.paiya.events.domain.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/event-categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*", maxAge = 3600)
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCategories() {
        List<Category> categories = categoryService.getAllCategories();

        List<Map<String, Object>> content = categories.stream().map(c -> {
            Map<String, Object> map = new HashMap<>();
            map.put("uuid", c.getTrackingId().toString());
            map.put("name", c.getName());
            return map;
        }).toList();

        Map<String, Object> response = new HashMap<>();
        response.put("content", content);
        response.put("totalPages", 1);
        response.put("totalElements", content.size());

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createCategory(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Category category = categoryService.createCategory(name.trim());
        Map<String, Object> result = new HashMap<>();
        result.put("uuid", category.getTrackingId().toString());
        result.put("name", category.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PutMapping("/{trackingId}")
    public ResponseEntity<Map<String, Object>> updateCategory(
            @PathVariable UUID trackingId,
            @RequestBody Map<String, String> body) {
        String name = body.get("name");
        if (name == null || name.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Category category = categoryService.updateCategory(trackingId, name.trim());
        Map<String, Object> result = new HashMap<>();
        result.put("uuid", category.getTrackingId().toString());
        result.put("name", category.getName());
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{trackingId}")
    public ResponseEntity<Void> deleteCategory(@PathVariable UUID trackingId) {
        categoryService.deleteCategory(trackingId);
        return ResponseEntity.noContent().build();
    }
}
