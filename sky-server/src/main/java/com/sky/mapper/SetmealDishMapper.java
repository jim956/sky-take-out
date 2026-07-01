package com.sky.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealDishMapper {

    @Select("select s.setmeal_id from setmeal_dish as s where s.dish_id=#{dishid}")
    Long getIdByDishId (Long dishid);
}
