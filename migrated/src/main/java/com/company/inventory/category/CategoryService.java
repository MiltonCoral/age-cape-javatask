package com.company.inventory.category;

import com.company.inventory.category.model.Category;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    public List<Category> findAll() {
        return List.of(
            new Category(1L, "Electronics"),
            new Category(2L, "Furniture"),
            new Category(3L, "Office Supplies")
        );
    }
}
