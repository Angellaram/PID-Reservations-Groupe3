
package be.icc.bxl.reservations.category.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import be.icc.bxl.reservations.category.entity.Category;
import be.icc.bxl.reservations.category.repository.CategoryRepository;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();

        categoryRepository.findAll().forEach(categories::add);

        return categories;
    }

    public Category getCategory(long id) {
        return categoryRepository.findById(id).orElse(null);
    }

    public void addCategory(Category category) {
        categoryRepository.save(category);
    }

    public void updateCategory(long id, Category category) {
        Category existing = getCategory(id);

        if (existing != null) {
            existing.setName(category.getName());
            existing.setDescription(category.getDescription());

            categoryRepository.save(existing);
        }
    }

    public void deleteCategory(long id) {
        categoryRepository.deleteById(id);
    }
}
