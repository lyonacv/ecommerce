package com.lyon.ecommerce.rest;

import com.lyon.ecommerce.record.Category;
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
 * Class has to test the web service CategoryRest
 */
@SpringBootTest
@AutoConfigureRestTestClient
public class CategoryRestTest {

    @Autowired
    private RestTestClient restTestClient;

    /**
     * Method has to test GET categories
     */
    @Test
    void testGetCategories() {
        restTestClient.get()
                .uri("/api/categories")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(List.class)
                .consumeWith(results -> {
                    Assertions.assertThat(results.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                    Assertions.assertThat(results.getResponseBody()).isNotEmpty();
                });
    }

    /**
     * Method has to test GET CategoryById
     */
    @Test
    void testGetCategoryById() {
        restTestClient.get()
                .uri("/api/category/1")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(Category.class)
                .consumeWith(results -> {
                    Assertions.assertThat(results.getStatus().value()).isEqualTo(HttpStatus.OK.value());
                    Assertions.assertThat(results.getResponseBody()).isNotNull();
                });
    }

    /**
     * Method has to test POST category
     */
    @Test
    public void testSaveCategory() {
        Category category = new Category(null, "Hot Drinks", "Chocolate, coffee and tea");
        restTestClient.post()
                .uri("/api/category")
                .contentType(MediaType.APPLICATION_JSON)
                .body(category)
                .exchange()
                .expectStatus()
                .isCreated()
                .expectBody(Category.class)
                .consumeWith( response -> {
                   Assertions.assertThat(response.getStatus().value()).isEqualTo(HttpStatus.CREATED.value());
                   Category category1 = response.getResponseBody();
                   Assertions.assertThat(category1).isNotNull();
                   Assertions.assertThat(category1.id()).isNotNull();
                   Assertions.assertThat(category1.name()).isEqualTo(category.name());
                   Assertions.assertThat(category1.description()).isEqualTo(category.description());
                });
    }

    /**
     * Method has to test PUT category
     */
    @Test
    public void testUpdateCategory() {
        Category category = new Category(1L, "Electronics", "Laptop, phone and TV");
        restTestClient.put()
                .uri("/api/category")
                .contentType(MediaType.APPLICATION_JSON)
                .body(category)
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(Category.class)
                .consumeWith( response -> {
                    Assertions.assertThat(response.getStatus().value()).isEqualTo(200);
                    Category category1 = response.getResponseBody();
                    Assertions.assertThat(category1).isNotNull();
                    Assertions.assertThat(category1.id()).isEqualTo(category.id());
                    Assertions.assertThat(category1.name()).isEqualTo(category.name());
                    Assertions.assertThat(category1.description()).isEqualTo(category.description());
                });
    }

    /**
     * Methode has to test DELETE Category
     */
    @Test
    public void testDeleteCategory() {
        restTestClient.delete()
                .uri("/api/category/5")
                .exchange()
                .expectStatus()
                .isOk()
                .expectBody(String.class)
                .consumeWith(results -> {
                    Assertions.assertThat(results.getStatus().value()).isEqualTo(200);
                    Assertions.assertThat(results.getResponseBody()).isNotNull();
                });
    }
}
