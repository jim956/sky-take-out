package com.sky.service.impl;

import com.sky.entity.DishFlavor;
import com.sky.mapper.FlavorMapper;
import com.sky.service.FlavorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service

public class FlavorServiceImpl implements FlavorService {

    @Autowired
    FlavorMapper flavorMapper;
    @Override
    public void addFlavorwithDish(List<DishFlavor> dishFlavors, Long id) {
        dishFlavors.forEach(dishFlavor -> {dishFlavor.setDishId(id);});
        flavorMapper.insertFlavors(dishFlavors);

    }
}
