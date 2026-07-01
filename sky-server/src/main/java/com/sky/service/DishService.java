package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.result.PageResult;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


public interface DishService {

    Long addDish(DishDTO dishDTO);
    PageResult dishPageList(DishPageQueryDTO dishPageQueryDTO);
    void deleteByIds( List<Long> ids);
}
