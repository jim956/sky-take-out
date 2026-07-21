package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.entity.SetmealDish;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SetmealDishMapper {

    @Select("select s.setmeal_id from setmeal_dish as s where s.dish_id=#{dishid}")
    Long getIdByDishId (Long dishid);


    void delete(@Param("setmealDishes")List<SetmealDish> setmealDishes);

    @AutoFill(OperationType.INSERT)
    void insert(@Param("setmealDishes")List<SetmealDish> setmealDishes);
}
