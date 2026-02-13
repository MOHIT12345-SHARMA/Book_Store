package service;

import entity.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import repository.CategoryRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public Category create(Category category) {
        return categoryRepository.save(category);
    }

    public List<Category> getAll() {
        return categoryRepository.findAll();
    }

    public Category getById(Integer id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
    }

    public Category update(Integer id, Category category) {
        Category c = getById(id);
        c.setCategoryName(category.getCategoryName());
        c.setDescription(category.getDescription());
        return categoryRepository.save(c);
    }

    public void delete(Integer id) {
        categoryRepository.deleteById(id);
    }
}
