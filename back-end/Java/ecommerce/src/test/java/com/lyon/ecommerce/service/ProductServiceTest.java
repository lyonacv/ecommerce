package com.lyon.ecommerce.service;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.beans.ProductBean;
import com.lyon.ecommerce.beans.RatingBean;
import com.lyon.ecommerce.entity.Category;
import com.lyon.ecommerce.entity.Product;
import com.lyon.ecommerce.entity.Rating;
import com.lyon.ecommerce.mapping.CategoryEntityMapper;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.mapping.ProductEntityMapper;
import com.lyon.ecommerce.mapping.RatingEntityMapper;
import com.lyon.ecommerce.repository.ProductRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

/**
 * class has to test le service Product service
 */
@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService = new ProductService();

    @InjectMocks
    private Mapper<Product, ProductBean> productEntityMapper = Mockito.spy(ProductEntityMapper.class);

    @Spy
    private Mapper <Category, CategoryBean> categoryEntityMapper = new CategoryEntityMapper();

    @Spy
    private Mapper <Rating, RatingBean> ratingEntityMapper = new RatingEntityMapper();


    @BeforeEach
    public void init() {
        MockitoAnnotations.openMocks(this);
    }

    /**
     * Method has to test getProductBeans
     */
    @Test
    public void testGetProductBeans() {
        List<Product> products = new ArrayList<>();
        Rating rating = new Rating();
        rating.setRate(Double.valueOf("4.9"));
        rating.setCount(5);

        Category category = new Category();
        category.setId(1L);
        category.setName("Drinks hot");
        category.setDescription("tea, chocolat");

        Product product = new Product();
        product.setTitle("Tea");
        product.setDescription("");
        product.setImage("");
        product.setPrice(4.0);
        product.setQuantite(6);
        product.setRating(rating);
        product.setCategory(category);
        products.add(product);
        productRepository.save(product);
        Mockito.verify(productRepository).save(product);
        Mockito.when(productRepository.findAll()).thenReturn(products);
        List<ProductBean> productBeans = productService.getProductBeans();
        Assertions.assertThat(productBeans).isNotEmpty();
        Assertions.assertThat(productBeans).extracting(ProductBean::getTitle).containsOnly(product.getTitle());
    }
}
