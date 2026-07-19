package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishFlavorMapper {

    void deleteByDishIds(List<Long> dishIds);

    @Select("select * from dish_flavor as d where d.dish_id=#{dishId}")
    List<DishFlavor> selectByDishId(Long dishId);

    void insertFlavors(List<DishFlavor> flavors);

    @Delete("delete from dish_flavor where dish_id = #{dishId}")
    void deletebyDishId(Long dishId);
}
