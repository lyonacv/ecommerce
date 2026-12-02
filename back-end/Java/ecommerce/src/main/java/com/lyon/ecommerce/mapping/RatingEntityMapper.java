package com.lyon.ecommerce.mapping;

import com.lyon.ecommerce.beans.RatingBean;
import com.lyon.ecommerce.entity.Rating;
import org.springframework.stereotype.Service;

/**
 * Class has to map from an object of type Rating to an object of type RatingBean
 */
@Service
public class RatingEntityMapper implements Mapper<Rating, RatingBean> {


    @Override
    public RatingBean toDo(Rating rating) {
        RatingBean ratingBean = new RatingBean();
        if (rating != null) {
            ratingBean.setId(rating.getId());
            ratingBean.setRate(rating.getRate());
            ratingBean.setCount(rating.getCount());
        }
        return ratingBean;
    }

    @Override
    public Rating doTo(RatingBean ratingBean) {
        Rating rating = new Rating();
        if(ratingBean != null ) {
            rating.setId(ratingBean.getId());
            rating.setCount(rating.getCount());
            rating.setRate(ratingBean.getRate());
        }
        return rating;
    }
}
