package com.lyon.ecommerce.rest;

import com.lyon.ecommerce.beans.ProductBean;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.record.Product;
import com.lyon.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Class Service REST Product
 */
@RestController
@RequestMapping("/api")
public class ProduitRest {

    @Autowired
    private Mapper<ProductBean, Product> productMapper;

    @Autowired
    private ProductService productService;

    /**
     * Methode has to send the names product
     * @return object of type String
     */
    @GetMapping("/titles")
    public ResponseEntity<String> names(){
        String name = productService.getProductBeans().stream().map(ProductBean::getTitle).collect(Collectors.joining(" , "));
        return new ResponseEntity<>(name , HttpStatus.OK);
    }

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getProducts() {
        List<Product> products = productService.getProductBeans().stream().map(productMapper::toDo).toList();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable("id") Long id) {
        Product product = productService.getProductBeans().stream()
                .filter(p -> p.getId().equals(id))
                .map(productMapper::toDo).findAny().orElse(null);
        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @PostMapping("/product")
    public ResponseEntity<Product> saveProduct(@RequestBody Product product) {
        ProductBean productBean = productMapper.doTo(product);
        Product po = productMapper.toDo(productService.save(productBean));
        return new ResponseEntity<Product>(po, HttpStatus.CREATED);
    }

    @PutMapping("/product")
    public ResponseEntity<Product> updateProduct(@RequestBody Product product) {
        ProductBean productBean = productMapper.doTo(product);
        Product po = productMapper.toDo(productService.save(productBean));
        return new ResponseEntity<Product>(po, HttpStatus.OK);
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<Object> delete(@PathVariable("id") Long id) {
        productService.delete(id);
        String json = "{\"result\": \"Todo delete\"}";
        return new ResponseEntity<>(json, HttpStatus.OK);
    }
}
