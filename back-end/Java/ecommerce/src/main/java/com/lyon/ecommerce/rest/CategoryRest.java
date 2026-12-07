package com.lyon.ecommerce.rest;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.beans.ProductBean;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.record.Category;
import com.lyon.ecommerce.service.CategoryService;
import com.lyon.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Service REST category
 */
@RestController()
@RequestMapping("/api")
public class CategoryRest {

    @Autowired
    private Mapper<CategoryBean, Category> categoryMapper;

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getCategories() {
        List<Category> categories = categoryService.getCategoryBeans().stream().map(categoryMapper::toDo).toList();
        return new ResponseEntity<List<Category>>(categories, HttpStatus.OK);
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<Category> getCategorieById(@PathVariable("id") Long id) {
        Category category = categoryService.getCategoryBeans().stream()
                .filter(c -> id.compareTo(c.getId()) == 0)
                .map(categoryMapper::toDo).findAny().orElse(null);
        return new ResponseEntity<Category>(category,HttpStatus.OK);
    }

    /**
     * Methode has to sum total by category
     * @return object of type Map
     */
    @GetMapping("/totalProduitByCategory")
    public ResponseEntity<Map<String, Integer>> getTotalProduitByCategory() {
        Map<String, Integer> products = productService.getProductBeans().stream()
                .collect(Collectors.groupingBy(p-> p.getCategoryBean().getName(),
                        Collectors.summingInt(ProductBean::getQuantite)));
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @PostMapping("/category")
    public ResponseEntity<Category> saveProduct(@RequestBody Category category) {
        CategoryBean categoryBean = categoryMapper.doTo(category);
        Category ca = categoryMapper.toDo(categoryService.save(categoryBean));
        return new ResponseEntity<Category>(ca,HttpStatus.CREATED);
    }

    @PutMapping("/category")
    public ResponseEntity<Category> updateProduct(@RequestBody Category category) {
        CategoryBean categoryBean = categoryMapper.doTo(category);
        Category ca = categoryMapper.toDo(categoryService.save(categoryBean));
        return new ResponseEntity<Category>(ca, HttpStatus.OK);
    }

    @DeleteMapping("/category/{id}")
    public ResponseEntity<Object> deleteProduct(@PathVariable("id") Long id) {
        categoryService.delete(id);
        String json = "{\"result\": \"Todo delete\"}";
        return new ResponseEntity<Object>( json, HttpStatus.OK);
    }

}
