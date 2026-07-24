package com.sky.controller.user;

import com.sky.dto.OrdersSubmitDTO;
import com.sky.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.OrderService;
import com.sky.vo.OrderSubmitVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController("userOrderController")
@RequestMapping("/user/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @PostMapping("/submit")
    Result<OrderSubmitVO> submit(@RequestBody OrdersSubmitDTO ordersSubmitDTO){
        OrderSubmitVO orderSubmitVO = orderService.submit(ordersSubmitDTO);
        return Result.success(orderSubmitVO);
    }

    @GetMapping("/getEstimatedDeliveryTime")
    public Result getEstimatedDeliveryTime(@RequestParam String shopId, String customerAddress){
        System.out.println(shopId+customerAddress);
        return Result.success(LocalDateTime.now());
    }
}
