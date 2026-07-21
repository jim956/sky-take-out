package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.entity.DishFlavor;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.service.FlavorService;
import com.sky.vo.DishVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/dish")

public class DishController {

    @Autowired
    DishService dishService;

    @Autowired
    FlavorService flavorService;

    @Transactional
    @PostMapping
    @CacheEvict(cacheNames = "dishs", key = "#dishDTO.categoryId")
    public Result addDish(@RequestBody DishDTO dishDTO) {


        Long id = dishService.addDish(dishDTO);
        List<DishFlavor> flavors = dishDTO.getFlavors();
        flavorService.addFlavorwithDish(flavors, id);
        return Result.success();
    }

    @GetMapping("/page")
    public Result<PageResult> dishPageList(DishPageQueryDTO dishPageQueryDTO) {

        PageResult pageResult = dishService.dishPageList(dishPageQueryDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Long> ids) {
        dishService.deleteByIds(ids);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result selectById(@PathVariable Long id) {
        DishVO dishVO = dishService.selectByIdWithFlavors(id);
        return Result.success(dishVO);
    }

    @PutMapping
    @CacheEvict(cacheNames = "dishs", allEntries = true)

    public Result updateDish(@RequestBody DishDTO dishDTO) {
        dishService.update(dishDTO);
        if (dishDTO.getFlavors().size() > 0)
            flavorService.update(dishDTO.getId(), dishDTO.getFlavors());
        return Result.success();
    }

    @PostMapping("/status/{status}")
    @CacheEvict(cacheNames = "dishs",allEntries = true)
    public Result startOrStop(@PathVariable Integer status, Long id) {
        DishDTO dishDTO = new DishDTO();
        dishDTO.setId(id);
        dishDTO.setStatus(status);
        dishService.update(dishDTO);
        return Result.success();
    }

    @GetMapping("/list")
    public Result selectByCategoryId(@RequestParam Integer categoryId){
        return Result.success(dishService.selectByCategoryId(categoryId));
    }

}
