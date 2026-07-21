package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


public interface DishService {

    Long addDish(DishDTO dishDTO);
    PageResult dishPageList(DishPageQueryDTO dishPageQueryDTO);
    void deleteByIds( List<Long> ids);
    DishVO selectByIdWithFlavors(Long id);
    void update(DishDTO dishDTO);
    List<DishVO> listWithFlavor(Dish dish);
    List<DishVO> selectByCategoryId(Integer categoryId);
}
