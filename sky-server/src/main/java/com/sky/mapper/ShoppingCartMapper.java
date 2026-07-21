package com.sky.mapper;

import com.sky.annotation.AutoFill;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.enumeration.OperationType;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ShoppingCartMapper {

    @Insert("insert into shopping_cart (name,image,user_id,dish_id,setmeal_id,dish_flavor,number,amount,create_time) values (#{name},#{image},#{userId},#{dishId},#{setmealId},#{dishFlavor},#{number},#{amount},#{createTime})")
    void insert(ShoppingCart shoppingCart);

    @Update("update shopping_cart set number = #{number} where id=#{id}")
    void update (Integer id,Integer number);

    @Delete("delete from shopping_cart where user_id=#{userid}")
    void clean(Integer userid);

    @Select("select * from shopping_cart where user_id = #{userid}")
    List<ShoppingCart> select(Integer userid);

    @Select("select * from shopping_cart where dish_id=#{dishId} or setmeal_id=#{setmealId}" )
    List<ShoppingCart> selectByFoodId(ShoppingCartDTO shoppingCartDTO);

    void deleteOne(ShoppingCartDTO shoppingCartDTO);

}
