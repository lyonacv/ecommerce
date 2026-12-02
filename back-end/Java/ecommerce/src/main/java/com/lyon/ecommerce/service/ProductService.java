package com.lyon.ecommerce.service;

import com.lyon.ecommerce.beans.ProductBean;
import com.lyon.ecommerce.entity.Product;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private Mapper<Product, ProductBean> productEntityMapper;



    public List<ProductBean> getProductBeans() {
        return StreamSupport.stream(productRepository.findAll().spliterator(),false)
                .map(productEntityMapper::toDo).toList();
    }

    /**
     * Méthode pour enregistre un product
     * @param productBean product
     * @return objet de type productBean
     */
    public ProductBean save(ProductBean productBean) {
        Product product = productEntityMapper.doTo(productBean);
        this.productRepository.save(product);
        productBean.setId(product.getId());
        return productBean;
    }

    /**
     * Méthode pour supprimir un product
     * @param id identifiant du product
     */
    public void delete(Long id) {
        this.productRepository.deleteById(id);
    }
}
