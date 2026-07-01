package com.sky.mapper;

import com.sky.annotation.AutoFill;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface DishFlavorMapper {

    void deleteByDishIds(List<Long> dishIds);
}
