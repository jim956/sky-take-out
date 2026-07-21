package com.sky.service.impl;

import com.sky.context.BaseContext;
import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.Dish;
import com.sky.entity.Setmeal;
import com.sky.entity.ShoppingCart;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.service.ShoppingCartService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    @Autowired
    ShoppingCartMapper shoppingCartMapper;

    @Autowired
    DishMapper dishMapper;

    @Autowired
    SetmealMapper setmealMapper;

    public void add(ShoppingCartDTO shoppingCartDTO) {
        List<ShoppingCart> shoppingCarts = shoppingCartMapper.selectByFoodId(shoppingCartDTO);
        for(ShoppingCart shoppingCart:shoppingCarts){
            if(shoppingCart.getDishFlavor()==null||shoppingCart.getDishFlavor().equals(shoppingCartDTO.getDishFlavor())){
                shoppingCartMapper.update(shoppingCart.getId().intValue(),shoppingCart.getNumber()+1);
                return;
            }
        }
        ShoppingCart shoppingCart=new ShoppingCart();
        if(shoppingCartDTO.getDishId()!=null){
            Dish dish=dishMapper.selectById(shoppingCartDTO.getDishId());
            BeanUtils.copyProperties(shoppingCartDTO,shoppingCart);
            shoppingCart.setImage(dish.getImage());
            shoppingCart.setName(dish.getName());
            shoppingCart.setNumber(1);
            shoppingCart.setCreateTime(LocalDateTime.now());
            shoppingCart.setUserId(BaseContext.getCurrentId());
            shoppingCart.setAmount(dish.getPrice());
        }else{
            Setmeal setmeal=setmealMapper.getById(shoppingCartDTO.getSetmealId().intValue());
            BeanUtils.copyProperties(setmeal,shoppingCart);
            shoppingCart.setUserId(BaseContext.getCurrentId());
            shoppingCart.setImage(setmeal.getImage());
            shoppingCart.setNumber(1);
            shoppingCart.setName(setmeal.getName());
            shoppingCart.setCreateTime(LocalDateTime.now());
            shoppingCart.setAmount(setmeal.getPrice());
        }
        shoppingCartMapper.insert(shoppingCart);
    }

    public List<ShoppingCart> select() {
        return shoppingCartMapper.select(BaseContext.getCurrentId().intValue());
    }

    public void clean() {
        shoppingCartMapper.clean(BaseContext.getCurrentId().intValue());
    }

    public void delete(ShoppingCartDTO shoppingCartDTO) {
        List<ShoppingCart> shoppingCarts = shoppingCartMapper.selectByFoodId(shoppingCartDTO);
        for(ShoppingCart shoppingCart:shoppingCarts){
            if(shoppingCart.getDishFlavor()==null||shoppingCart.getDishFlavor().equals(shoppingCartDTO.getDishFlavor())){
                if(shoppingCart.getNumber()>1) {
                    shoppingCartMapper.update(shoppingCart.getId().intValue(), shoppingCart.getNumber() - 1);
                }else{
                    shoppingCartMapper.deleteOne(shoppingCartDTO);
                }
                return;
            }
        }

    }
}
