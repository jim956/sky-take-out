package com.sky.controller.admin;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/setmeal")


public class SetmealController {

    @Autowired
    SetmealService setmealService;
    @PutMapping
    public Result edit(@RequestBody SetmealDTO setmealDTO){

        setmealService.update(setmealDTO);
        return Result.success();
    }

    @GetMapping("/page")
    public Result page(SetmealPageQueryDTO setmealPageQueryDTO){
        return Result.success(setmealService.page(setmealPageQueryDTO));
    }

    @PostMapping("/status/{status}")
    public Result startOrStop(@PathVariable Integer status,Integer id){
        setmealService.startOrStop(id,status);
        return Result.success();
    }

    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids){
        setmealService.delete(ids);
        return Result.success();
    }

    @PostMapping
    public Result insert(@RequestBody SetmealDTO setmealDTO){
        setmealService.insert(setmealDTO);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getById(@PathVariable Integer id){

        return Result.success(setmealService.getById(id));
    }
}
