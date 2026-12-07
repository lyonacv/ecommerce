package com.lyon.ecommerce.service;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.entity.Category;
import com.lyon.ecommerce.mapping.CategoryEntityMapper;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.repository.CategoryRepository;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;

/**
 * Class has to test le service CategoryService
 */
@ExtendWith(MockitoExtension.class)
public class CategoryServiceTest {

    @InjectMocks
    private CategoryService categoryService = new CategoryService();

    @Mock
    private CategoryRepository categoryRepository;

    @Spy
    private Mapper<Category, CategoryBean> categoryEntityMapper = new CategoryEntityMapper();



    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Method has to test getCategoryBeans
     */
    @Test
    public void testGetCategoryBeans() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Drinks hot");
        category.setDescription("tea, chocolat");
        List<Category> categories = new ArrayList<>();
        categories.add(category);
        categoryRepository.save(category);
        Mockito.verify(categoryRepository).save(category);
        Assertions.assertThat(categoryRepository.findAll()).isEqualTo(Collections.EMPTY_LIST);
        Mockito.when(categoryRepository.count()).thenReturn(category.getId());
        Mockito.when(categoryRepository.findAll()).thenReturn(categories);
        Assertions.assertThat(categoryRepository.count()).isEqualTo(category.getId());
        List<CategoryBean> categoryBeans = categoryService.getCategoryBeans();
        Assertions.assertThat(categoryBeans).isNotEmpty();
        Assertions.assertThat(categoryBeans).extracting(CategoryBean::getName).containsOnly(category.getName());
    }

    /**
     * Method has to test getCategoryById
     */
    @Test
    public void testGetCategoryById() {
        Category category = new Category();
        category.setId(1L);
        category.setName("Drinks hot");
        category.setDescription("tea, chocolat");
        List<Category> categories = new ArrayList<>();
        categories.add(category);
        categoryRepository.save(category);
        Mockito.verify(categoryRepository).save(category);
        Assertions.assertThat(categoryRepository.findAll()).isEqualTo(Collections.EMPTY_LIST);
        Mockito.when(categoryRepository.findById(anyLong())).thenReturn(categories.stream().findAny());
        CategoryBean categoryBean = categoryService.getCategoryById(anyLong());
        Assertions.assertThat(categoryBean).isNotNull();
        Assertions.assertThat(categoryBean.getName()).isEqualTo(category.getName());
        Assertions.assertThat(categoryBean.getDescription()).isEqualTo(category.getDescription());
    }

}
