package com.sky.service;

import com.sky.entity.DishFlavor;

import java.util.List;

public interface FlavorService {

    void addFlavorwithDish(List<DishFlavor> dishFlavors,Long id);
    void update(Long dishId,List<DishFlavor>  dishFlavors);
}
