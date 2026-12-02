package com.lyon.ecommerce.mapping;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.beans.ProductBean;
import com.lyon.ecommerce.beans.RatingBean;
import com.lyon.ecommerce.entity.Category;
import com.lyon.ecommerce.entity.Product;
import com.lyon.ecommerce.entity.Rating;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Class has to map from an object of type Product to an object of type ProductBean
 */
@Service
public class ProductEntityMapper implements Mapper<Product, ProductBean> {

    @Autowired
    private Mapper <Category, CategoryBean> categoryEntityMapper;

    @Autowired
    private Mapper <Rating, RatingBean> ratingRatingEntityMapper;

    @Override
    public ProductBean toDo(Product product) {
        ProductBean productBean = new ProductBean();
        if (product != null) {
            productBean.setCategory(categoryEntityMapper.toDo(product.getCategory()));
            productBean.setTitle(product.getTitle());
            productBean.setId(product.getId());
            productBean.setDescription(product.getDescription());
            productBean.setPrice(product.getPrice());
            productBean.setQuantite(product.getQuantite());
            productBean.setImage(product.getImage());
            productBean.setRating(ratingRatingEntityMapper.toDo(product.getRating()));
        }
        return productBean;
    }

    @Override
    public Product doTo(ProductBean productBean) {
        Product product = new Product();
        if (productBean != null) {
            product.setCategory(categoryEntityMapper.doTo(productBean.getCategoryBean()));
            product.setTitle(productBean.getTitle());
            product.setId(productBean.getId());
            product.setDescription(productBean.getDescription());
            product.setQuantite(productBean.getQuantite());
            product.setPrice(productBean.getPrice());
            product.setImage(productBean.getImage());
            product.setRating(ratingRatingEntityMapper.doTo(productBean.getRatingBean()));
        }
        return product;
    }
}
