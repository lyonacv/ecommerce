package com.lyon.ecommerce.rest;

import com.lyon.ecommerce.record.Category;
import com.lyon.ecommerce.record.Product;
import com.lyon.ecommerce.record.Rating;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.client.RestTestClient;

import java.util.List;

/**
 * Class has to test the web service ProductRest
 */
@SpringBootTest
@AutoConfigureRestTestClient
public class ProductRestTest {

    @Autowired
    private RestTestClient restTestClient;

    /**
     * Methode has to test GET products
     */
    @Test
    public void testGetProducts() {
        restTestClient.get()
                .uri("/api/products")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(List.class)
                .consumeWith( response -> {
                    Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                    Assertions.assertThat(response.getResponseBody()).isNotEmpty();
                });
    }

    /**
     * Method has to test GET product by id
     */
    @Test
    public void testGetProductById() {
        restTestClient.get()
                .uri("/api/product/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(Product.class)
                .consumeWith(response -> {
                   Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                   Assertions.assertThat(response.getResponseBody()).isNotNull();
                });
    }

    /**
     * Methode has to test POST product
     */
    @Test
    public void testSaveProduct() {
        Rating rating = new Rating(1L, 2.4, 1);
        Category category = new Category(1L, "Electronics", "Laptop, phone and TV");
        Product product = new Product(null,"Iphone","",10.0,"iphone",rating,category);
        restTestClient.post()
                .uri("/api/product")
                .contentType(MediaType.APPLICATION_JSON)
                .body(product)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody(Product.class)
                .consumeWith(response -> {
                    Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.CREATED.value());
                    Product product1 = response.getResponseBody();
                    Assertions.assertThat(product1).isNotNull();
                    Assertions.assertThat(product1.id()).isNotNull();
                    Assertions.assertThat(product1.title()).isEqualTo(product.title());
                });
    }

    /**
     * Methode has to test PUT product
     */
    @Test
    public void testUpdateProduct() {
        Rating rating = new Rating(1L, 2.4, 1);
        Category category = new Category(1L, "Electronics", "Laptop, phone and TV");
        Product product = new Product(2L,"Iphone","",10.0,"iphone",rating,category);
        restTestClient.put()
                .uri("/api/product")
                .contentType(MediaType.APPLICATION_JSON)
                .body(product)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(Product.class)
                .consumeWith(response -> {
                    Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                    Product product1 = response.getResponseBody();
                    Assertions.assertThat(product1).isNotNull();
                    Assertions.assertThat(product1.id()).isEqualTo(product.id());
                    Assertions.assertThat(product1.title()).isEqualTo(product.title());
                });
    }

    /**
     * Method has to test DELETE product
     */
    @Test
    public void testDeleteProduct() {
        restTestClient.delete()
                .uri("/api/product/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .consumeWith(response -> {
                    Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                    Assertions.assertThat(response.getResponseBody()).isNotNull();
                });
    }
}
