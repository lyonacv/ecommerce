package com.lyon.ecommerce;

import com.lyon.ecommerce.entity.Category;
import com.lyon.ecommerce.entity.Product;
import com.lyon.ecommerce.entity.Rating;
import com.lyon.ecommerce.repository.CategoryRepository;
import com.lyon.ecommerce.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@SpringBootApplication
@RestController
public class EcommerceApplication {

	private static final Logger logger = LoggerFactory.getLogger(EcommerceApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}

	/**
	 * Method to init Repositories Category and Product
	 * @param categoryRepository Repository Category
	 * @param productRepository Repository Product
	 * @return bean object
	 */
	@Bean
	public CommandLineRunner initRepository(CategoryRepository categoryRepository, ProductRepository productRepository) {
		return (args) ->  {
			logger.info("init repositories");
			initCategoryRepository(categoryRepository);
			initProductRepository(productRepository, categoryRepository);
		};
	}

	/**
	 * Methode for init the Repository category
	 * @param categoryRepository Repository
	 */
	private void initCategoryRepository(CategoryRepository categoryRepository) {

		logger.info("init category repository");

		List<Category> categories = new ArrayList<>();
		Category category = new Category();
		category.setName("Drinks hot");
		category.setDescription("tea, chocolat");

		Category category1 = new Category();
		category1.setName("Fruits");
		category1.setDescription("");

		Category category2 = new Category();
		category2.setName("Vegetables");
		category2.setDescription("");

		categories.add(category);
		categories.add(category1);
		categories.add(category2);
		categoryRepository.saveAll(categories);
	}

	/**
	 * Methode for init Repository Product
	 * @param productRepository Repository Product
	 * @param categoryRepository Repository Category
	 */
	private void initProductRepository(ProductRepository productRepository, CategoryRepository categoryRepository) {

		    logger.info("init product repository");

			List<Product> products = new ArrayList<>();
			Rating rating = new Rating();
			rating.setRate(Double.valueOf("4.9"));
			rating.setCount(5);

			Product product = new Product();
			product.setTitle("Tea");
			product.setDescription("");
			product.setImage("");
			product.setPrice(4.0);
			product.setQuantite(6);
			product.setRating(rating);
			product.setCategory(categoryRepository.findByName("Fruits").stream().findAny().orElse(null));

			Product product1 = new Product();
			product1.setTitle("Coffee");
			product1.setPrice(8.0);
			product1.setDescription("");
			product1.setImage("");
			product1.setQuantite(10);
			product1.setRating(rating);
			product1.setCategory(categoryRepository.findByName("Vegetables").stream().findAny().orElse(null));

			Product product2 = new Product();
			product2.setTitle("Chocolate");
			product2.setDescription("");
			product2.setImage("");
			product2.setPrice(6.0);
			product2.setQuantite(20);
			product2.setRating(rating);
			product2.setCategory(categoryRepository.findByName("Drinks hot").stream().findAny().orElse(null));

			Product product3 = new Product();
			product3.setTitle("Carot");
			product3.setDescription("");
			product3.setImage("");
			product3.setPrice(4.0);
			product3.setQuantite(8);
			product3.setRating(rating);
			product3.setCategory(categoryRepository.findByName("Fruits").stream().findAny().orElse(null));

			Product product4 = new Product();
			product4.setTitle("Tomate");
			product4.setPrice(4.0);
			product4.setDescription("");
			product4.setImage("");
			product4.setQuantite(8);
			product4.setRating(rating);
			product4.setCategory(categoryRepository.findByName("Vegetables").stream().findAny().orElse(null));

			Product product5 = new Product();
			product5.setTitle("Carot");
			product5.setPrice(4.0);
			product5.setDescription("");
			product5.setImage("");
			product5.setQuantite(8);
			product5.setRating(rating);
			product5.setCategory(categoryRepository.findByName("Drinks hot").stream().findAny().orElse(null));

			Product product6 = new Product();
			product6.setTitle("Apple");
			product6.setPrice(4.0);
			product6.setDescription("");
			product6.setImage("");
			product6.setQuantite(10);
			product6.setRating(rating);
			product6.setCategory(categoryRepository.findByName("Fruits").stream().findAny().orElse(null));

			Product product7 = new Product();
			product7.setTitle("Bananne");
			product7.setPrice(4.0);
			product7.setDescription("");
			product7.setImage("");
			product7.setQuantite(13);
			product7.setRating(rating);
			product7.setCategory(categoryRepository.findByName("Vegetables").stream().findAny().orElse(null));

			Product product8 = new Product();
			product8.setTitle("Straberry");
			product8.setPrice(4.0);
			product8.setDescription("");
			product8.setImage("");
			product8.setQuantite(8);
			product8.setRating(rating);
			product8.setCategory(categoryRepository.findByName("Drinks hot").stream().findAny().orElse(null));

			products.add(product);
			products.add(product1);
			products.add(product2);
			products.add(product3);
			products.add(product4);
			products.add(product5);
			products.add(product6);
			products.add(product7);
			products.add(product8);
			productRepository.saveAll(products);
	}
}
