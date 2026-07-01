package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;


public interface DishService {

    Long addDish(DishDTO dishDTO);
    PageResult dishPageList(DishPageQueryDTO dishPageQueryDTO);
}
