package com.sky.controller.admin;

import com.sky.result.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController("adminShopController")
@RequestMapping("/admin/shop")
public class ShopController {
    private final String redisStatus="status";

    @Autowired
    RedisTemplate redisTemplate;

    @GetMapping("/status")
    public Result<Integer> getStatus() {
        Integer status = (Integer) redisTemplate.opsForValue().get(redisStatus);
        return Result.success(status);
    }

    @PutMapping("/{status}")
    public Result putStatus(@PathVariable Integer status){
        redisTemplate.opsForValue().set(redisStatus,status);
        return Result.success();
    }
}
