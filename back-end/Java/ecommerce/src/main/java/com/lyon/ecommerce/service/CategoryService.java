package com.lyon.ecommerce.service;

import com.lyon.ecommerce.beans.CategoryBean;
import com.lyon.ecommerce.entity.Category;
import com.lyon.ecommerce.mapping.Mapper;
import com.lyon.ecommerce.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.StreamSupport;

/**
 * Class Category Service
 */
@Service
public class CategoryService {

   @Autowired
   private CategoryRepository categoryRepository;

   @Autowired
   private Mapper<Category, CategoryBean> categoryEntityMapper;

   /**
    * Méthode pour retourner une category par id
    * @param id identifiant de la category
    * @return objet de type Category
    */
   public CategoryBean getCategoryById(Long id) {
      return  categoryRepository.findById(id).map(categoryEntityMapper::toDo).orElse(null);
   }

   public List<CategoryBean> getCategoryBeans() {
      return StreamSupport.stream(categoryRepository.findAll().spliterator(), false)
              .map(categoryEntityMapper::toDo).toList();
   }

   /**
    * Méthode pour create new category
    * @param categoryBean category
    */
   public CategoryBean save(CategoryBean categoryBean) {
      Category category = categoryEntityMapper.doTo(categoryBean);
      this.categoryRepository.save(category);
      categoryBean.setId(category.getId());
      return categoryBean;
   }

   /**
    * Méthode pour supprimer une category
    * @param id identifiant du category
    */
   public void delete(Long id) {
      this.categoryRepository.deleteById(id);
   }
}
