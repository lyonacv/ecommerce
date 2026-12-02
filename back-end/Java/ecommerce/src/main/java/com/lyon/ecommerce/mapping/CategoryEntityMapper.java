package com.lyon.ecommerce.mapping;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.entity.Category;
import org.springframework.stereotype.Service;

/**
 * Class has to map from an object of type Category
 * to an object CategoryBean
 */
@Service
public class CategoryEntityMapper implements Mapper<Category, CategoryBean> {


    @Override
    public CategoryBean toDo(Category category) {
        CategoryBean categoryBean = new CategoryBean();
        if (category != null ) {
            categoryBean.setId(category.getId());
            categoryBean.setName(category.getName());
            categoryBean.setDescription(category.getDescription());
        }
        return categoryBean;
    }

    @Override
    public Category doTo(CategoryBean categoryBean) {
        Category category = new Category();
        if (categoryBean != null) {
           category.setId(categoryBean.getId());
           category.setName(categoryBean.getName());
           category.setDescription(categoryBean.getDescription());
        }
        return category;
    }
}
