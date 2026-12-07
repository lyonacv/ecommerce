package com.lyon.ecommerce.repository;

import com.lyon.ecommerce.entity.Category;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class CategoryRepositoryTest {

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    public void testCategoryFindName() {
        Category category = new Category();
        category.setName("Drinks hot");
        category.setDescription("tea, chocolat");
        entityManager.persist(category);
        List<Category> categories= categoryRepository.findByName(category.getName());
        assertThat(categories).isNotEmpty();
        assertThat(categories).extracting(Category::getName).containsOnly(category.getName());
    }


}
