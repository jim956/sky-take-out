package com.sky.service.impl;

import com.sky.entity.DishFlavor;
import com.sky.mapper.DishFlavorMapper;
import com.sky.service.FlavorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class FlavorServiceImpl implements FlavorService {

    @Autowired
    DishFlavorMapper flavorMapper;
    @Override
    public void addFlavorwithDish(List<DishFlavor> dishFlavors, Long id) {
        dishFlavors.forEach(dishFlavor -> {dishFlavor.setDishId(id);});
        flavorMapper.insertFlavors(dishFlavors);

    }

    public void update (Long dishId, List<DishFlavor> dishFlavors) {
        flavorMapper.deletebyDishId(dishId);
        dishFlavors.forEach(dishFlavor -> {dishFlavor.setDishId(dishId);});
        flavorMapper.insertFlavors(dishFlavors);
    }
}
